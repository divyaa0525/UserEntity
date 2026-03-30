package com.codespace.EasyBasket.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data

public class RegisterProductRequest {
    @NotBlank(message = "Product Name connot be blank")
    @Size(max = 255, message = "Product Name cannot be greater than 255 characters")
    @NotEmpty
    private String productName;

    @Positive(message = "Price cannot be negative or zero")
    private Double price;
}
