package com.pragma.microserviceUser.adapters.driving.htttp.controller;

import com.pragma.microserviceUser.adapters.driving.htttp.dto.request.CreateSellerRequest;
import com.pragma.microserviceUser.adapters.driving.htttp.mapper.ISellerRequestMapper;
import com.pragma.microserviceUser.domain.api.ISellerServicePort;
import com.pragma.microserviceUser.domain.model.Seller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/sellers")
@RequiredArgsConstructor
public class SellerRestControllerAdapter {

    private final ISellerServicePort sellerServicePort;
    private final ISellerRequestMapper sellerRequestMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createSeller(@RequestBody @Valid CreateSellerRequest request) {
        Seller seller = sellerRequestMapper.toSeller(request);
        sellerServicePort.createSeller(seller);
    }
}