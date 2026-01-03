package com.abhijeetgiram.pizzashop.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrderRequest {

    private String customerName;
    private String item;
    private Integer quantity;

    // getters & setters
}
