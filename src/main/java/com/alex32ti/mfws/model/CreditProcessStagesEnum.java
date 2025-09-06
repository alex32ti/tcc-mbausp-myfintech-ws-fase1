package com.alex32ti.mfws.model;

import java.util.List;

public enum CreditProcessStagesEnum {

     ASSISTENCE("assistance")
    ,ASSESSMENT("assessment")
    ,MANAGEMENT("management");
    
    private String description;

    CreditProcessStagesEnum(String description) {
        this.description = description;
    }

   
    
}
