package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ApiResponses;
import tn.esprit.backend.dto.ApiRequests;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://127.0.0.1:4200"})
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ApiResponses.ProjetDetailleResponse addProjetDetaille(@RequestBody ApiRequests.ProjetDetailleRequest request) {
        return ApiResponses.ProjetDetailleResponse.from(projetDetailleService.addProjetDetaille(request.toEntity()));
    }

    @PutMapping("/update")
    public ApiResponses.ProjetDetailleResponse updateProjetDetaille(@RequestBody ApiRequests.ProjetDetailleRequest request) {
        return ApiResponses.ProjetDetailleResponse.from(projetDetailleService.updateProjetDetaille(request.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ApiResponses.ProjetDetailleResponse getProjetDetailleById(@PathVariable Long id) {
        return ApiResponses.ProjetDetailleResponse.from(projetDetailleService.getProjetDetailleById(id));
    }

    @GetMapping("/all")
    public List<ApiResponses.ProjetDetailleResponse> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles().stream().map(ApiResponses.ProjetDetailleResponse::from).toList();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ApiResponses.ProjetDetailleResponse> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId).stream().map(ApiResponses.ProjetDetailleResponse::from).toList();
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ApiResponses.ProjetDetailleResponse assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return ApiResponses.ProjetDetailleResponse.from(projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId));
    }
}
