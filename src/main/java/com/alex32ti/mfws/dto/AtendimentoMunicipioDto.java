package com.alex32ti.mfws.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AtendimentoMunicipioDto {
    
    private String municipio;
    private Long quantidade;

    public AtendimentoMunicipioDto(String municipio, Number quantidade) {
        this.municipio = municipio;
        this.quantidade = quantidade != null ? quantidade.longValue() : 0L;
    }
}
