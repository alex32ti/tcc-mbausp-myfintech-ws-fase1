package com.alex32ti.mfws.controller;

import com.alex32ti.mfws.dto.CreditProcessCommentDto;
import com.alex32ti.mfws.model.AssistenceStatusEnum;
import com.alex32ti.mfws.service.CreditProcessCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assistance-comments")
public class CreditProcessCommentController {

    @Autowired
    private CreditProcessCommentService assistenceCommentService;

    @PostMapping
    public ResponseEntity<CreditProcessCommentDto> createComment(
            @RequestParam Long assistenceId,
            @RequestParam String comment,
            @RequestParam(required = false) String previousStatus,
            @RequestParam(required = false) String actualStatus) {
        
        AssistenceStatusEnum previousStatusEnum = previousStatus != null ? 
            AssistenceStatusEnum.valueOf(previousStatus.toUpperCase()) : null;
        AssistenceStatusEnum actualStatusEnum = actualStatus != null ? 
            AssistenceStatusEnum.valueOf(actualStatus.toUpperCase()) : null;
        
        CreditProcessCommentDto createdComment = assistenceCommentService.createComment(
            assistenceId, comment, previousStatusEnum, actualStatusEnum
        );
        
        return ResponseEntity.status(HttpStatus.CREATED).body(createdComment);
    }

    @GetMapping("/assistance/{assistenceId}")
    public ResponseEntity<List<CreditProcessCommentDto>> getCommentsByAssistenceId(
            @PathVariable Long assistenceId,
            @RequestParam(defaultValue = "desc") String order) {
        
        List<CreditProcessCommentDto> comments;
        if ("asc".equalsIgnoreCase(order)) {
            comments = assistenceCommentService.getCommentsByAssistenceIdAsc(assistenceId);
        } else {
            comments = assistenceCommentService.getCommentsByAssistenceId(assistenceId);
        }
        
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreditProcessCommentDto> getCommentById(@PathVariable Long id) {
        CreditProcessCommentDto comment = assistenceCommentService.getCommentById(id);
        if (comment != null) {
            return ResponseEntity.ok(comment);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/assistance/{assistenceId}/count")
    public ResponseEntity<Long> getCommentsCount(@PathVariable Long assistenceId) {
        long count = assistenceCommentService.getCommentsCountByAssistenceId(assistenceId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/credit-request/{creditRequestId}")
    public ResponseEntity<List<CreditProcessCommentDto>> getCommentsByCreditRequestId(
            @PathVariable Long creditRequestId,
            @RequestParam(defaultValue = "desc") String order) {
        
        List<CreditProcessCommentDto> comments;
        if ("asc".equalsIgnoreCase(order)) {
            comments = assistenceCommentService.getCommentsByCreditRequestIdAsc(creditRequestId);
        } else {
            comments = assistenceCommentService.getCommentsByCreditRequestId(creditRequestId);
        }
        
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/credit-request/{creditRequestId}/count")
    public ResponseEntity<Long> getCreditRequestCommentsCount(@PathVariable Long creditRequestId) {
        long count = assistenceCommentService.getCommentsCountByCreditRequestId(creditRequestId);
        return ResponseEntity.ok(count);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        assistenceCommentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }
}
