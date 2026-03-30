package com.codespace.EasyBasket.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor

public class ProductDto {
    private Long id;
    private String productName;
    private double price;

    /*public ProductDto(Long id, String productName, double price){
        this.id=id;
        this.productName=productName;
        this.price=price;
    } */
    
}