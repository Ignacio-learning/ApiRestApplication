package com.desafioAlura.ApiRest;

import com.desafioAlura.ApiRest.user.User;
import com.desafioAlura.ApiRest.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;


@SpringBootApplication
public class ApiRestApplication implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(ApiRestApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Verifica si el usuario existe para no duplicarlo
        if (userRepository.findByLogin("ignacio") == null) {
            // Spring Security encripta la contraseña usando tu propia configuración
            String claveEncriptada = passwordEncoder.encode("123456");
            User usuario = new User(null, "ignacio", claveEncriptada);
            userRepository.save(usuario);
            System.out.println("✅ USUARIO DE PRUEBA CREADO EXITOSAMENTE EN MYSQL ✅");
        }
    }
}