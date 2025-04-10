package com.pragma.microserviceUser.domain.api.usecase;

import com.pragma.microserviceUser.domain.api.ISellerServicePort;
import com.pragma.microserviceUser.domain.model.Seller;
import com.pragma.microserviceUser.domain.spi.ISellerPersistencePort;

import java.time.LocalDate;
import java.time.Period;

public class SellerUseCase implements ISellerServicePort {

    private final ISellerPersistencePort sellerPersistencePort;
    private final PasswordEncryptor passwordEncryptor;

    public SellerUseCase(ISellerPersistencePort sellerPersistencePort, PasswordEncryptor passwordEncryptor) {
        this.sellerPersistencePort = sellerPersistencePort;
        this.passwordEncryptor = passwordEncryptor;
    }

    @Override
    public void createSeller(Seller seller) {
        validateSeller(seller);
        String encryptedPassword = passwordEncryptor.encrypt(seller.getClave());
        seller.setPassword(encryptedPassword);
        seller.setRole("SELLER");
        sellerPersistencePort.saveSeller(seller);
    }

    private void validateSeller(Seller seller) {
        if (seller.getName() == null || seller.getApellido() == null || seller.getidentityDocument() == null ||
                seller.getCellular() == null || seller.getCorreo() == null || seller.getClave() == null || seller.getFechaNacimiento() == null) {
            throw new InvalidDataException("Todos los campos son obligatorios.");
        }

        if (!seller.getDocumentoDeIdentidad().matches("\\d+")) {
            throw new InvalidDataException("El documento de identidad debe ser numérico.");
        }

        if (!seller.getCellular().matches("^\\+?[0-9]{1,13}$")) {
            throw new InvalidDataException("El celular debe tener un formato válido (hasta 13 caracteres, puede contener '+').");
        }

        if (!seller.getmail().matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            throw new InvalidDataException("El correo tiene un formato inválido.");
        }

        if (!isAdult(seller.getbirthdate())) {
            throw new InvalidDataException("El vendedor debe ser mayor de edad.");
        }
    }

    private boolean isAdult(LocalDate birthDate) {
        return Period.between(birthDate, LocalDate.now()).getYears() >= 18;
    }
}