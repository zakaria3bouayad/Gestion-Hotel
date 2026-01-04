package com.hotel.api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "chambres")
public class Chambre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String type; // "simple", "double", "suite", "familiale"

    @Column(nullable = false)
    private Double prixParNuit;

    @Column(nullable = false)
    private Boolean disponible = true;

    @Column
    private Integer capacite; // nombre de personnes

    @Column
    private String description;

    @Column
    private String equipements; // "TV, WiFi, Mini-bar, Climatisation"

    // Constructeurs
    public Chambre() {}

    public Chambre(String type, Double prixParNuit, Integer capacite, String description) {
        this.type = type;
        this.prixParNuit = prixParNuit;
        this.capacite = capacite;
        this.description = description;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getPrixParNuit() {
        return prixParNuit;
    }

    public void setPrixParNuit(Double prixParNuit) {
        this.prixParNuit = prixParNuit;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public Integer getCapacite() {
        return capacite;
    }

    public void setCapacite(Integer capacite) {
        this.capacite = capacite;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEquipements() {
        return equipements;
    }

    public void setEquipements(String equipements) {
        this.equipements = equipements;
    }

    // Méthode utilitaire
    public String getDisponibilite() {
        return disponible ? "Disponible" : "Occupée";
    }

    @Override
    public String toString() {
        return "Chambre{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", prixParNuit=" + prixParNuit +
                ", disponible=" + disponible +
                ", capacite=" + capacite +
                '}';
    }
}