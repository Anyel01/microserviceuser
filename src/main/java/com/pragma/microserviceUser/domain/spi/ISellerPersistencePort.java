package com.pragma.microserviceUser.domain.spi;

import com.pragma.microserviceUser.domain.model.Seller;

public interface ISellerPersistencePort {
    void createSeller(Seller seller);

}
