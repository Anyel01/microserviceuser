package com.pragma.microserviceUser.domain.api;

import com.pragma.microserviceUser.domain.model.Seller;

public interface ISellerServicePort {
    void createSeller(Seller seller);
}