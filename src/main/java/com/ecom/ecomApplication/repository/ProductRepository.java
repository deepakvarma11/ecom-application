package com.ecom.ecomApplication.repository;

import com.ecom.ecomApplication.controller.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
