package com.alex32ti.mfws.controller;

import com.alex32ti.mfws.dto.EntrepreneurDto;
import com.alex32ti.mfws.service.EntrepreneurService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/entrepreneur")
public class EntrepreneurController {

    @Autowired
    private EntrepreneurService entrepreneurService;

    @PostMapping
    public ResponseEntity<EntrepreneurDto> createEntrepreneur(@Valid @RequestBody EntrepreneurDto entrepreneurDto) {
        EntrepreneurDto createdEntrepreneur = entrepreneurService.createEntrepreneur(entrepreneurDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEntrepreneur);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntrepreneurDto> updateEntrepreneur(@PathVariable Long id, @Valid @RequestBody EntrepreneurDto entrepreneurDto) {
        EntrepreneurDto updatedEntrepreneur = entrepreneurService.updateEntrepreneur(id, entrepreneurDto);
        return ResponseEntity.ok(updatedEntrepreneur);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntrepreneurDto> getEntrepreneurById(@PathVariable Long id) {
        EntrepreneurDto entrepreneur = entrepreneurService.findById(id);
        return ResponseEntity.ok(entrepreneur);
    }

    @GetMapping("/assistence/{assistenceId}")
    public ResponseEntity<EntrepreneurDto> getEntrepreneurByAssistenceId(@PathVariable Long assistenceId) {
        Optional<EntrepreneurDto> entrepreneur = entrepreneurService.findByAssistenceId(assistenceId);
        return entrepreneur.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<EntrepreneurDto> getEntrepreneurByCPF(@PathVariable String cpf) {
        Optional<EntrepreneurDto> entrepreneur = entrepreneurService.findByDocumentNumber(cpf);
        return entrepreneur.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<Page<EntrepreneurDto>> getAllEntrepreneurs(
            @PageableDefault(size = 10, sort = {"id"}) Pageable pageable) {
        Page<EntrepreneurDto> entrepreneurs = entrepreneurService.findAll(pageable);
        return ResponseEntity.ok(entrepreneurs);
    }

    @GetMapping("/occupation/{occupationId}")
    public ResponseEntity<List<EntrepreneurDto>> getEntrepreneursByOccupation(@PathVariable Integer occupationId) {
        List<EntrepreneurDto> entrepreneurs = entrepreneurService.findByOccupationId(occupationId);
        return ResponseEntity.ok(entrepreneurs);
    }

    @GetMapping("/gender/{genderId}")
    public ResponseEntity<List<EntrepreneurDto>> getEntrepreneursByGender(@PathVariable Integer genderId) {
        List<EntrepreneurDto> entrepreneurs = entrepreneurService.findByGenderId(genderId);
        return ResponseEntity.ok(entrepreneurs);
    }

    @GetMapping("/material-status/{materialStatusId}")
    public ResponseEntity<List<EntrepreneurDto>> getEntrepreneursByMaterialStatus(@PathVariable Integer materialStatusId) {
        List<EntrepreneurDto> entrepreneurs = entrepreneurService.findByMaterialStatusId(materialStatusId);
        return ResponseEntity.ok(entrepreneurs);
    }

    @GetMapping("/married")
    public ResponseEntity<List<EntrepreneurDto>> getMarriedEntrepreneurs() {
        List<EntrepreneurDto> entrepreneurs = entrepreneurService.findMarriedEntrepreneurs();
        return ResponseEntity.ok(entrepreneurs);
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<List<EntrepreneurDto>> getEntrepreneursByCity(@PathVariable String city) {
        List<EntrepreneurDto> entrepreneurs = entrepreneurService.findByCity(city);
        return ResponseEntity.ok(entrepreneurs);
    }

    @GetMapping("/state/{state}")
    public ResponseEntity<List<EntrepreneurDto>> getEntrepreneursByState(@PathVariable String state) {
        List<EntrepreneurDto> entrepreneurs = entrepreneurService.findByState(state);
        return ResponseEntity.ok(entrepreneurs);
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<EntrepreneurDto>> getEntrepreneursByClient(@PathVariable Long clientId) {
        List<EntrepreneurDto> entrepreneurs = entrepreneurService.findByClientId(clientId);
        return ResponseEntity.ok(entrepreneurs);
    }

    @GetMapping("/with-spouse")
    public ResponseEntity<List<EntrepreneurDto>> getEntrepreneursWithSpouse() {
        List<EntrepreneurDto> entrepreneurs = entrepreneurService.findEntrepreneursWithSpouse();
        return ResponseEntity.ok(entrepreneurs);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<EntrepreneurDto>> getEntrepreneursByName(@PathVariable String name) {
        List<EntrepreneurDto> entrepreneurs = entrepreneurService.findByName(name);
        return ResponseEntity.ok(entrepreneurs);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<EntrepreneurDto> getEntrepreneurByEmail(@PathVariable String email) {
        Optional<EntrepreneurDto> entrepreneur = entrepreneurService.findByEmail(email);
        return entrepreneur.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntrepreneur(@PathVariable Long id) {
        entrepreneurService.deleteEntrepreneur(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/exists/assistence/{assistenceId}")
    public ResponseEntity<Boolean> existsByAssistenceId(@PathVariable Long assistenceId) {
        boolean exists = entrepreneurService.existsByAssistenceId(assistenceId);
        return ResponseEntity.ok(exists);
    }

    @GetMapping("/exists/cpf/{cpf}")
    public ResponseEntity<Boolean> existsByCPF(@PathVariable String cpf) {
        boolean exists = entrepreneurService.existsByDocumentNumber(cpf);
        return ResponseEntity.ok(exists);
    }

    @GetMapping("/statistics/occupation")
    public ResponseEntity<List<Object[]>> getStatisticsByOccupation() {
        List<Object[]> statistics = entrepreneurService.getEntrepreneurStatisticsByOccupation();
        return ResponseEntity.ok(statistics);
    }

    @GetMapping("/statistics/gender")
    public ResponseEntity<List<Object[]>> getStatisticsByGender() {
        List<Object[]> statistics = entrepreneurService.getEntrepreneurStatisticsByGender();
        return ResponseEntity.ok(statistics);
    }

    @GetMapping("/statistics/material-status")
    public ResponseEntity<List<Object[]>> getStatisticsByMaterialStatus() {
        List<Object[]> statistics = entrepreneurService.getEntrepreneurStatisticsByMaterialStatus();
        return ResponseEntity.ok(statistics);
    }

    @GetMapping("/statistics/state")
    public ResponseEntity<List<Object[]>> getStatisticsByState() {
        List<Object[]> statistics = entrepreneurService.getEntrepreneurStatisticsByState();
        return ResponseEntity.ok(statistics);
    }

    @GetMapping("/statistics/city")
    public ResponseEntity<List<Object[]>> getStatisticsByCity() {
        List<Object[]> statistics = entrepreneurService.getEntrepreneurStatisticsByCity();
        return ResponseEntity.ok(statistics);
    }

    @GetMapping("/recent")
    public ResponseEntity<List<EntrepreneurDto>> getMostRecentEntrepreneurs() {
        List<EntrepreneurDto> entrepreneurs = entrepreneurService.findMostRecent();
        return ResponseEntity.ok(entrepreneurs);
    }

    // @GetMapping("/age-range")
    // public ResponseEntity<List<EntrepreneurDto>> getEntrepreneursByAgeRange(
    //         @RequestParam Integer minAge,
    //         @RequestParam Integer maxAge) {
    //     List<EntrepreneurDto> entrepreneurs = entrepreneurService.findByAgeRange(minAge, maxAge);
    //     return ResponseEntity.ok(entrepreneurs);
    // }

    @GetMapping("/period")
    public ResponseEntity<List<EntrepreneurDto>> getEntrepreneursByPeriod(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        LocalDateTime start = LocalDateTime.parse(startDate);
        LocalDateTime end = LocalDateTime.parse(endDate);
        List<EntrepreneurDto> entrepreneurs = entrepreneurService.findByCreatedAtBetween(start, end);
        return ResponseEntity.ok(entrepreneurs);
    }
}
