package com.alex32ti.mfws.controller;


import com.alex32ti.mfws.dto.LoanTypeDto;
import com.alex32ti.mfws.service.LoanTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/loan")
public class LoanController {

    @Autowired
    private LoanTypeService loanTypeService;

    @GetMapping("/type-list")
    public ResponseEntity<List<LoanTypeDto>> listLoanTypes(){
        List<LoanTypeDto> loanTypeDtos = loanTypeService.listLoanTypes();

        return ResponseEntity.ok(loanTypeDtos);

    }



}
