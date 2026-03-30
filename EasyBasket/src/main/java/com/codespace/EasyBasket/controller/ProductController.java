package com.codespace.EasyBasket.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import com.codespace.EasyBasket.dtos.ProductDto;
import com.codespace.EasyBasket.dtos.RegisterProductRequest;
import com.codespace.EasyBasket.model.Product;
import com.codespace.EasyBasket.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }
    
    // ✅ GET ALL (DTO)
    @GetMapping
    public List<ProductDto> getAll(){

        return productService.findAll()
                .stream()
                .map(product ->
                        new ProductDto(
                                product.getId(),
                                product.getName(),
                                product.getPrice()
                        )
                ).toList();
    }

    // ✅ CREATE
    // @PostMapping
    // @ResponseStatus(HttpStatus.CREATED)
    // public Product create(@RequestBody Product product){
    //     return productService.save(product);
    // }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@Valid @RequestBody RegisterProductRequest productRequest){
        Product product= new Product();
        product.setName(productRequest.getProductName());
        product.setPrice(productRequest.getPrice());

        return productService.save(product);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product product){
        return ResponseEntity.ok(productService.update(id, product));
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)

    public ResponseEntity< Map <String, String>> handleValidationError
    (MethodArgumentNotValidException exception){
        var errors= new HashMap<String, String>();
        exception.getBindingResult().getFieldErrors().forEach(error->
            {
                errors.put(error.getField(), error.getDefaultMessage());
            }
        );

        return ResponseEntity.badRequest().body(errors);

    }
}