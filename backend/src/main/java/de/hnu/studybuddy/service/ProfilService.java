package de.hnu.studybuddy.service;

import de.hnu.studybuddy.domain.Profil;
import de.hnu.studybuddy.repository.ProfilRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

/** Profil anlegen, ansehen und bearbeiten (Stories #1, #2). */
@Service
public class ProfilService {
    private final ProfilRepository profile;

    public ProfilService(ProfilRepository profile) {
        this.profile = profile;
    }

    public Profil hole(Long id) {
        return profile.finde(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profil nicht gefunden"));
    }

    public Profil legeAn(Profil profil) {
        pruefe(profil);
        return profile.speichere(profil.mitId(null));
    }

    public Profil aendere(Long id, Profil profil) {
        hole(id);
        pruefe(profil);
        return profile.speichere(profil.mitId(id));
    }

    private void pruefe(Profil p) {
        List<String> fehler = new ArrayList<>();
        if (p.name().isEmpty()) fehler.add("Bitte Vornamen angeben.");
        if (p.hochschule().isEmpty()) fehler.add("Bitte Hochschule angeben.");
        if (p.studiengang().isEmpty()) fehler.add("Bitte Studiengang angeben.");
        if (p.semester() == null || p.semester() < 1 || p.semester() > 12) fehler.add("Bitte Semester wählen.");
        if (!p.study() && !p.teach()) fehler.add("Bitte Study oder Teach wählen.");
        if (p.study() && p.lernfaecher().isEmpty()) fehler.add("Bitte mindestens ein Lernfach angeben.");
        if (p.teach() && p.nachhilfe().isEmpty()) fehler.add("Bitte mindestens ein Nachhilfefach angeben.");
        if (!fehler.isEmpty()) throw new UngueltigesProfilException(fehler);
    }
}
