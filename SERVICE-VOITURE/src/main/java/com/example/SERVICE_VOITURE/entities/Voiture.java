package com.example.SERVICE_VOITURE.entities;

import com.example.SERVICE_VOITURE.model.Client;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Voiture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marque;
    private String matricule;
    private String model;

    @Column(name = "id_client")
    private Long id_client; // Gardez avec underscore

    @Transient
    private Client client;

    // GETTER et SETTER personnalisés pour Spring Data JPA
    public Long getIdClient() {
        return id_client;
    }

    public void setIdClient(Long clientId) {
        this.id_client = clientId;
    }

    // Constructeur sans Client
    public Voiture(Long id, String marque, String matricule, String model, Long id_client) {
        this.id = id;
        this.marque = marque;
        this.matricule = matricule;
        this.model = model;
        this.id_client = id_client;
    }

}