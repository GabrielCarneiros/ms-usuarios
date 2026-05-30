package com.carneiro.ms_usuarios.bussiness.dtoIn;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthRequestDTO {
    @NotBlank
    @Email
    private String email;
    @NotBlank
    private String senha;
}
