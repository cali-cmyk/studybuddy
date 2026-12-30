package de.hnu.studybuddy.repository;

import de.hnu.studybuddy.domain.Anzeige;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class AnzeigeRepository {
    private final List<Anzeige> anzeigen = new CopyOnWriteArrayList<>();

    public List<Anzeige> alle() {
        return List.copyOf(anzeigen);
    }

    public void speichere(Anzeige anzeige) {
        anzeigen.add(anzeige);
    }
}
