package com.carneiro.ms_usuarios.bussiness.service;

import com.carneiro.ms_usuarios.bussiness.dtoIn.AuthRequestDTO;
import com.carneiro.ms_usuarios.bussiness.dtoOut.AuthResponseDTO;
import com.carneiro.ms_usuarios.infrastructure.entity.Usuario;
import com.carneiro.ms_usuarios.infrastructure.exceptions.BusinessException;
import com.carneiro.ms_usuarios.infrastructure.exceptions.ResourceNotFoundException;
import com.carneiro.ms_usuarios.infrastructure.repository.UsuarioRepository;
import com.carneiro.ms_usuarios.infrastructure.security.JwtService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthResponseDTO login (AuthRequestDTO requestDTO){
        Usuario usuario = usuarioRepository.findByEmail(requestDTO.getEmail().trim().toLowerCase())
                .orElseThrow(() -> new BusinessException("Email não encontrado"));
        if (!passwordEncoder.matches(requestDTO.getSenha(), usuario.getSenha())){
            throw new BusinessException("Email ou senha inválidos");
        }
        String token = jwtService.generateToken(usuario.getEmail());
        return new AuthResponseDTO(token);
    }
}
