package de.hnu.studybuddy.repository;

import de.hnu.studybuddy.domain.Profil;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/** Hält Profile nur im Arbeitsspeicher. Nach einem Neustart sind wieder die Demo-Daten da. */
@Repository
public class ProfilRepository {
    private final Map<Long, Profil> profile = new ConcurrentHashMap<>();
    private final AtomicLong letzteId = new AtomicLong();

    public Optional<Profil> finde(Long id) {
        return Optional.ofNullable(profile.get(id));
    }

    /** Legt das Profil an, wenn es noch keine id hat, sonst wird es ersetzt. */
    public Profil speichere(Profil profil) {
        Profil p = profil.id() == null ? profil.mitId(letzteId.incrementAndGet()) : profil;
        profile.put(p.id(), p);
        return p;
    }
}
