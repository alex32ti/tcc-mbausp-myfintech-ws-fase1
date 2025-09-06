package com.alex32ti.mfws.service;

import com.alex32ti.mfws.model.LoanType;
import com.alex32ti.mfws.dto.LoanTypeDto;
import com.alex32ti.mfws.repository.LoanTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanTypeService {

    @Autowired
    private LoanTypeRepository loanTypeRepository;

    public List<LoanTypeDto> listLoanTypes() {
        List<LoanType> list = loanTypeRepository.findAll();
        List<LoanTypeDto> listDto= LoanTypeDto.convert(list);
        return listDto;
    }

}
