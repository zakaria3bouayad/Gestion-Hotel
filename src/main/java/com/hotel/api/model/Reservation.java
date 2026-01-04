package com.hotel.api.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chambre_id", nullable = false)
    private Chambre chambre;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin", nullable = false)
    private LocalDate dateFin;

    @Column
    private String preferences; // "Lit bébé, Vue mer, Étage haut, Non-fumeur"

    @Column(name = "statut", nullable = false)
    private String statut = "CONFIRMEE"; // CONFIRMEE, ANNULEE, TERMINEE, EN_ATTENTE

    @Column(name = "nombre_adultes")
    private Integer nombreAdultes = 2;

    @Column(name = "nombre_enfants")
    private Integer nombreEnfants = 0;

    @Column(name = "total_prix")
    private Double totalPrix;

    @Column(name = "date_creation")
    private LocalDateTime dateCreation = LocalDateTime.now();

    @Column(name = "date_modification")
    private LocalDateTime dateModification;

    @Column(name = "paiement_effectue")
    private Boolean paiementEffectue = false;

    @Column(name = "reference_paiement")
    private String referencePaiement;

    // Constructeurs
    public Reservation() {}

    public Reservation(Client client, Chambre chambre, LocalDate dateDebut, LocalDate dateFin) {
        this.client = client;
        this.chambre = chambre;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.calculerTotal();
    }

    // Méthode pour calculer le prix total
    public void calculerTotal() {
        if (chambre != null && dateDebut != null && dateFin != null) {
            long nombreNuits = java.time.temporal.ChronoUnit.DAYS.between(dateDebut, dateFin);
            this.totalPrix = chambre.getPrixParNuit() * nombreNuits;
        }
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Chambre getChambre() {
        return chambre;
    }

    public void setChambre(Chambre chambre) {
        this.chambre = chambre;
        this.calculerTotal();
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
        this.calculerTotal();
        this.dateModification = LocalDateTime.now();
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
        this.calculerTotal();
        this.dateModification = LocalDateTime.now();
    }

    public String getPreferences() {
        return preferences;
    }

    public void setPreferences(String preferences) {
        this.preferences = preferences;
        this.dateModification = LocalDateTime.now();
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
        this.dateModification = LocalDateTime.now();
    }

    public Integer getNombreAdultes() {
        return nombreAdultes;
    }

    public void setNombreAdultes(Integer nombreAdultes) {
        this.nombreAdultes = nombreAdultes;
        this.dateModification = LocalDateTime.now();
    }

    public Integer getNombreEnfants() {
        return nombreEnfants;
    }

    public void setNombreEnfants(Integer nombreEnfants) {
        this.nombreEnfants = nombreEnfants;
        this.dateModification = LocalDateTime.now();
    }

    public Double getTotalPrix() {
        return totalPrix;
    }

    public void setTotalPrix(Double totalPrix) {
        this.totalPrix = totalPrix;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDateTime getDateModification() {
        return dateModification;
    }

    public void setDateModification(LocalDateTime dateModification) {
        this.dateModification = dateModification;
    }

    public Boolean getPaiementEffectue() {
        return paiementEffectue;
    }

    public void setPaiementEffectue(Boolean paiementEffectue) {
        this.paiementEffectue = paiementEffectue;
        this.dateModification = LocalDateTime.now();
    }

    public String getReferencePaiement() {
        return referencePaiement;
    }

    public void setReferencePaiement(String referencePaiement) {
        this.referencePaiement = referencePaiement;
    }

    // Méthode utilitaire pour calculer la durée
    public Long getNombreNuits() {
        if (dateDebut != null && dateFin != null) {
            return java.time.temporal.ChronoUnit.DAYS.between(dateDebut, dateFin);
        }
        return 0L;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", clientId=" + (client != null ? client.getId() : "null") +
                ", chambreId=" + (chambre != null ? chambre.getId() : "null") +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                ", statut='" + statut + '\'' +
                ", totalPrix=" + totalPrix +
                '}';
    }
}