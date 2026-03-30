package com.codespace.EasyBasket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.codespace.EasyBasket.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{
    
}
