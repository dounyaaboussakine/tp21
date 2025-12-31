package com.example.SERVICE_VOITURE.repositories;

import com.example.SERVICE_VOITURE.entities.Voiture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface VoitureRepository extends JpaRepository<Voiture, Long> {

    // CORRECTION : Utilisez le nom exact de la propriété Java 'id_client'
    @Query("SELECT v FROM Voiture v WHERE v.id_client = :clientId")
    List<Voiture> findByIdClient(@Param("clientId") Long clientId);

    // Autres méthodes utiles
    List<Voiture> findByMarque(String marque);
    List<Voiture> findByModel(String model);
    Voiture findByMatricule(String matricule);
    boolean existsByMatricule(String matricule);
}