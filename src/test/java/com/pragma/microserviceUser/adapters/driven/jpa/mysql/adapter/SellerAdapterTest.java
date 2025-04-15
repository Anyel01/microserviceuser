package com.pragma.microserviceUser.adapters.driven.jpa.mysql.adapter;

import com.pragma.microserviceUser.adapters.driven.jpa.mysql.entity.RoleEntity;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.entity.UserEntity;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.mapper.ISellerEntityMapper;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.repository.IRoleRepository;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.repository.IUserRepository;
import com.pragma.microserviceUser.domain.model.Seller;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class SellerAdapterTest {

    private IUserRepository userRepository;
    private IRoleRepository roleRepository;
    private ISellerEntityMapper sellerEntityMapper;
    private SellerAdapter sellerAdapter;

    @BeforeEach
    void setUp() {
        userRepository = mock(IUserRepository.class);
        roleRepository = mock(IRoleRepository.class);
        sellerEntityMapper = mock(ISellerEntityMapper.class);
        sellerAdapter = new SellerAdapter(userRepository, roleRepository, sellerEntityMapper);
    }

    @Test
    void saveSeller_CallsMapperAndRepositories() {
        // Arrange
        Seller seller = new Seller();
        seller.setRole("SELLER");

        UserEntity userEntity = new UserEntity();
        RoleEntity roleEntity = new RoleEntity();
        roleEntity.setName("SELLER");

        when(roleRepository.findByName("SELLER")).thenReturn(Optional.of(roleEntity));
        when(sellerEntityMapper.toEntity(seller)).thenReturn(userEntity);

        // Act
        sellerAdapter.saveSeller(seller);

        // Assert
        verify(roleRepository).findByName("SELLER");
        verify(sellerEntityMapper).toEntity(seller);
        verify(userRepository).save(userEntity);

        // Optionally assert that the role was set correctly
        assertEquals(roleEntity, userEntity.getRole());
    }
}
