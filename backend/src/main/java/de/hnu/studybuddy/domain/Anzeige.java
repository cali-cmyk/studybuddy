package de.hnu.studybuddy.domain;

import java.time.LocalDate;

/** preis: Euro pro Stunde, null = kostenloses gegenseitiges Lernen (dann ohne Titel). */
public record Anzeige(Long id, Long profilId, String titel, String fach, Lernformat format,
                      LocalDate datum, String uhrzeit, String text, Integer preis) {
}
