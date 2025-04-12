package com.pragma.microserviceUser.domain.api.usecase;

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
        seller.setRole("SELLER");
        sellerPersistencePort.saveSeller(seller);
    }

    private void validateSeller(Seller seller) {
        if (seller.getName() == null || seller.getLastName() == null || seller.getIdentityDocument() == null ||
                seller.getPhone() == null || seller.getEmail() == null || seller.getPassword() == null || seller.getBirthdate() == null) {
            throw new InvalidDataException("Todos los campos son obligatorios.");
        }

        if (!seller.getIdentityDocument().matches("\\d+")) {
            throw new InvalidDataException("El documento de identidad debe ser numérico.");
        }

        if (!seller.getPhone().matches("^\\+?[0-9]{1,13}$")) {
            throw new InvalidDataException("El celular debe tener un formato válido (hasta 13 caracteres, puede contener '+').");
        }

        if (!seller.getEmail().matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            throw new InvalidDataException("El correo tiene un formato inválido.");
        }

        if (!isAdult(seller.getBirthdate())) {
            throw new InvalidDataException("El vendedor debe ser mayor de edad.");
        }
    }

    private boolean isAdult(LocalDate birthDate) {
        return Period.between(birthDate, LocalDate.now()).getYears() >= 18;
    }
}