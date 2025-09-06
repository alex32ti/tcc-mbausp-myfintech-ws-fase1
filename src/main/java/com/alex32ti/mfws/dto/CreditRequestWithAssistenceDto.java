package com.alex32ti.mfws.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreditRequestWithAssistenceDto {
    
    private CreditRequestDto creditRequest;
    private AssistenceDto assistance;

    public CreditRequestWithAssistenceDto(CreditRequestDto creditRequest, AssistenceDto assistance) {
        this.creditRequest = creditRequest;
        this.assistance = assistance;
    }
}
