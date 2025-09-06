package com.alex32ti.mfws.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ClientCreateDto {

    @NotBlank(message = "Nome é obrigatório")
    private String name;

    @NotBlank(message = "E-mail é obrigatório")
    private String email;

    @NotBlank(message = "CPF é obrigatório")
    private String documentNumber;

    private String phoneNumber;

    @NotBlank(message = "Endereço é obrigatório para clientes")
    private String endereco;

    @NotBlank(message = "Cidade é obrigatória para clientes")
    private String cidade;

    @NotBlank(message = "Estado é obrigatório para clientes")
    private String estado;

    @NotBlank(message = "Senha é obrigatória")
    private String password;

    public ClientCreateDto(String name, String email, String documentNumber, String phoneNumber, 
                          String endereco, String cidade, String estado, String password) {
        this.name = name;
        this.email = email;
        this.documentNumber = documentNumber;
        this.phoneNumber = phoneNumber;
        this.endereco = endereco;
        this.cidade = cidade;
        this.estado = estado;
        this.password = password;
    }
}
