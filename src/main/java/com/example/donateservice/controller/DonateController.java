package com.example.donateservice.controller;

import com.example.donateservice.model.Donate;
import com.example.donateservice.repository.DonateRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/donations")
public class DonateController {

    @Autowired
    private DonateRepository donateRepository;

    @GetMapping
    public List<Donate> getAllDonations() {
        return donateRepository.findAll();
    }

    @PostMapping
    public Donate createDonation(@Valid @RequestBody Donate donate) {
        return donateRepository.save(donate);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Donate> getDonationById(@PathVariable Long id) {
        return donateRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Donate> updateDonation(@PathVariable Long id, @Valid @RequestBody Donate updated) {
        return donateRepository.findById(id)
                .map(existing -> {
                    existing.setDonorName(updated.getDonorName());
                    existing.setAmount(updated.getAmount());
                    existing.setMessage(updated.getMessage());
                    return ResponseEntity.ok(donateRepository.save(existing));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDonation(@PathVariable Long id) {
        if (!donateRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        donateRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
