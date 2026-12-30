package de.hnu.studybuddy.api;

import de.hnu.studybuddy.service.MatchingService;
import de.hnu.studybuddy.service.MatchingService.Treffer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.function.Function;

/** Auswahlwerte für die Filter. Angeboten wird nur, wozu es auch Anzeigen gibt. */
@RestController
public class MetaController {
    private final MatchingService matching;

    public MetaController(MatchingService matching) {
        this.matching = matching;
    }

    public record Meta(List<String> faecher, List<String> studiengaenge, List<Integer> semester) {
    }

    @GetMapping("/api/meta")
    public Meta meta() {
        return new Meta(werte(t -> t.anzeige().fach()), werte(t -> t.profil().studiengang()),
                werte(t -> t.profil().semester()));
    }

    private <T> List<T> werte(Function<Treffer, T> feld) {
        return matching.alle().stream().map(feld).distinct().sorted().toList();
    }
}
