package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Pet;
import com.tecsup.petclinic.exception.PetNotFoundException;
import java.util.List;

public interface PetService {
    Pet findById(long id) throws PetNotFoundException;
    List<Pet> findByName(String name);
    List<Pet> findByTypeId(Integer typeId);
    List<Pet> findByOwnerId(Integer ownerId);
    Pet create(Pet pet);
    Pet update(Pet pet);
    void delete(long id) throws PetNotFoundException;
}