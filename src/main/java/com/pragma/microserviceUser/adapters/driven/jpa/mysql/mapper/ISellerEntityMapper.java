package com.pragma.microserviceUser.adapters.driven.jpa.mysql.mapper;

import com.pragma.microserviceUser.adapters.driven.jpa.mysql.entity.RoleEntity;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.entity.UserEntity;
import com.pragma.microserviceUser.domain.model.Seller;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ISellerEntityMapper {

    @Mapping(source = "role.name", target = "role")
    Seller toModel(UserEntity entity);

    @Mapping(target = "role", ignore = true) // Se asigna manualmente en el adapter
    UserEntity toEntity(Seller seller);
}

