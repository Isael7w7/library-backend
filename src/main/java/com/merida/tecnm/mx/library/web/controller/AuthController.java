package com.merida.tecnm.mx.library.web.controller;

import com.merida.tecnm.mx.library.domain.service.BusinessValidationException;
import com.merida.tecnm.mx.library.persistence.crud.UsuarioCrudRepository;
import com.merida.tecnm.mx.library.persistence.entity.Usuario;
import com.merida.tecnm.mx.library.security.JwtUtil;
import com.merida.tecnm.mx.library.web.dto.AuthResponse;
import com.merida.tecnm.mx.library.web.dto.LoginRequest;
import com.merida.tecnm.mx.library.web.dto.RegisterRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UsuarioCrudRepository usuarioCrudRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtUtil jwtUtil,
            UsuarioCrudRepository usuarioCrudRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.usuarioCrudRepository = usuarioCrudRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        return new AuthResponse(jwtUtil.generateToken(request.email()), "Bearer", request.email());
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@Valid @RequestBody RegisterRequest request) {
        if (usuarioCrudRepository.findByCorreo(request.correo()).isPresent()) {
            throw new BusinessValidationException("El correo ya está registrado.");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(request.nombre());
        usuario.setApellidos(request.apellidos());
        usuario.setCorreo(request.correo());
        usuario.setPassword(passwordEncoder.encode(request.password()));
        usuarioCrudRepository.save(usuario);
        return ResponseEntity.status(201).build();
    }
}
