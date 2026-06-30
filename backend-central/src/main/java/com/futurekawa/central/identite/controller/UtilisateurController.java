package com.futurekawa.central.identite.controller;

import com.futurekawa.central.identite.dto.UtilisateurDto;
import com.futurekawa.central.identite.service.UtilisateurService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN_PAYS')")
public class UtilisateurController {

    private final UtilisateurService service;

    public UtilisateurController(UtilisateurService service) {
        this.service = service;
    }

    @GetMapping
    public List<UtilisateurDto> lister() {
        return service.lister();
    }

    @GetMapping("/{id}")
    public UtilisateurDto parId(@PathVariable Long id) {
        return service.parId(id);
    }

    @PostMapping
    public UtilisateurDto creer(@RequestBody com.futurekawa.central.identite.dto.CreerUtilisateurRequest req) {
        return service.creer(req);
    }

    @PatchMapping("/{id}/desactiver")
    public UtilisateurDto desactiver(@PathVariable Long id) {
        return service.changerActivation(id, false);
    }

    @PatchMapping("/{id}/activer")
    public UtilisateurDto activer(@PathVariable Long id) {
        return service.changerActivation(id, true);
    }

    @PatchMapping("/{id}/role")
    public UtilisateurDto changerRole(
            @PathVariable Long id,
            @RequestBody com.futurekawa.central.identite.dto.ChangerRoleRequest req) {
        return service.changerRole(id, req.role());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public java.util.Map<String, String> supprimer(@PathVariable Long id) {
        service.supprimer(id);
        return java.util.Map.of("message", "Utilisateur supprimé");
    }

    // ✅ TA FEATURE (PARFAIT)
    @GetMapping("/search")
    public List<UtilisateurDto> rechercher(@RequestParam String email) {
        return service.rechercherParEmail(email);
    }
}
