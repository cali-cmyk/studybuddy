package de.hnu.studybuddy.domain;

import java.util.List;

/** foto: Bild als Data-URL oder leer. */
public record Profil(Long id, String foto, String name, String hochschule, String studiengang, Integer semester,
                     boolean study, boolean teach, List<String> lernfaecher, List<String> nachhilfe,
                     List<String> interessen, String ziele) {

    public Profil {
        foto = text(foto);
        name = text(name);
        hochschule = text(hochschule);
        studiengang = text(studiengang);
        ziele = text(ziele);
        lernfaecher = liste(lernfaecher);
        nachhilfe = liste(nachhilfe);
        interessen = liste(interessen);
    }

    public Profil mitId(Long neueId) {
        return new Profil(neueId, foto, name, hochschule, studiengang, semester, study, teach,
                lernfaecher, nachhilfe, interessen, ziele);
    }

    private static String text(String wert) {
        return wert == null ? "" : wert.trim();
    }

    private static List<String> liste(List<String> werte) {
        return werte == null ? List.of() : List.copyOf(werte);
    }
}
