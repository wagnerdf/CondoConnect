package br.com.condoconnect.test;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import br.com.condoconnect.config.JpaConfig;
import br.com.condoconnect.model.Condominium;
import br.com.condoconnect.service.CondominiumService;

public class CondominiumTest {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(JpaConfig.class)) {

            CondominiumService service =
                    context.getBean(CondominiumService.class);

            // CREATE - Cadastro
            System.out.println("\n=== CREATE ===");

            Condominium condominium = new Condominium();
            condominium.setName("Residencial Jardim das Flores");

            Condominium saved = service.save(condominium);

            System.out.println("Condominium registered successfully!");
            System.out.println("ID: " + saved.getId());
            System.out.println("Name: " + saved.getName());

            Long condominiumId = saved.getId();

            // READ - Consulta
            System.out.println("\n=== READ ===");

            Condominium found = service.findById(condominiumId)
                    .orElseThrow(() ->
                            new RuntimeException("Condominium not found!"));

            System.out.println("Condominium found successfully!");
            System.out.println("ID: " + found.getId());
            System.out.println("Name: " + found.getName());

            // UPDATE - Atualização
            System.out.println("\n=== UPDATE ===");

            found.setName("Residencial Jardim das Flores - Atualizado");

            Condominium updated = service.save(found);

            System.out.println("Condominium updated successfully!");
            System.out.println("ID: " + updated.getId());
            System.out.println("Name: " + updated.getName());

            // DELETE - Exclusão
            System.out.println("\n=== DELETE ===");

            service.deleteById(condominiumId);

            boolean exists = service.findById(condominiumId).isPresent();

            if (!exists) {
                System.out.println("Condominium deleted successfully!");
            } else {
                throw new RuntimeException("Condominium deletion failed!");
            }

            System.out.println("\n=== CRUD TEST COMPLETED SUCCESSFULLY ===");
        }
    }
}