package com.carneiro.ms_usuarios.controller;

import com.carneiro.ms_usuarios.bussiness.dtoIn.AuthRequestDTO;
import com.carneiro.ms_usuarios.bussiness.dtoOut.AuthResponseDTO;
import com.carneiro.ms_usuarios.bussiness.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/auth")
@Tag(name = "autenticação", description = "Endpoints de autenticação")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Realizar login", description = "Autentica um usuario e retorna token JWT")
    @ApiResponse(responseCode = "200", description = "Login realizado com sucesso")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    @ApiResponse(responseCode = "401", description = "Email ou senha inválidos")
    public ResponseEntity<AuthResponseDTO> login (@Valid @RequestBody AuthRequestDTO requestDTO){
        return ResponseEntity.ok(authService.login(requestDTO));
    }
}
