package com.metrica.inventario;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    private final PasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    @Test
    void crearUsuarioCorrectamente() {

        String hash = passwordEncoder.encode("Prueba123!");

        Usuario usuario = new Usuario(
                "Administrador de prueba",
                "admin",
                hash,
                "ADMIN"
        );

        assertEquals("Administrador de prueba", usuario.getNombre());
        assertEquals("admin", usuario.getUsername());
        assertEquals(hash, usuario.getPassword());
        assertEquals("ADMIN", usuario.getRol());
    }

    @Test
    void verificarUsuarioActivoPorDefecto() {

        Usuario usuario = new Usuario(
                "Usuario de prueba",
                "usuario",
                passwordEncoder.encode("Prueba123!"),
                "USER"
        );

        assertTrue(usuario.isActivo());
    }

    @Test
    void desactivarUsuarioCorrectamente() {

        Usuario usuario = new Usuario();

        usuario.setActivo(false);

        assertFalse(usuario.isActivo());
    }

    @Test
    void modificarRolDeUsuario() {

        Usuario usuario = new Usuario(
                "Usuario de prueba",
                "usuario",
                passwordEncoder.encode("Prueba123!"),
                "USER"
        );

        assertEquals("USER", usuario.getRol());

        usuario.setRol("ADMIN");

        assertEquals("ADMIN", usuario.getRol());
    }

    @Test
    void verificarHashSeguroDeContrasena() {

        String contrasena = "Prueba123!";
        String hash = passwordEncoder.encode(contrasena);

        Usuario usuario = new Usuario(
                "Administrador de prueba",
                "admin",
                hash,
                "ADMIN"
        );

        assertNotEquals(contrasena, usuario.getPassword());
        assertEquals(60, usuario.getPassword().length());

        assertTrue(passwordEncoder.matches(
                contrasena,
                usuario.getPassword()
        ));
    }

    @Test
    void rechazarContrasenaIncorrecta() {

        String hash = passwordEncoder.encode("Prueba123!");

        assertFalse(passwordEncoder.matches(
                "ContrasenaIncorrecta",
                hash
        ));
    }
}
