package de.hnu.studybuddy.api;

import de.hnu.studybuddy.service.MatchingService;
import de.hnu.studybuddy.service.MatchingService.Suchfilter;
import de.hnu.studybuddy.service.MatchingService.Treffer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SucheController {
    private final MatchingService matching;

    public SucheController(MatchingService matching) {
        this.matching = matching;
    }

    @GetMapping("/api/suche")
    public List<Treffer> suche(Suchfilter filter) {
        return matching.suche(filter);
    }
}
