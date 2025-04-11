package com.pragma.microserviceUser.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Seller {
    private Long id;
    private String name;
    private String lastName;
    private String identityDocument;
    private String phone;
    private LocalDate birthdate;
    private String email;
    private String password;
    private String role;
}