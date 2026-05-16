package com.example.exam.controller;

import com.example.exam.model.PetCreateRequest;
import com.example.exam.model.PetCreateResponse;
import com.example.exam.model.PetResponse;
import com.example.exam.service.PetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pet")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping("/{petId}")
    public ResponseEntity<PetResponse> getPetById(@PathVariable Long petId) {
        PetResponse response = petService.getPetById(petId);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<PetCreateResponse> createPet(@RequestBody PetCreateRequest request) {
        PetCreateResponse response = petService.createPet(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
