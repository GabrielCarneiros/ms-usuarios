package com.carneiro.ms_usuarios.bussiness.dtoIn;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioRequestDTO {

    @NotBlank(message = "O nome é obrigatório")
    private String nome;
    @NotBlank(message = "O email é obrigatório")
    @Email
    private String email;
    @NotBlank(message = "A senha é obrigatória")
    @Size(min = 8)
    private String senha;


}
