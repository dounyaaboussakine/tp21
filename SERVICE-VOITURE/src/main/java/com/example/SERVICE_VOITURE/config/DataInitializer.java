package com.example.SERVICE_VOITURE.config;

import com.example.SERVICE_VOITURE.entities.Voiture;
import com.example.SERVICE_VOITURE.feign.ClientService;
import com.example.SERVICE_VOITURE.model.Client;
import com.example.SERVICE_VOITURE.repositories.VoitureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Autowired(required = false)
    private ClientService clientService;

    @Bean
    CommandLineRunner initialiserBaseH2(VoitureRepository voitureRepository) {
        return args -> {
            System.out.println("=== Initialisation de la base de données SERVICE-VOITURE ===");

            try {
                System.out.println("Insertion des données de test...");

                // Vérifier si les voitures existent déjà par matricule
                if (!voitureRepository.existsByMatricule("A 25 333")) {
                    System.out.println("Insertion de la Toyota...");
                    // CORRECTION : Utilisez le bon constructeur avec idClient
                    voitureRepository.save(new Voiture(null, "Toyota", "A 25 333", "Corolla", 1L));
                }

                if (!voitureRepository.existsByMatricule("B 6 3456")) {
                    System.out.println("Insertion de la Renault...");
                    voitureRepository.save(new Voiture(null, "Renault", "B 6 3456", "Megane", 1L));
                }

                if (!voitureRepository.existsByMatricule("A 55 4444")) {
                    System.out.println("Insertion de la Peugeot...");
                    voitureRepository.save(new Voiture(null, "Peugeot", "A 55 4444", "301", 2L));
                }

                System.out.println("✅ Données de test vérifiées/insérées");

            } catch (Exception e) {
                System.err.println("⚠️ Erreur lors de l'initialisation: " + e.getMessage());
                // NE PAS planter l'application
            }

            System.out.println("=== Initialisation terminée ===");
            System.out.println("Nombre total de voitures: " + voitureRepository.count());
        };
    }
}