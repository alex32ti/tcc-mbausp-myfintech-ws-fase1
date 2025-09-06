package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.CreditProcessComment;
import com.alex32ti.mfws.model.CreditProcessStagesEnum;
import com.alex32ti.mfws.model.AssistenceStatusEnum;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@NoArgsConstructor
public class CreditProcessCommentDto {

    private Long id;
    private Long assistenceId;
    private Long creditRequestId;
    private String comment;
    private CreditProcessStagesEnum stage;
    private String previousStatus;
    private String actualStatus;
    private LocalDateTime createdAt;

    public CreditProcessCommentDto(CreditProcessComment assistenceComment) {
        this.id = assistenceComment.getId();
        this.stage = assistenceComment.getStage();
        this.creditRequestId = assistenceComment.getCreditRequest() != null ? assistenceComment.getCreditRequest().getId() : null;
        this.assistenceId=  assistenceComment.getAssistence() != null ? assistenceComment.getAssistence().getId() : null;
        this.comment = assistenceComment.getComment();
        
        this.previousStatus = assistenceComment.getPreviousStatus();
        this.actualStatus = assistenceComment.getActualStatus();
        this.createdAt = assistenceComment.getCreatedAt();
    }

    public static List<CreditProcessCommentDto> fromList(List<CreditProcessComment> assistenceComments) {
        return assistenceComments.stream()
                .map(CreditProcessCommentDto::new)
                .collect(Collectors.toList());
    }
}
