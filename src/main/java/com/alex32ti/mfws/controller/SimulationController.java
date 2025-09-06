package com.alex32ti.mfws.controller;

import com.alex32ti.mfws.dto.InstallmentDto;
import com.alex32ti.mfws.dto.SimulationRequestDto;
import com.alex32ti.mfws.service.AssistenceService;
import com.alex32ti.mfws.service.SimulationService;
import com.alex32ti.mfws.service.InstalmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/simulation")
public class SimulationController {

    @Autowired
    private SimulationService simulationService;

    @Autowired
    private AssistenceService assistenceService;

    @Autowired
    private InstalmentService instalmentService;

    @PostMapping("/simulate")
    public ResponseEntity<List<InstallmentDto>> simulate(@RequestBody() SimulationRequestDto simulationRequest){


        List<InstallmentDto> installments = simulationService.simulate(simulationRequest);
        return ResponseEntity.ok(installments);
    }

    @PostMapping("/calculate-installments")
    public ResponseEntity<List<InstallmentDto>> calculateInstallments(@RequestBody() SimulationRequestDto simulationRequest){
        // Usar InstalmentService para calcular as parcelas com o novo algoritmo
        List<InstallmentDto> installments = instalmentService.calcularParcelas(
            simulationRequest.getAmount(),
            simulationRequest.getCreditLine().getInterestRate().divide(java.math.BigDecimal.valueOf(100)), // Converter % para decimal
            simulationRequest.getGracePeriod() != null ? simulationRequest.getGracePeriod() : 0,
            simulationRequest.getMonths(),
            java.time.LocalDate.now(), // Data de liberação
            java.time.LocalDate.now().plusMonths(simulationRequest.getGracePeriod() != null ? simulationRequest.getGracePeriod() + 1 : 1) // Vencimento inicial
        );
        return ResponseEntity.ok(installments);
    }


    @PostMapping("/create-assistance")
    public ResponseEntity<String> createAssistance(@RequestBody() SimulationRequestDto simulationRequest){

        Long assistenceID = assistenceService.createAssistence(simulationRequest);
        return ResponseEntity.ok(assistenceID.toString());

    }



}
