package com.churninsight.backend.config;

import com.churninsight.backend.entities.Usuario;
import com.churninsight.backend.enums.Rol;
import com.churninsight.backend.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username:admin}")
    private String adminUsername;

    @Value("${app.admin.password:}")
    private String adminPassword;

    @Override
    public void run(String... args) throws Exception {
        // Crea el usuario administrador solo si no existen usuarios y se definió ADMIN_PASSWORD
        if (usuarioRepository.count() == 0 && adminPassword != null && !adminPassword.isBlank()) {
            Usuario admin = new Usuario();
            admin.setUsername(adminUsername);
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setRol(Rol.ADMIN);
            usuarioRepository.save(admin);
            System.out.println("Usuario administrador inicial creado para: " + adminUsername);
        }
    }
}
