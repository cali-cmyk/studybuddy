package de.hnu.studybuddy.config;

import de.hnu.studybuddy.domain.Anzeige;
import de.hnu.studybuddy.domain.Lernformat;
import de.hnu.studybuddy.domain.Profil;
import de.hnu.studybuddy.repository.AnzeigeRepository;
import de.hnu.studybuddy.repository.ProfilRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/** Legt beim Start die Beispieldaten aus dem Clickdummy an. */
@Component
public class DemoDataLoader implements CommandLineRunner {
    private final ProfilRepository profile;
    private final AnzeigeRepository anzeigen;

    public DemoDataLoader(ProfilRepository profile, AnzeigeRepository anzeigen) {
        this.profile = profile;
        this.anzeigen = anzeigen;
    }

    @Override
    public void run(String... args) {
        Long lena = profil("Lena", "Wirtschaftsinformatik", 3, List.of("Statistik"), List.of());
        Long jonas = profil("Jonas", "Informatik (M.Sc.)", 2, List.of(), List.of("Statistik", "Programmierung"));
        Long mira = profil("Mira", "BWL", 5, List.of("Wirtschaftsenglisch"), List.of());
        Long sara = profil("Sara", "BWL", 3, List.of("Statistik"), List.of());

        anzeigen.speichere(new Anzeige(1L, lena, null, "Statistik", Lernformat.VOR_ORT,
                LocalDate.of(2027, 1, 11), "verhandelbar", "Jemanden, der mit mir die Übungsblätter durchgeht.", null));
        anzeigen.speichere(new Anzeige(2L, jonas, "Statistik verständlich erklärt", "Statistik", Lernformat.BEIDES,
                LocalDate.of(2027, 1, 12), "16:00 – 18:00 Uhr", "Nachhilfe zu Hypothesentests und Regression.", 20));
        anzeigen.speichere(new Anzeige(3L, mira, null, "Wirtschaftsenglisch", Lernformat.ONLINE,
                LocalDate.of(2027, 1, 13), "15:00 Uhr", "Jemanden, um Präsentationen zu üben.", null));
        anzeigen.speichere(new Anzeige(4L, jonas, "Java von Grund auf", "Programmierung", Lernformat.ONLINE,
                LocalDate.of(2027, 1, 15), "12:00 – 14:00 Uhr", "Nachhilfe für den Einstieg in Java.", 25));
        anzeigen.speichere(new Anzeige(5L, sara, null, "Statistik", Lernformat.ONLINE,
                LocalDate.of(2027, 1, 14), "17:00 Uhr", "Jemanden, um Regression und alte Klausuren zu üben.", null));
    }

    private Long profil(String name, String studiengang, int semester, List<String> lernfaecher, List<String> nachhilfe) {
        return profile.speichere(new Profil(null, "", name, "Hochschule Neu-Ulm", studiengang, semester,
                !lernfaecher.isEmpty(), !nachhilfe.isEmpty(), lernfaecher, nachhilfe, List.of(), "")).id();
    }
}
