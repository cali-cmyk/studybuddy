package de.hnu.studybuddy.service;

import java.util.List;

public class UngueltigesProfilException extends RuntimeException {
    private final List<String> fehler;

    public UngueltigesProfilException(List<String> fehler) {
        super(String.join(" ", fehler));
        this.fehler = fehler;
    }

    public List<String> fehler() {
        return fehler;
    }
}
