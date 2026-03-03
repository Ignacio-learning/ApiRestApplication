package com.desafioAlura.ApiRest.controller;

import com.desafioAlura.ApiRest.infra.security.JWTTokenData;
import com.desafioAlura.ApiRest.infra.security.TokenService;
import com.desafioAlura.ApiRest.user.User;
import com.desafioAlura.ApiRest.user.UserAuthenticationData;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AuthenticationController {
    @Autowired
    private AuthenticationManager manager;
    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity login(@RequestBody @Valid UserAuthenticationData data) {
        var authToken = new UsernamePasswordAuthenticationToken(data.login(), data.password());
        var authenticatedUser = manager.authenticate(authToken);
        var jwtToken = tokenService.generateToken((User) authenticatedUser.getPrincipal());
        return ResponseEntity.ok(new JWTTokenData(jwtToken));
    }
}