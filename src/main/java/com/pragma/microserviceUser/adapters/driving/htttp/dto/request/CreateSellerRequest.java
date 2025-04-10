package com.pragma.microserviceUser.adapters.driving.htttp.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CreateSellerRequest {

    @NotBlank(message = "El nombre es obligatorio.")
    private String name;

    @NotBlank(message = "El apellido es obligatorio.")
    private String lastName;

    @NotBlank(message = "El documento de identidad es obligatorio.")
    @Pattern(regexp = "\\d+", message = "El documento de identidad debe contener solo números.")
    private String identityDocument;

    @NotBlank(message = "El celular es obligatorio.")
    @Pattern(regexp = "^\\+?[0-9]{1,13}$", message = "El celular debe ser válido, máximo 13 dígitos y puede contener '+'.")
    private String cellular;

    @NotNull(message = "La fecha de nacimiento es obligatoria.")
    private LocalDate birthdate;

    @NotBlank(message = "El correo es obligatorio.")
    @Email(message = "El correo debe tener un formato válido.")
    private String mail;

    @NotBlank(message = "La contraseña es obligatoria.")
    private String password;
}