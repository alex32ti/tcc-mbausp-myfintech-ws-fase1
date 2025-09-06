package com.alex32ti.mfws.service;


import org.springframework.stereotype.Service;

import com.alex32ti.mfws.dto.InstallmentDto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class InstalmentService {

   
    public List<InstallmentDto> calcularParcelas(BigDecimal valorFinanciado, 
    BigDecimal taxaMensal, Integer carencia, int totalParcelas, LocalDate dtLiberacao, LocalDate vencimentoInicial) {

        List<InstallmentDto> parcelas = new ArrayList<>();

        BigDecimal saldoDevedor = valorFinanciado;        
        // Parcela 0: Liberação do crédito
        parcelas.add(new InstallmentDto(
                0,
                -carencia,
                dtLiberacao,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,                
                saldoDevedor
        ));

        // Carência: juros capitalizados
        for (int i = 1; i <= carencia; i++) {
            BigDecimal juros = saldoDevedor.multiply(taxaMensal).setScale(2, RoundingMode.HALF_UP);
            saldoDevedor = saldoDevedor.add(juros).setScale(2, RoundingMode.HALF_UP);

            parcelas.add(new InstallmentDto(
                    -carencia + (i-1),
                    -carencia + i,
                    dtLiberacao.plusMonths(i),
                    BigDecimal.ZERO,
                    BigDecimal.ZERO,
                    juros,                    
                    saldoDevedor
            ));
        }

        // Parcelas com amortização (Tabela Price)
        int parcelasPrice = totalParcelas;
        BigDecimal umMaisI = BigDecimal.ONE.add(taxaMensal);
        BigDecimal potencia = umMaisI.pow(parcelasPrice);
        BigDecimal parcelaFixa = saldoDevedor
                .multiply(taxaMensal.multiply(potencia))
                .divide(potencia.subtract(BigDecimal.ONE), 2, RoundingMode.HALF_UP);

        for (int i = 1; i <= parcelasPrice; i++) {
            BigDecimal juros = saldoDevedor.multiply(taxaMensal).setScale(2, RoundingMode.HALF_UP);
            BigDecimal amortizacao = parcelaFixa.subtract(juros).setScale(2, RoundingMode.HALF_UP);
            saldoDevedor = saldoDevedor.subtract(amortizacao).setScale(2, RoundingMode.HALF_UP);

            parcelas.add(new InstallmentDto(
                    i,
                     i,
                     vencimentoInicial.plusMonths( i-1),
                    parcelaFixa,
                    amortizacao,
                    juros,                    
                    saldoDevedor
            ));
        }

        return parcelas;
    }


}


