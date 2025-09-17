package com.onlineShopping.order_service.dto;

import com.onlineShopping.order_service.model.OrderLineItems;
import lombok.*;

import java.util.Arrays;
import java.util.List;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {
    private List<OrderLineItemsDto> orderLineItemsDtoList;
}
