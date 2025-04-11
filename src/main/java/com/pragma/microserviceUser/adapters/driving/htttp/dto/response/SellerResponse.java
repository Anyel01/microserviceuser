package com.pragma.microserviceUser.adapters.driving.htttp.dto.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SellerResponse {

    private Long id;
    private String name;
    private String lastName;
    private String identityDocument;
    private String phone;
    private LocalDate birthdate;
    private String email;
    private String role;
}