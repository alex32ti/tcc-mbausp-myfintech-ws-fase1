package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.LoanType;
import com.alex32ti.mfws.model.PersonTypeEnum;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class LoanTypeDto {

    private Long id;
    private String name;
    private String description;
    private PersonTypeEnum personType;


    public LoanTypeDto(LoanType l) {
        this.id = l.getId();
        this.name = l.getName();
        this.description = l.getDescription();
        this.personType = l.getPersonType();

    }

    public LoanTypeDto(Long id, String name, String description, PersonTypeEnum personType) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.personType = personType;
    }

    public static List<LoanTypeDto> convert(List<LoanType> list) {
        return list.stream().map(LoanTypeDto::new).toList();
    }

}
