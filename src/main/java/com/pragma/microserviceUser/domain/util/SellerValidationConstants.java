package com.pragma.microserviceUser.domain.util;

public class SellerValidationConstants {

    private SellerValidationConstants() {
        throw new IllegalStateException("Utility class");
    }

    public static final String ROLE_SELLER = "SELLER";

    public static final String ERROR_REQUIRED_FIELDS = "Todos los campos son obligatorios.";
    public static final String ERROR_DOCUMENT_NUMERIC = "El documento de identidad debe ser numérico.";
    public static final String ERROR_PHONE_FORMAT = "El celular debe tener un formato válido (hasta 13 caracteres, puede contener '+').";
    public static final String ERROR_EMAIL_FORMAT = "El correo tiene un formato inválido.";
    public static final String ERROR_UNDERAGE = "El vendedor debe ser mayor de edad.";

    public static final String IDENTITY_DOCUMENT_REGEX = "\\d+";
    public static final String PHONE_REGEX = "^\\+?[0-9]{1,13}$";
    public static final String EMAIL_REGEX = "^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
}
