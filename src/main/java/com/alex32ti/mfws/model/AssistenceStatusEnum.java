package com.alex32ti.mfws.model;

import javax.swing.plaf.PanelUI;
import java.util.List;

public enum AssistenceStatusEnum {

    CREATED("created")
    ,IN_PROGRESS("in_progress")
    ,PENDING("pending")
    , APPROVED("approved")
    ,CONVERTED("converted")
    ,REJECTED("rejected")
    ,NOT_INTERESTED("not_interested")
    ,CANCELED("canceled");

    private String description;

    AssistenceStatusEnum(String description) {
        this.description = description;
    }


    public static List<AssistenceStatusEnum> getFinalStatuses() {
        return List.of(CONVERTED, REJECTED, NOT_INTERESTED, CANCELED);
    }
    public static List<AssistenceStatusEnum> getInProgressStatuses() {
        return List.of(IN_PROGRESS, PENDING, APPROVED);
    }
}
