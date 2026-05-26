package com.tecsup.petclinic.services;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.tecsup.petclinic.entities.Owner;
import com.tecsup.petclinic.exception.OwnerNotFoundException;

@SpringBootTest
public class OwnerServiceTest {

    private static final Logger logger = LoggerFactory.getLogger(OwnerServiceTest.class);

    @Autowired
    private OwnerService ownerService;

    @Test
    public void testFindOwnerById() {
        long ID = 1;
        String LAST_NAME = "Franklin"; // El ID 1 en data.sql es George Franklin
        Owner owner = null;

        try {
            owner = ownerService.findById(ID);
        } catch (OwnerNotFoundException e) {
            assertThat(e.getMessage(), false);
        }

        logger.info("" + owner);
        assertThat(owner.getLastName(), is(LAST_NAME));
    }

    @Test
    public void testFindOwnerByLastName() {
        String FIND_LAST_NAME = "Davis";
        int SIZE_EXPECTED = 2; // En nuestro data.sql hay 2 Davis

        List<Owner> owners = ownerService.findByLastName(FIND_LAST_NAME);
        assertThat(owners.size(), is(SIZE_EXPECTED));
    }

    @Test
    public void testCreateOwner() {
        String FIRST_NAME = "Alice";
        String LAST_NAME = "Wonderland";
        String CITY = "London";
        String TELEPHONE = "123456789";

        Owner owner = new Owner(FIRST_NAME, LAST_NAME, CITY, TELEPHONE);
        Owner ownerCreated = ownerService.create(owner);

        logger.info("OWNER CREATED: " + ownerCreated);

        assertThat(ownerCreated.getId(), notNullValue());
        assertThat(ownerCreated.getFirstName(), is(FIRST_NAME));
        assertThat(ownerCreated.getLastName(), is(LAST_NAME));
    }

    @Test
    public void testUpdateOwner() {
        String FIRST_NAME = "Bob";
        String LAST_NAME = "Builder";
        String CITY = "New York";
        String TELEPHONE = "987654321";
        
        String UP_FIRST_NAME = "Robert"; // Nombre actualizado

        Owner owner = new Owner(FIRST_NAME, LAST_NAME, CITY, TELEPHONE);
        Owner ownerCreated = ownerService.create(owner);
        long create_id = ownerCreated.getId();

        // Actualizamos el nombre
        ownerCreated.setFirstName(UP_FIRST_NAME);
        Owner upgradeOwner = ownerService.update(ownerCreated);

        assertThat(create_id, notNullValue());
        assertThat(upgradeOwner.getId(), is(create_id));
        assertThat(upgradeOwner.getFirstName(), is(UP_FIRST_NAME));
    }

    @Test
    public void testDeleteOwner() {
        String FIRST_NAME = "Ghost";
        String LAST_NAME = "Rider";
        String CITY = "Texas";
        String TELEPHONE = "000000000";

        Owner owner = new Owner(FIRST_NAME, LAST_NAME, CITY, TELEPHONE);
        owner = ownerService.create(owner);
        logger.info("OWNER TO DELETE: " + owner);

        try {
            ownerService.delete(owner.getId());
        } catch (OwnerNotFoundException e) {
            assertThat(e.getMessage(), false);
        }

        try {
            ownerService.findById(owner.getId());
            assertThat(true, is(false)); // Debería fallar si lo encuentra
        } catch (OwnerNotFoundException e) {
            assertThat(true, is(true)); // Éxito: No lo encontró porque fue borrado
        }
    }
}