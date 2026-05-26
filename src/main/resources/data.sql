-- Datos de propietarios (Owners) para las pruebas
-- ID 1: Apellido "Franklin" -> para testFindOwnerById
-- Apellido "Davis": 2 registros -> para testFindOwnerByLastName
INSERT INTO owners (first_name, last_name, city, telephone) VALUES ('George', 'Franklin', 'Madison', '6085551023');
INSERT INTO owners (first_name, last_name, city, telephone) VALUES ('Betty', 'Davis', 'Sun Prairie', '6085551749');
INSERT INTO owners (first_name, last_name, city, telephone) VALUES ('Eduardo', 'Rodriquez', 'McFarland', '6085558763');
INSERT INTO owners (first_name, last_name, city, telephone) VALUES ('Harold', 'Davis', 'Windsor', '6085553198');

-- Datos de mascotas (Pets)
INSERT INTO pets (name, owner_id, type_id) VALUES ('Leo',      1,  5);
INSERT INTO pets (name, owner_id, type_id) VALUES ('Basil',    4,  6);
INSERT INTO pets (name, owner_id, type_id) VALUES ('Rosy',     5,  2);
INSERT INTO pets (name, owner_id, type_id) VALUES ('Jewel',    5,  2);
INSERT INTO pets (name, owner_id, type_id) VALUES ('Iggy',     6,  3);
INSERT INTO pets (name, owner_id, type_id) VALUES ('George',   7,  4);
INSERT INTO pets (name, owner_id, type_id) VALUES ('Samantha', 8,  1);
INSERT INTO pets (name, owner_id, type_id) VALUES ('Max',      8,  1);
INSERT INTO pets (name, owner_id, type_id) VALUES ('Lucky',    9,  5);
INSERT INTO pets (name, owner_id, type_id) VALUES ('Mulligan', 10, 5);
INSERT INTO pets (name, owner_id, type_id) VALUES ('Freddy',   10, 4);
INSERT INTO pets (name, owner_id, type_id) VALUES ('Lucky',    11, 2);
INSERT INTO pets (name, owner_id, type_id) VALUES ('Sly',      12, 1);