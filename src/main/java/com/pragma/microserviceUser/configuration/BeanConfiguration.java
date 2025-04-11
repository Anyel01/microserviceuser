package com.pragma.microserviceUser.configuration;

import com.pragma.microserviceUser.domain.api.ISellerServicePort;
import com.pragma.microserviceUser.domain.api.usecase.SellerUseCase;
import com.pragma.microserviceUser.domain.spi.ISellerPersistencePort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class BeanConfiguration {

    @Bean
    public ISellerServicePort sellerServicePort(ISellerPersistencePort sellerPersistencePort, PasswordEncoder passwordEncoder) {
        return new SellerUseCase(sellerPersistencePort, passwordEncoder);
    }

}
