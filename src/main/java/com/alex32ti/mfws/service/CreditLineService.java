package com.alex32ti.mfws.service;


import com.alex32ti.mfws.model.CreditLine;
import com.alex32ti.mfws.model.LoanType;
import com.alex32ti.mfws.dto.CreditLineDto;
import com.alex32ti.mfws.repository.CreditLineRepository;
import com.alex32ti.mfws.repository.LoanTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CreditLineService {

    @Autowired
    private CreditLineRepository creditLineRepository;

    @Autowired
    private LoanTypeRepository loanTypeRepository;

    public List<CreditLineDto> listCreditLines() {
        List<CreditLine> list = creditLineRepository.findAll();
        List<CreditLineDto> listDto= CreditLineDto.convert(list);
        return listDto;
    }

    public List<CreditLineDto> listCreditLinesByLoanType(Long loanTypeId) {
        List<CreditLine> list = creditLineRepository.findByLoanType_Id(loanTypeId);
        List<CreditLineDto> listDto = CreditLineDto.convert(list);
        return listDto;
    }

    public CreditLine findCreditLine(CreditLineDto creditLine) {
        Optional<CreditLine> opCreditLine = creditLineRepository.findById(creditLine.getId());
        if(opCreditLine.isPresent()){
            return opCreditLine.get();
        }
        return null;
    }

    public CreditLineDto createCreditLine(CreditLineDto creditLineDto) {
        // Buscar o LoanType
        Optional<LoanType> loanTypeOpt = loanTypeRepository.findById(creditLineDto.getLoanType().getId());
        if (!loanTypeOpt.isPresent()) {
            throw new RuntimeException("Tipo de empréstimo não encontrado");
        }

        // Criar nova CreditLine
        CreditLine creditLine = new CreditLine(
            null,
            creditLineDto.getName(),
            creditLineDto.getDescription(),
            loanTypeOpt.get(),
            creditLineDto.getInterestRate(),
            creditLineDto.getMaxMonths(),
            creditLineDto.getMinMonths(),
            creditLineDto.getMaxAmount(),
            creditLineDto.getMinAmount(),
            creditLineDto.getMaxGracePeriod()
        );

        CreditLine savedCreditLine = creditLineRepository.save(creditLine);
        return new CreditLineDto(savedCreditLine);
    }

    public CreditLineDto updateCreditLine(CreditLineDto creditLineDto) {
        Optional<CreditLine> existingCreditLineOpt = creditLineRepository.findById(creditLineDto.getId());
        if (!existingCreditLineOpt.isPresent()) {
            throw new RuntimeException("Linha de crédito não encontrada");
        }

        // Buscar o LoanType
        Optional<LoanType> loanTypeOpt = loanTypeRepository.findById(creditLineDto.getLoanType().getId());
        if (!loanTypeOpt.isPresent()) {
            throw new RuntimeException("Tipo de empréstimo não encontrado");
        }

        // Atualizar CreditLine
        CreditLine creditLine = new CreditLine(
            creditLineDto.getId(),
            creditLineDto.getName(),
            creditLineDto.getDescription(),
            loanTypeOpt.get(),
            creditLineDto.getInterestRate(),
            creditLineDto.getMaxMonths(),
            creditLineDto.getMinMonths(),
            creditLineDto.getMaxAmount(),
            creditLineDto.getMinAmount(),
            creditLineDto.getMaxGracePeriod()
        );

        CreditLine savedCreditLine = creditLineRepository.save(creditLine);
        return new CreditLineDto(savedCreditLine);
    }

    public void deleteCreditLine(Long id) {
        Optional<CreditLine> creditLineOpt = creditLineRepository.findById(id);
        if (!creditLineOpt.isPresent()) {
            throw new RuntimeException("Linha de crédito não encontrada");
        }
        creditLineRepository.deleteById(id);
    }
}
