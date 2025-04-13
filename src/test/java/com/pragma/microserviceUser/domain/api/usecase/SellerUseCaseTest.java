package com.pragma.microserviceUser.domain.api.usecase;

import com.pragma.microserviceUser.adapters.driven.jpa.mysql.exception.InvalidDataException;
import com.pragma.microserviceUser.domain.model.Seller;
import com.pragma.microserviceUser.domain.spi.ISellerPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SellerUseCaseTest {

    private ISellerPersistencePort sellerPersistencePort;
    private PasswordEncoder passwordEncoder;
    private SellerUseCase sellerUseCase;

    @BeforeEach
    void setUp() {
        sellerPersistencePort = mock(ISellerPersistencePort.class);
        passwordEncoder = mock(PasswordEncoder.class);
        sellerUseCase = new SellerUseCase(sellerPersistencePort, passwordEncoder);
    }

    @Test
    void createSeller_ValidData_SavesSeller() {
        Seller seller = new Seller(
                null,
                "Juan",
                "Pérez",
                "1234567890",
                "+573001112233",
                LocalDate.of(2000, 1, 1),
                "juan@email.com",
                "password123",
                null
        );



        when(passwordEncoder.encode("password123")).thenReturn("encryptedPassword");

        sellerUseCase.createSeller(seller);

        ArgumentCaptor<Seller> captor = ArgumentCaptor.forClass(Seller.class);
        verify(sellerPersistencePort).saveSeller(captor.capture());
        Seller savedSeller = captor.getValue();

        assertEquals("encryptedPassword", savedSeller.getPassword());
        assertEquals("SELLER", savedSeller.getRole());
    }

    @Test
    void createSeller_MissingField_ThrowsException() {
        Seller seller = new Seller(
                null,
                null,  // Nombre faltante
                "Pérez",
                "1234567890",
                "+573001112233",
                LocalDate.of(2000, 1, 1),
                "juan@email.com",
                "password123",
                null
        );

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> sellerUseCase.createSeller(seller)
        );

        assertEquals("Todos los campos son obligatorios.", exception.getMessage());
        verifyNoInteractions(passwordEncoder, sellerPersistencePort);
    }


    @Test
    void createSeller_InvalidPhone_ThrowsException() {
        Seller seller = new Seller(
                null,
                "Juan",
                "Pérez",
                "1234567890",
                "invalid-phone",  // Teléfono con formato inválido
                LocalDate.of(2000, 1, 1),
                "juan@email.com",
                "password123",
                null
        );

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> sellerUseCase.createSeller(seller)
        );

        assertEquals("El celular debe tener un formato válido (hasta 13 caracteres, puede contener '+').", exception.getMessage());

    }


    @Test
    void createSeller_UnderageSeller_ThrowsException() {
        Seller seller = new Seller(
                null,
                "Juan",
                "Pérez",
                "1234567890",
                "+573001112233",
                LocalDate.of(2010, 1, 1), // Cambié la fecha de nacimiento para hacerlo menor de edad
                "juan@email.com",
                "password123",
                null
        );

        InvalidDataException exception = assertThrows(
                InvalidDataException.class,
                () -> sellerUseCase.createSeller(seller)
        );

        assertEquals("El vendedor debe ser mayor de edad.", exception.getMessage());
    }

}
