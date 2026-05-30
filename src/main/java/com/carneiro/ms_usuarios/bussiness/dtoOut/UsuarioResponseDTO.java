package com.carneiro.ms_usuarios.bussiness.dtoOut;

import com.carneiro.ms_usuarios.infrastructure.enums.Role;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioResponseDTO {
    private Long id;
    private String nome;
    private String email;
    private Role role;
}
