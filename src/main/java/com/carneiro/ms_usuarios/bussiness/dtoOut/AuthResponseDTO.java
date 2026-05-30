package com.carneiro.ms_usuarios.bussiness.dtoOut;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthResponseDTO {
    private String token;
}
