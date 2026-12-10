package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ApiResponses;
import tn.esprit.backend.dto.ApiRequests;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://127.0.0.1:4200"})
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public ApiResponses.EntrepriseResponse addEntreprise(@RequestBody ApiRequests.EntrepriseRequest request) {
        return ApiResponses.EntrepriseResponse.from(entrepriseService.addEntreprise(request.toEntity()));
    }

    @PutMapping("/update")
    public ApiResponses.EntrepriseResponse updateEntreprise(@RequestBody ApiRequests.EntrepriseRequest request) {
        return ApiResponses.EntrepriseResponse.from(entrepriseService.updateEntreprise(request.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public ApiResponses.EntrepriseResponse getEntrepriseById(@PathVariable Long id) {
        return ApiResponses.EntrepriseResponse.from(entrepriseService.getEntrepriseById(id));
    }

    @GetMapping("/all")
    public List<ApiResponses.EntrepriseResponse> getAllEntreprises() {
        return entrepriseService.getAllEntreprises().stream().map(ApiResponses.EntrepriseResponse::from).toList();
    }
}
