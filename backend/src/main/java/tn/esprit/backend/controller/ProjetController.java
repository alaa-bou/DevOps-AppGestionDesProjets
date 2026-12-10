package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ApiResponses;
import tn.esprit.backend.dto.ApiRequests;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://127.0.0.1:4200"})
public class ProjetController {

    IProjetService projetService;

    @PostMapping("/add")
    public ApiResponses.ProjetResponse addProjet(@RequestBody ApiRequests.ProjetRequest request) {
        return ApiResponses.ProjetResponse.from(projetService.addProjet(request.toEntity()));
    }

    @PutMapping("/update")
    public ApiResponses.ProjetResponse updateProjet(@RequestBody ApiRequests.ProjetRequest request) {
        return ApiResponses.ProjetResponse.from(projetService.updateProjet(request.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public ApiResponses.ProjetResponse getProjetById(@PathVariable Long id) {
        return ApiResponses.ProjetResponse.from(projetService.getProjetById(id));
    }

    @GetMapping("/all")
    public List<ApiResponses.ProjetResponse> getAllProjets() {
        return projetService.getAllProjets().stream().map(ApiResponses.ProjetResponse::from).toList();
    }
}
