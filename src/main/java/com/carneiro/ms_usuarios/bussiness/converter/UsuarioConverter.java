package com.carneiro.ms_usuarios.bussiness.converter;

import com.carneiro.ms_usuarios.bussiness.dtoIn.UsuarioRequestDTO;
import com.carneiro.ms_usuarios.bussiness.dtoOut.UsuarioResponseDTO;
import com.carneiro.ms_usuarios.infrastructure.entity.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioConverter {
    public Usuario paraEntity(UsuarioRequestDTO dto){
        return Usuario.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .senha(dto.getSenha())

                .build();
    }
    //-------------------------------------------------------------
    public UsuarioResponseDTO paraResponseDTO(Usuario usuario){
        return UsuarioResponseDTO.builder()
                .id(usuario.getId())
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .role(usuario.getRole())

                .build();
    }
}
