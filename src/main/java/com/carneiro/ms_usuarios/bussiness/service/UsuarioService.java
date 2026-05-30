package com.carneiro.ms_usuarios.bussiness.service;

import com.carneiro.ms_usuarios.bussiness.converter.UsuarioConverter;
import com.carneiro.ms_usuarios.bussiness.dtoIn.UsuarioRequestDTO;
import com.carneiro.ms_usuarios.bussiness.dtoOut.UsuarioResponseDTO;
import com.carneiro.ms_usuarios.infrastructure.entity.Usuario;
import com.carneiro.ms_usuarios.infrastructure.enums.Role;
import com.carneiro.ms_usuarios.infrastructure.exceptions.BusinessException;
import com.carneiro.ms_usuarios.infrastructure.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UsuarioResponseDTO cadastrar (UsuarioRequestDTO requestDTO){
        if (usuarioRepository.existsByEmail(requestDTO.getEmail().trim().toLowerCase())){
            throw new BusinessException("email já cadastrado");
        };
        Usuario usuario = usuarioConverter.paraEntity(requestDTO);
        usuario.setEmail(requestDTO.getEmail().trim().toLowerCase());
        usuario.setSenha(passwordEncoder.encode(requestDTO.getSenha()));
        usuario.setRole(Role.ROLE_USER);
        Usuario usuarioSalvo = usuarioRepository.save(usuario);
        return usuarioConverter.paraResponseDTO(usuarioSalvo);
    }
}
