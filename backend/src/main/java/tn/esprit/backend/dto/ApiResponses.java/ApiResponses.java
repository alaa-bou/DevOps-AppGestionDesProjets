package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

/** Read-only API shapes that keep JPA entities out of controller responses. */
public final class ApiResponses {

    private ApiResponses() { }

    public record EntrepriseResponse(Long id, String nom, String adresse) {
        public static EntrepriseResponse from(Entreprise value) {
            return new EntrepriseResponse(value.getId(), value.getNom(), value.getAdresse());
        }
    }

    public record EquipeResponse(Long id, String nom, String specialite, EntrepriseSummary entreprise) {
        public static EquipeResponse from(Equipe value) {
            Entreprise company = value.getEntreprise();
            EntrepriseSummary summary = company == null ? null
                    : new EntrepriseSummary(company.getId(), company.getNom());
            return new EquipeResponse(value.getId(), value.getNom(), value.getSpecialite(), summary);
        }
    }

    public record EntrepriseSummary(Long id, String nom) { }

    public record ProjetResponse(Long id, String sujet) {
        public static ProjetResponse from(Projet value) {
            return new ProjetResponse(value.getId(), value.getSujet());
        }
    }

    public record ProjetDetailleResponse(Long id, String description, String technologie,
                                         Double coutProvisoire, LocalDate dateDebut, ProjetSummary projet) {
        public static ProjetDetailleResponse from(ProjetDetaille value) {
            Projet project = value.getProjet();
            ProjetSummary summary = project == null ? null : new ProjetSummary(project.getId(), project.getSujet());
            return new ProjetDetailleResponse(value.getId(), value.getDescription(), value.getTechnologie(),
                    value.getCoutProvisoire(), value.getDateDebut(), summary);
        }
    }

    public record ProjetSummary(Long id, String sujet) { }
}
