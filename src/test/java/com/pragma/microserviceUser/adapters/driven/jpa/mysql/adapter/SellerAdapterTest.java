package com.pragma.microserviceUser.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceUser.adapters.driven.jpa.mysql.entity.SellerEntity;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.mapper.ISellerEntityMapper;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.repository.ISellerRepository;
import com.pragma.microserviceUser.domain.model.Seller;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class SellerAdapterTest {

    private ISellerRepository sellerRepository;
    private ISellerEntityMapper sellerEntityMapper;
    private SellerAdapter sellerAdapter;

    @BeforeEach
    void setUp() {
        sellerRepository = mock(ISellerRepository.class);
        sellerEntityMapper = mock(ISellerEntityMapper.class);
        sellerAdapter = new SellerAdapter(sellerRepository, sellerEntityMapper);
    }

    @Test
    void saveSeller_CallsMapperAndRepository() {
        Seller seller = new Seller();
        SellerEntity sellerEntity = new SellerEntity();

        when(sellerEntityMapper.toEntity(seller)).thenReturn(sellerEntity);

        sellerAdapter.saveSeller(seller);

        verify(sellerEntityMapper).toEntity(seller);
        verify(sellerRepository).save(sellerEntity);
    }
}
