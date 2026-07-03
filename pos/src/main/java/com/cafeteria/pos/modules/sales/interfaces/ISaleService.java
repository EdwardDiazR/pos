package com.cafeteria.pos.modules.sales.interfaces;

import com.cafeteria.pos.modules.sales.DTOs.CancelOrderRequest;
import com.cafeteria.pos.modules.sales.DTOs.CancelSaleResponse;
import com.cafeteria.pos.modules.sales.DTOs.CreateSaleRequest;
import com.cafeteria.pos.modules.sales.DTOs.SaleResponseDTO;

public interface ISaleService {
     SaleResponseDTO createSale(CreateSaleRequest sale);
    CancelSaleResponse cancelSale(CancelOrderRequest cancelOrderRequest);
    void validateSale(CreateSaleRequest request);

}
