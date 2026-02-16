package fr.techline.interact.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "interventions")
public class Intervention {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime dateHeure;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutIntervention statut;

    // Une intervention concerne un seul client (obligatoire)
    @ManyToOne(optional = false)
    @JoinColumn(name = "client_id")
    private Client client;

    // Une intervention peut être affectée à 0 ou 1 technicien (nullable par défaut)
    @ManyToOne
    @JoinColumn(name = "technicien_id")
    private Technicien technicien;

    /**
     * CONSTRUCTEUR VIDE OBLIGATOIRE pour JPA
     */
    public Intervention() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getDateHeure() { return dateHeure; }
    public void setDateHeure(LocalDateTime dateHeure) { this.dateHeure = dateHeure; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public StatutIntervention getStatut() { return statut; }
    public void setStatut(StatutIntervention statut) { this.statut = statut; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public Technicien getTechnicien() { return technicien; }
    public void setTechnicien(Technicien technicien) { this.technicien = technicien; }
}