package com.rabb.barberbooking.infrastructure.config;
import com.rabb.barberbooking.application.port.in.BarberoUseCase;
import com.rabb.barberbooking.application.port.in.ClienteUseCase;
import com.rabb.barberbooking.application.port.in.CitaUseCase;

import com.rabb.barberbooking.application.port.out.BarberoRepositoryPort;
import com.rabb.barberbooking.application.port.out.ClienteRepositoryPort;
import com.rabb.barberbooking.application.port.out.CitaRepositoryPort;

import com.rabb.barberbooking.application.service.BarberoService;
import com.rabb.barberbooking.application.service.ClienteService;
import com.rabb.barberbooking.application.service.CitaService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public ClienteUseCase clienteUseCase(
            ClienteRepositoryPort clienteRepository
    ) {
        return new ClienteService(clienteRepository);
    }

    @Bean
    public BarberoUseCase barberoUseCase(
            BarberoRepositoryPort barberoRepository
    ) {
        return new BarberoService(barberoRepository);
    }

    @Bean
    public CitaUseCase citaUseCase(
            CitaRepositoryPort citaRepository,
            ClienteRepositoryPort clienteRepository,
            BarberoRepositoryPort barberoRepository
    ) {
        return new CitaService(
                citaRepository,
                clienteRepository,
                barberoRepository
        );
    }
}