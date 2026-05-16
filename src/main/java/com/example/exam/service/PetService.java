package com.example.exam.service;

import com.example.exam.client.PetStoreClient;
import com.example.exam.model.Pet;
import com.example.exam.model.PetCreateRequest;
import com.example.exam.model.PetCreateResponse;
import com.example.exam.model.PetResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PetService {

    private static final Logger log = LoggerFactory.getLogger(PetService.class);

    private final PetStoreClient petStoreClient;

    public PetService(PetStoreClient petStoreClient) {
        this.petStoreClient = petStoreClient;
    }

    public PetResponse getPetById(Long petId) {
        log.info("Buscando mascota con id: {}", petId);

        Pet pet = petStoreClient.getPetById(petId);

        log.info("Mascota encontrada - id: {}, name: {}, status: {}", pet.getId(), pet.getName(), pet.getStatus());

        PetResponse response = new PetResponse(pet.getId(), pet.getName(), pet.getStatus());

        log.info("Enviando respuesta para la mascota: {}", response.getName());
        return response;
    }

    public PetCreateResponse createPet(PetCreateRequest request) {
        log.info("Registrando nueva mascota - name: {}, status: {}", request.getName(), request.getStatus());

        Pet pet = new Pet(request.getId(), request.getName(), request.getStatus());
        Pet created = petStoreClient.createPet(pet);

        log.info("Mascota registrada exitosamente - id: {}, name: {}, status: {}", created.getId(), created.getName(), created.getStatus());

        String transactionId = UUID.randomUUID().toString();
        LocalDateTime dateCreated = LocalDateTime.now();

        PetCreateResponse response = new PetCreateResponse(transactionId, dateCreated, created.getStatus(), created.getName());

        log.info("Transacción completada - transactionId: {}, name: {}, status: {}", response.getTransactionId(), response.getName(), response.getStatus());

        return response;
    }
}
