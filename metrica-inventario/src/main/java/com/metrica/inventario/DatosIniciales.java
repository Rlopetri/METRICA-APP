package com.metrica.inventario;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DatosIniciales implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DatosIniciales(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        if (!usuarioRepository.existsByUsername("admin")) {

            String password = System.getenv(
                    "METRICA_ADMIN_PASSWORD");

            if (password == null || password.isBlank()) {
                System.out.println(
                        "Usuario administrador pendiente de configurar");
                return;
            }

            Usuario administrador = new Usuario(
                    "Administrador del sistema",
                    "admin",
                    passwordEncoder.encode(password),
                    "ADMIN"
            );

            usuarioRepository.save(administrador);

            System.out.println(
                    "Usuario administrador creado correctamente");
        }
    }
}
