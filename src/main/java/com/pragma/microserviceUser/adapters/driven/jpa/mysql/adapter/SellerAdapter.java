package com.pragma.microserviceUser.adapters.driven.jpa.mysql.adapter;


import com.pragma.microserviceUser.adapters.driven.jpa.mysql.entity.RoleEntity;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.entity.UserEntity;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.mapper.ISellerEntityMapper;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.repository.IRoleRepository;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.repository.IUserRepository;
import com.pragma.microserviceUser.domain.model.Seller;
import com.pragma.microserviceUser.domain.spi.ISellerPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SellerAdapter implements ISellerPersistencePort {

    private final IUserRepository userRepository;
    private final IRoleRepository roleRepository;
    private final ISellerEntityMapper sellerEntityMapper;

    @Override
    public void saveSeller(Seller seller) {
        RoleEntity roleEntity = roleRepository.findByName(seller.getRole())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado: " + seller.getRole()));

        UserEntity entity = sellerEntityMapper.toEntity(seller);
        entity.setRole(roleEntity);

        userRepository.save(entity);
    }
}

