package com.pragma.microserviceUser.adapters.driving.htttp.mapper;

import com.pragma.microserviceUser.adapters.driving.htttp.dto.request.CreateSellerRequest;
import com.pragma.microserviceUser.domain.model.Seller;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ISellerRequestMapper {

    Seller toSeller(CreateSellerRequest request);
}