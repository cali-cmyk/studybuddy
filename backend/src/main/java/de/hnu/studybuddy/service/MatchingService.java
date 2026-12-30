package de.hnu.studybuddy.service;

import de.hnu.studybuddy.domain.Anzeige;
import de.hnu.studybuddy.domain.Lernformat;
import de.hnu.studybuddy.domain.Profil;
import de.hnu.studybuddy.repository.AnzeigeRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import static java.util.stream.Collectors.joining;

/** Suche nach Fach und Thema (Story #8) mit kombinierbaren Filtern (Story #3). */
@Service
public class MatchingService {
    private final AnzeigeRepository anzeigen;
    private final ProfilService profile;

    public MatchingService(AnzeigeRepository anzeigen, ProfilService profile) {
        this.anzeigen = anzeigen;
        this.profile = profile;
    }

    /** Eine Anzeige zusammen mit dem Profil, das sie veröffentlicht hat. */
    public record Treffer(Anzeige anzeige, Profil profil) {
    }

    /** Leere Felder (null) schränken die Suche nicht ein. */
    public record Suchfilter(String q, String fach, Lernformat format, String studiengang, Integer semester) {
    }

    public List<Treffer> alle() {
        return anzeigen.alle().stream().map(a -> new Treffer(a, profile.hole(a.profilId()))).toList();
    }

    public List<Treffer> suche(Suchfilter f) {
        return alle().stream()
                .filter(t -> enthaeltAlleWorte(t.anzeige(), f.q()))
                .filter(t -> f.fach() == null || f.fach().equals(t.anzeige().fach()))
                .filter(t -> f.format() == null || t.anzeige().format() == f.format()
                        || t.anzeige().format() == Lernformat.BEIDES)
                .filter(t -> f.studiengang() == null || f.studiengang().equals(t.profil().studiengang()))
                .filter(t -> f.semester() == null || f.semester().equals(t.profil().semester()))
                .toList();
    }

    /** Jedes Wort der Suche muss in Fach, Titel oder Beschreibung vorkommen. */
    private static boolean enthaeltAlleWorte(Anzeige a, String suchbegriff) {
        if (suchbegriff == null || suchbegriff.isBlank()) return true;
        String inhalt = Stream.of(a.fach(), a.titel(), a.text())
                .filter(Objects::nonNull).collect(joining(" ")).toLowerCase();
        return Arrays.stream(suchbegriff.toLowerCase().trim().split("\\s+")).allMatch(inhalt::contains);
    }
}
