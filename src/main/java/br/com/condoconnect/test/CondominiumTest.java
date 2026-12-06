package br.com.condoconnect.test;

import java.util.Optional;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import br.com.condoconnect.config.JpaConfig;
import br.com.condoconnect.model.Condominium;
import br.com.condoconnect.service.CondominiumService;

public class CondominiumTest {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(JpaConfig.class)) {

            CondominiumService service = context.getBean(CondominiumService.class);

            // 1. CREATE - Register a condominium
            Condominium condominium = new Condominium();

            condominium.setName("Residencial Jardim das Flores");
            condominium.setCnpj("12.345.678/0001-90");
            condominium.setPhone("(61) 3333-4444");
            condominium.setEmail("contato@jardimdasflores.com.br");
            condominium.setZipCode("70000-000");
            condominium.setStreet("Rua das Flores");
            condominium.setNumber("150");
            condominium.setComplement("Bloco A");
            condominium.setNeighborhood("Centro");
            condominium.setCity("Brasília");
            condominium.setState("DF");

            Condominium saved = service.save(condominium);

            System.out.println("CREATE SUCCESSFUL");
            System.out.println("ID: " + saved.getId());
            System.out.println("Name: " + saved.getName());
            System.out.println("CNPJ: " + saved.getCnpj());

            // 2. READ - Search condominium by ID
            Optional<Condominium> result = service.findById(saved.getId());

            if (result.isEmpty()) {
                throw new IllegalStateException("Condominium was not found.");
            }

            Condominium found = result.get();

            if (!"12.345.678/0001-90".equals(found.getCnpj())
                    || !"Brasília".equals(found.getCity())
                    || !"DF".equals(found.getState())) {
                throw new IllegalStateException("Condominium data was not persisted correctly.");
            }

            System.out.println("READ SUCCESSFUL");
            System.out.println("Address: " + found.getStreet() + ", " + found.getNumber());
            System.out.println("City: " + found.getCity() + "/" + found.getState());

            // 3. UPDATE - Update condominium information
            found.setPhone("(61) 99999-8888");
            found.setEmail("administracao@jardimdasflores.com.br");

            Condominium updated = service.save(found);

            System.out.println("UPDATE SUCCESSFUL");
            System.out.println("New phone: " + updated.getPhone());
            System.out.println("New email: " + updated.getEmail());

            // 4. DELETE - Remove condominium
            service.deleteById(saved.getId());

            Optional<Condominium> deleted = service.findById(saved.getId());

            if (deleted.isPresent()) {
                throw new IllegalStateException("Condominium was not deleted.");
            }

            System.out.println("DELETE SUCCESSFUL");
            System.out.println("CRUD TEST COMPLETED SUCCESSFULLY");
        }
    }
}