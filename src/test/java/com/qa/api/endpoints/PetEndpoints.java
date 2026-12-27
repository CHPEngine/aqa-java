package com.qa.api.endpoints;

public class PetEndpoints {

    private static final String PET_API = "/v2/pet";

    public static String createPet() {
        return PET_API;
    }

    public static String getPetById(Long petId) {
        return PET_API + "/" + petId;
    }
}
