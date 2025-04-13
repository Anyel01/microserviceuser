package com.pragma.microserviceUser.domain.api.usecase;

import static com.pragma.microserviceUser.domain.util.SellerValidationConstants.*;
import com.pragma.microserviceUser.adapters.driven.jpa.mysql.exception.InvalidDataException;
import com.pragma.microserviceUser.domain.api.ISellerServicePort;
import com.pragma.microserviceUser.domain.model.Seller;
import com.pragma.microserviceUser.domain.spi.ISellerPersistencePort;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.Period;

public class SellerUseCase implements ISellerServicePort {

    private final ISellerPersistencePort sellerPersistencePort;
    private final PasswordEncoder passwordEncoder;

    public SellerUseCase(ISellerPersistencePort sellerPersistencePort, PasswordEncoder passwordEncoder) {
        this.sellerPersistencePort = sellerPersistencePort;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void createSeller(Seller seller) {
        validateSeller(seller);
        String encryptedPassword = passwordEncoder.encode(seller.getPassword());
        seller.setPassword(encryptedPassword);
        seller.setRole(ROLE_SELLER);
        sellerPersistencePort.saveSeller(seller);
    }

    private void validateSeller(Seller seller) {
        if (seller.getName() == null || seller.getLastName() == null || seller.getIdentityDocument() == null ||
                seller.getPhone() == null || seller.getEmail() == null || seller.getPassword() == null || seller.getBirthdate() == null) {
            throw new InvalidDataException("Todos los campos son obligatorios.");  // Asegúrate de que este mensaje coincida con la prueba
        }

        if (!seller.getIdentityDocument().matches(IDENTITY_DOCUMENT_REGEX)) {
            throw new InvalidDataException(ERROR_DOCUMENT_NUMERIC);
        }

        if (!seller.getPhone().matches(PHONE_REGEX)) {
            throw new InvalidDataException("El celular debe tener un formato válido (hasta 13 caracteres, puede contener '+').");  // Mensaje corregido aquí
        }

        if (!seller.getEmail().matches(EMAIL_REGEX)) {
            throw new InvalidDataException(ERROR_EMAIL_FORMAT);
        }

        if (!isAdult(seller.getBirthdate())) {
            throw new InvalidDataException(ERROR_UNDERAGE);
        }
    }


    private boolean isAdult(LocalDate birthDate) {
        return Period.between(birthDate, LocalDate.now()).getYears() >= 18;
    }
}
