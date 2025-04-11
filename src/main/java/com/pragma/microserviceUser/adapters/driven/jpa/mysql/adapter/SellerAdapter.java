package com.pragma.microserviceUser.adapters.driven.jpa.mysql.adapter;


import com.pragma.microserviceUser.adapters.driven.jpa.mysql.entity.SellerEntity;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.mapper.ISellerEntityMapper;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.repository.ISellerRepository;
import com.pragma.microserviceUser.domain.model.Seller;
import com.pragma.microserviceUser.domain.spi.ISellerPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SellerAdapter implements ISellerPersistencePort {

    private final ISellerRepository sellerRepository;
    private final ISellerEntityMapper sellerEntityMapper;

    @Override
    public void saveSeller(Seller seller) {
        SellerEntity entity = sellerEntityMapper.toEntity(seller);
        sellerRepository.save(entity);
    }

}
