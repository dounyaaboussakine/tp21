package com.example.SERVICE_VOITURE.services;

import com.example.SERVICE_VOITURE.entities.Voiture;
import com.example.SERVICE_VOITURE.feign.ClientService;
import com.example.SERVICE_VOITURE.model.Client;
import com.example.SERVICE_VOITURE.repositories.VoitureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VoitureService {

    @Autowired
    private VoitureRepository voitureRepository;

    @Autowired
    private ClientService clientService;

    // Récupérer toutes les voitures avec leurs clients
    public List<Voiture> findAll() {
        List<Voiture> voitures = voitureRepository.findAll();
        voitures.forEach(v -> {
            if (v.getId_client() != null) {
                try {
                    Client client = clientService.clientById(v.getId_client());
                    v.setClient(client);
                } catch (Exception e) {
                    System.err.println("Erreur lors de la récupération du client " + v.getId_client() + ": " + e.getMessage());
                }
            }
        });
        return voitures;
    }

    // Récupérer une voiture par ID avec son client
    public Optional<Voiture> findById(Long id) {
        Optional<Voiture> voiture = voitureRepository.findById(id);
        voiture.ifPresent(v -> {
            if (v.getId_client() != null) {
                try {
                    Client client = clientService.clientById(v.getId_client()); // CORRECTION : clientById() pas getClientById()
                    v.setClient(client);
                } catch (Exception e) {
                    System.err.println("Erreur lors de la récupération du client: " + e.getMessage());
                }
            }
        });
        return voiture;
    }

    // Récupérer les voitures d'un client
    public List<Voiture> findByClientId(Long clientId) {
        List<Voiture> voitures = voitureRepository.findByIdClient(clientId);
        voitures.forEach(v -> {
            try {
                Client client = clientService.clientById(clientId); // CORRECTION : clientById() pas ClientById()
                v.setClient(client);
            } catch (Exception e) {
                System.err.println("Erreur lors de la récupération du client: " + e.getMessage());
            }
        });
        return voitures;
    }

    // Sauvegarder une voiture
    public Voiture save(Voiture voiture) {
        return voitureRepository.save(voiture);
    }

    // Méthode enregistrerVoiture (alias de save)
    public Voiture enregistrerVoiture(Voiture voiture) {
        return save(voiture);
    }

    // Mettre à jour une voiture
    public Voiture update(Long id, Voiture voitureDetails) {
        Voiture voiture = voitureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Voiture non trouvée"));

        if (voitureDetails.getMarque() != null) {
            voiture.setMarque(voitureDetails.getMarque());
        }
        if (voitureDetails.getMatricule() != null) {
            voiture.setMatricule(voitureDetails.getMatricule());
        }
        if (voitureDetails.getModel() != null) {
            voiture.setModel(voitureDetails.getModel());
        }
        if (voitureDetails.getId_client() != null) {
            voiture.setId_client(voitureDetails.getId_client());
        }

        return voitureRepository.save(voiture);
    }

    // Supprimer une voiture
    public void delete(Long id) {
        voitureRepository.deleteById(id);
    }

    // Vérifier si une voiture existe
    public boolean existsById(Long id) {
        return voitureRepository.existsById(id);
    }

    // Compter le nombre total de voitures
    public long count() {
        return voitureRepository.count();
    }
}