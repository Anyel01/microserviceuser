package com.pragma.microserviceUser.adapters.driven.jpa.mysql.mapper;

import com.pragma.microserviceUser.adapters.driven.jpa.mysql.entity.SellerEntity;
import com.pragma.microserviceUser.domain.model.Seller;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ISellerEntityMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "lastName", target = "lastName")
    @Mapping(source = "identityDocument", target = "identityDocument")
    @Mapping(source = "phone", target = "phone")
    @Mapping(source = "birthdate", target = "birthdate")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "password", target = "password")  // Encrypted later
    @Mapping(source = "role", target = "role")
    Seller toModel(SellerEntity sellerEntity);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "lastName", target = "lastName")
    @Mapping(source = "identityDocument", target = "identityDocument")
    @Mapping(source = "phone", target = "phone")
    @Mapping(source = "birthdate", target = "birthdate")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "password", target = "password")
    @Mapping(source = "role", target = "role")
    SellerEntity toEntity(Seller seller);
}
