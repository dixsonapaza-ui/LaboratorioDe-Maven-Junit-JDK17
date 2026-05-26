package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Owner;
import com.tecsup.petclinic.exception.OwnerNotFoundException;
import java.util.List;

public interface OwnerService {

    Owner findById(long id) throws OwnerNotFoundException;
    List<Owner> findByLastName(String lastName);
    Owner create(Owner owner);
    Owner update(Owner owner);
    void delete(long id) throws OwnerNotFoundException;
}