package com.fst.gestioncours;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Classe principale de l'application Spring Boot.
 *
 * @SpringBootApplication : Combine @Configuration + @EnableAutoConfiguration + @ComponentScan.
 * @EnableScheduling : Active le support des tâches planifiées (@Scheduled).
 *                     Nécessaire pour que la méthode archiverCoursClassrooms() soit déclenchée
 *                     automatiquement toutes les 60 secondes.
 */
@SpringBootApplication
@EnableScheduling
public class GestionCoursApplication {

    public static void main(String[] args) {
        org.springframework.context.ApplicationContext context = SpringApplication.run(GestionCoursApplication.class, args);
        String port = context.getEnvironment().getProperty("server.port", "8080");
        System.out.println("==============================================");
        System.out.println("  Application Gestion Cours - FST démarrée");
        System.out.println("  Swagger UI : http://localhost:" + port + "/swagger-ui.html");
        System.out.println("  API Docs   : http://localhost:" + port + "/api-docs");
        System.out.println("==============================================");
    }
}
