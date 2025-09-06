package com.alex32ti.mfws.model;

import javax.swing.plaf.PanelUI;
import java.util.List;

public enum CreditRequestStatusEnum {

    CREATED("created")
    ,IN_PROGRESS("in_progress")
    ,PENDING("pending")
    ,APPROVED("approved")    
    ,REJECTED("rejected");

    private String description;

    CreditRequestStatusEnum(String description) {
        this.description = description;
    }


    public static List<CreditRequestStatusEnum> getFinalStatuses() {
        return List.of( REJECTED,  APPROVED);
    }
    public static List<CreditRequestStatusEnum> getInProgressStatuses() {
        return List.of(CREATED, IN_PROGRESS, PENDING );
    }
}
