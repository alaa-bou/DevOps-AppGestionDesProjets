package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

/** Request DTOs used to keep persistent entities out of the web layer. */
public final class ApiRequests {

    private ApiRequests() { }

    public record EntrepriseRequest(Long id, String nom, String adresse) {
        public Entreprise toEntity() {
            return Entreprise.builder().id(id).nom(nom).adresse(adresse).build();
        }
    }

    public record EquipeRequest(Long id, String nom, String specialite, EntityReference entreprise) {
        public Equipe toEntity() {
            Entreprise company = entreprise == null ? null : Entreprise.builder().id(entreprise.id()).build();
            return Equipe.builder().id(id).nom(nom).specialite(specialite).entreprise(company).build();
        }
    }

    public record ProjetRequest(Long id, String sujet) {
        public Projet toEntity() {
            return Projet.builder().id(id).sujet(sujet).build();
        }
    }

    public record ProjetDetailleRequest(Long id, String description, String technologie,
                                        Double coutProvisoire, LocalDate dateDebut, EntityReference projet) {
        public ProjetDetaille toEntity() {
            Projet project = projet == null ? null : Projet.builder().id(projet.id()).build();
            return ProjetDetaille.builder().id(id).description(description).technologie(technologie)
                    .coutProvisoire(coutProvisoire).dateDebut(dateDebut).projet(project).build();
        }
    }

    public record EntityReference(Long id) { }
}
