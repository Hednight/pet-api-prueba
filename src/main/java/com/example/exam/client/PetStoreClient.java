package com.example.exam.client;

import com.example.exam.model.Pet;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PetStoreClient {

    private static final String BASE_URL = "https://petstore.swagger.io/v2";

    private final RestTemplate restTemplate;

    public PetStoreClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Pet getPetById(Long petId) {
        String url = BASE_URL + "/pet/" + petId;
        return restTemplate.getForObject(url, Pet.class);
    }

    public Pet createPet(Pet pet) {
        String url = BASE_URL + "/pet";
        return restTemplate.postForObject(url, pet, Pet.class);
    }
}
