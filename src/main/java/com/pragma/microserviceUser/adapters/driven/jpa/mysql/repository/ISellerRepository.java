package com.pragma.microserviceUser.adapters.driven.jpa.mysql.repository;

import com.pragma.microserviceUser.adapters.driven.jpa.mysql.entity.SellerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISellerRepository extends JpaRepository<SellerEntity, Long> {
    // Additional query methods if needed
}