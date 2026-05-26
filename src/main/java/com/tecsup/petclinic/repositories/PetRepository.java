package com.tecsup.petclinic.repositories;

import com.tecsup.petclinic.entities.Pet;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PetRepository extends CrudRepository<Pet, Long> {
    List<Pet> findByName(String name);
    List<Pet> findByOwnerId(Integer ownerId);
    List<Pet> findByTypeId(Integer typeId);
}