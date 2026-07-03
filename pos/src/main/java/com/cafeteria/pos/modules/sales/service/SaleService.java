package com.cafeteria.pos.modules.sales.service;

import com.cafeteria.pos.exceptions.BusinessException;
import com.cafeteria.pos.modules.sales.DTOs.*;
import com.cafeteria.pos.modules.sales.entity.Sale;
import com.cafeteria.pos.modules.sales.entity.SaleItem;
import com.cafeteria.pos.modules.sales.enums.PaymentStatus;
import com.cafeteria.pos.modules.sales.enums.SaleStatus;
import com.cafeteria.pos.modules.sales.interfaces.ISaleService;
import com.cafeteria.pos.modules.sales.mapper.SaleMapper;
import com.cafeteria.pos.modules.sales.repository.SaleRepository;
import com.cafeteria.pos.modules.users.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.context.annotation.Role;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

@Service
public class SaleService implements ISaleService {
    private final SaleItemService _itemService;
    private final SaleMapper _saleMapper;

    private final SaleRepository _repository;

    OffsetDateTime utcTime = OffsetDateTime.now(ZoneOffset.UTC);

    private static final Long TENANT_ID= 1L;

    public SaleService(SaleItemService saleItemService,
                       SaleMapper saleMapper,
                       SaleRepository repository) {
        _itemService = saleItemService;
        this._saleMapper = saleMapper;
        this._repository = repository;
    }

    //todo: make transactional
    @Transactional
    public SaleResponseDTO createSale(CreateSaleRequest request) {

        BigDecimal subtotal = BigDecimal.ZERO;
        BigDecimal discount = BigDecimal.ZERO;
        BigDecimal tax = BigDecimal.ZERO;
        BigDecimal total = BigDecimal.ZERO;

        PaymentStatus paymentStatus = request.isPaid()
                ? PaymentStatus.PAID
                : PaymentStatus.PENDING;

        SaleStatus saleStatus = request.isPaid()
                ? SaleStatus.COMPLETED
                : SaleStatus.CREATED;

        Sale sale = new Sale();
        sale.setStatus(saleStatus);
        sale.setPaymentMethod(request.paymentMethod());
        sale.setPaymentStatus(paymentStatus);
        sale.setIsDeleted(false);
        sale.setTenantId(TENANT_ID);
        sale.setItems(new ArrayList<>());
        sale.setCreatedAt(Instant.now());

        for (CreateSaleItemRequest itemRequest : request.items()) {
            SaleItem item = _itemService.createSaleItem(itemRequest);

            // IMPORTANTE: establecer la relación bidireccional
            item.setSale(sale);

            sale.getItems().add(item);

            subtotal = subtotal.add(item.getSubtotal());
            discount = discount.add(item.getDiscountAmount());
            tax = tax.add(item.getTaxAmount());
            total = total.add(item.getTotal());
        }

        sale.setSubTotal(subtotal);
        sale.setDiscount(discount);
        sale.setTax(tax);
        sale.setTotal(total);

        Sale savedSale = _repository.save(sale);

        return _saleMapper.toResponse(savedSale);
    }

    public SaleResponseDTO getSaleById(Long id) {
        Sale sale = _repository.getReferenceById(id);

        return _saleMapper.toResponse(sale);
    }

    public List<SaleResponseDTO> getSalesByUserId(Long userId) {
        return new ArrayList<>();
    }

    public CancelSaleResponse cancelSale(CancelOrderRequest cancelOrderRequest) {

        Sale sale = _repository.findById(cancelOrderRequest.saleId())
                .orElseThrow(
                        ()-> new RuntimeException(String.format("Sale not found with id: %s",cancelOrderRequest.saleId().toString()))); //call to db

        sale.setStatus(SaleStatus.CANCELLED);
        sale.setPaymentStatus(PaymentStatus.CANCELLED);

        //update on db
        //todo: validate or get TenantId from HEADERS
        _repository.save(sale);

        String msj = String.format("Venta #%s cancelada exitosamente", cancelOrderRequest.saleId());
        return new CancelSaleResponse(msj, cancelOrderRequest.reason());
    }

    public void validateSale(CreateSaleRequest request) {
        List<String> errorResponses = new ArrayList<>();

        if(request.items().isEmpty()){
            errorResponses.add("La lista de articulos no puede estar vacia");
        }
    }
}
