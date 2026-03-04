package com.justinmarcelino.microservices.order.dto;

import java.math.BigDecimal;

public record OrderRequest(Long id,
        String orderNumber,
        String skuCode,
        BigDecimal price,
        Integer quantity) {
}
