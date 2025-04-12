package com.pragma.microserviceUser.adapters.driving.htttp.mapper;

import com.pragma.microserviceUser.adapters.driving.htttp.dto.response.SellerResponse;
import com.pragma.microserviceUser.domain.model.Seller;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ISellerResponseMapper {

    SellerResponse toResponse(Seller seller);
}