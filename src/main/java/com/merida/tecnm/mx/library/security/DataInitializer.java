package com.merida.tecnm.mx.library.security;

import com.merida.tecnm.mx.library.persistence.crud.UsuarioCrudRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private static final String SEED_EMAIL = "carlos@biblioteca.com";
    private static final String PLACEHOLDER_PASSWORD = "PENDIENTE_BCRYPT";

    private final UsuarioCrudRepository usuarioCrudRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioCrudRepository usuarioCrudRepository, PasswordEncoder passwordEncoder) {
        this.usuarioCrudRepository = usuarioCrudRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        usuarioCrudRepository.findByCorreo(SEED_EMAIL).ifPresent(usuario -> {
            String password = usuario.getPassword();
            if (PLACEHOLDER_PASSWORD.equals(password) || password == null || !password.startsWith("$2a$")) {
                usuario.setPassword(passwordEncoder.encode("123456"));
                usuarioCrudRepository.save(usuario);
            }
        });
    }
}
