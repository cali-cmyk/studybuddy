package de.hnu.studybuddy.api;

import de.hnu.studybuddy.domain.Profil;
import de.hnu.studybuddy.service.ProfilService;
import de.hnu.studybuddy.service.UngueltigesProfilException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/profile")
public class ProfilController {
    private final ProfilService profile;

    public ProfilController(ProfilService profile) {
        this.profile = profile;
    }

    @GetMapping("/{id}")
    public Profil hole(@PathVariable Long id) {
        return profile.hole(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Profil legeAn(@RequestBody Profil profil) {
        return profile.legeAn(profil);
    }

    @PutMapping("/{id}")
    public Profil aendere(@PathVariable Long id, @RequestBody Profil profil) {
        return profile.aendere(id, profil);
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, List<String>> ungueltig(UngueltigesProfilException e) {
        return Map.of("fehler", e.fehler());
    }
}
