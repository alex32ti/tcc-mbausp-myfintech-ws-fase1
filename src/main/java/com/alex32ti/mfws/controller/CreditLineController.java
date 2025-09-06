package com.alex32ti.mfws.controller;


import com.alex32ti.mfws.dto.CreditLineDto;
import com.alex32ti.mfws.service.CreditLineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/credit-line")
public class CreditLineController {

    @Autowired
    private CreditLineService creditLineService;

    @GetMapping("/{idLoanType}")
    public ResponseEntity<List<CreditLineDto>> listCreditLines(@PathVariable Long idLoanType){
        List<CreditLineDto> creditLineDtos = creditLineService.listCreditLinesByLoanType(idLoanType);

        return ResponseEntity.ok(creditLineDtos);

    }

    @GetMapping
    public ResponseEntity<List<CreditLineDto>> listAllCreditLines(){
        List<CreditLineDto> creditLineDtos = creditLineService.listCreditLines();

        return ResponseEntity.ok(creditLineDtos);

    }

    @PostMapping
    public ResponseEntity<CreditLineDto> createCreditLine(@RequestBody CreditLineDto creditLineDto){
        CreditLineDto createdCreditLine = creditLineService.createCreditLine(creditLineDto);
        return ResponseEntity.ok(createdCreditLine);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CreditLineDto> updateCreditLine(@PathVariable Long id, @RequestBody CreditLineDto creditLineDto){
        creditLineDto.setId(id);
        CreditLineDto updatedCreditLine = creditLineService.updateCreditLine(creditLineDto);
        return ResponseEntity.ok(updatedCreditLine);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCreditLine(@PathVariable Long id){
        creditLineService.deleteCreditLine(id);
        return ResponseEntity.noContent().build();
    }
}
