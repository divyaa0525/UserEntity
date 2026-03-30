package com.codespace.EasyBasket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.codespace.EasyBasket.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}