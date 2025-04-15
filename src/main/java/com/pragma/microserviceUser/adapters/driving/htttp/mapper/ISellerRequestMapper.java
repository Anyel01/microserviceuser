package com.pragma.microserviceUser.adapters.driving.htttp.mapper;

import com.pragma.microserviceUser.adapters.driving.htttp.dto.request.CreateSellerRequest;
import com.pragma.microserviceUser.domain.model.Seller;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ISellerRequestMapper {
    @Mappings({
            @Mapping(source = "name", target = "name"),
            @Mapping(source = "lastName", target = "lastName"),
            @Mapping(source = "identityDocument", target = "identityDocument"),
            @Mapping(source = "phone", target = "phone"),
            @Mapping(source = "birthdate", target = "birthdate"),
            @Mapping(source = "email", target = "email"),
            @Mapping(source = "password", target = "password"),
            @Mapping(target = "role", expression = "java(\"SELLER\")"),
            @Mapping(target = "id", ignore = true) // Ignora la propiedad 'id'
    })
    Seller toSeller(CreateSellerRequest request);
}
