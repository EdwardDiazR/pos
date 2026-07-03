package com.cafeteria.pos.modules.sales.mapper;

import com.cafeteria.pos.modules.sales.DTOs.SaleItemResponseDTO;
import com.cafeteria.pos.modules.sales.DTOs.SaleResponseDTO;
import com.cafeteria.pos.modules.sales.entity.Sale;
import com.cafeteria.pos.modules.sales.entity.SaleItem;
import com.cafeteria.pos.shared.DateUtils;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Component
public class SaleMapper {

    public SaleResponseDTO toResponse(
            Sale sale
    ) {

        LocalDateTime rdTime = LocalDateTime.ofInstant(
                sale.getCreatedAt(),
                ZoneId.of("America/Santo_Domingo")
                        //todo: then change based on business or location ZoneId or timeZone
        );
        LocalDateTime localDateTime =
                DateUtils.toLocalTime(
                        sale.getCreatedAt()
                );

        return new SaleResponseDTO(sale.getId(),
                sale.getStatus().toString(),
                sale.getPaymentMethod(),
                rdTime.format(DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss")),
                sale.getItems()
                        .stream()
                        .map(this::toItemResponse)
                        .toList(),
                sale.getSubTotal(),
                sale.getDiscount(),
                sale.getTax(),
                sale.getTotal());
    }

    private SaleItemResponseDTO toItemResponse(
            SaleItem item
    ) {

        return new SaleItemResponseDTO(item.getProductName(),
                item.getQuantity(),
                item.getPrice(),
                item.getSubtotal(),
                item.getTaxAmount(),
                item.getTotal());
    }
}
