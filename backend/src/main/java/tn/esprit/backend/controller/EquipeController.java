package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ApiResponses;
import tn.esprit.backend.dto.ApiRequests;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://127.0.0.1:4200"})
public class EquipeController {

    IEquipeService equipeService;

    @PostMapping("/add")
    public ApiResponses.EquipeResponse addEquipe(@RequestBody ApiRequests.EquipeRequest request) {
        return ApiResponses.EquipeResponse.from(equipeService.addEquipe(request.toEntity()));
    }

    @PutMapping("/update")
    public ApiResponses.EquipeResponse updateEquipe(@RequestBody ApiRequests.EquipeRequest request) {
        return ApiResponses.EquipeResponse.from(equipeService.updateEquipe(request.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public ApiResponses.EquipeResponse getEquipeById(@PathVariable Long id) {
        return ApiResponses.EquipeResponse.from(equipeService.getEquipeById(id));
    }

    @GetMapping("/all")
    public List<ApiResponses.EquipeResponse> getAllEquipes() {
        return equipeService.getAllEquipes().stream().map(ApiResponses.EquipeResponse::from).toList();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<ApiResponses.EquipeResponse> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId).stream().map(ApiResponses.EquipeResponse::from).toList();
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public ApiResponses.EquipeResponse assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return ApiResponses.EquipeResponse.from(equipeService.assignEquipeToEntreprise(equipeId, entrepriseId));
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public ApiResponses.EquipeResponse assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return ApiResponses.EquipeResponse.from(equipeService.assignEquipeToProjet(equipeId, projetId));
    }
}
