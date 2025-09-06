package com.alex32ti.mfws.service;


import com.alex32ti.mfws.dto.InstallmentDto;
import com.alex32ti.mfws.dto.SimulationRequestDto;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class SimulationService {

    public  List<InstallmentDto> simulate(SimulationRequestDto s) {

                  System.out.println("simulationRequestService > simulate: " + s);

                List<InstallmentDto> list = new ArrayList<>();

                BigDecimal interestRate = s.getCreditLine().getInterestRate().divide(BigDecimal.valueOf(100));
//                System.out.println("SimulationRequest: " + s);
//                System.out.println("interestRate: " + interestRate);
//                System.out.println("s.amount * interestRate: " + (s.getAmount() * interestRate));

                double installmentValueDouble = ((s.getAmount().doubleValue() * interestRate.doubleValue()) / (1 - Math.pow(1 + interestRate.doubleValue(), -s.getMonths())));
                BigDecimal installmentValue= BigDecimal.valueOf(installmentValueDouble).setScale(2, BigDecimal.ROUND_HALF_UP);

                LocalDate today = LocalDate.now();

                for (int i = 0; i < s.getMonths(); i++) {
                    LocalDate installmentDate = today.plusMonths(i + 1);
                    InstallmentDto installment = new InstallmentDto(0L,i + 1, installmentDate, installmentValue);
                    list.add(installment);
                }
                s.setInstallments(list);

                System.out.println("Installment[] > list: " + list);
                return list;



    }

}
