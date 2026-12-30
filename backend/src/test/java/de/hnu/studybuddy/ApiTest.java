package de.hnu.studybuddy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApiTest {
    @Autowired
    MockMvc mvc;

    @Test
    void ohneFilterKommenAlleAnzeigenMitProfil() throws Exception {
        mvc.perform(get("/api/suche")).andExpect(status().isOk())
                .andExpect(jsonPath("$[*].anzeige.id", contains(1, 2, 3, 4, 5)))
                .andExpect(jsonPath("$[0].profil.name").value("Lena"))
                .andExpect(jsonPath("$[0].anzeige.datum").value("2027-01-11"));
    }

    @Test
    void sucheUndFilterLassenSichKombinieren() throws Exception {
        mvc.perform(get("/api/suche").param("q", " regression  STATISTIK "))
                .andExpect(jsonPath("$[*].anzeige.id", contains(2, 5)));
        // "Online oder vor Ort" passt auch zum Filter "Vor Ort"
        mvc.perform(get("/api/suche").param("format", "VOR_ORT"))
                .andExpect(jsonPath("$[*].anzeige.id", contains(1, 2)));
        mvc.perform(get("/api/suche").param("fach", "Statistik").param("format", "ONLINE")
                        .param("studiengang", "BWL").param("semester", "3"))
                .andExpect(jsonPath("$[*].anzeige.id", contains(5)));
        mvc.perform(get("/api/suche").param("q", "Chemie")).andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void metaLiefertSortierteFilterwerte() throws Exception {
        mvc.perform(get("/api/meta"))
                .andExpect(jsonPath("$.faecher", contains("Programmierung", "Statistik", "Wirtschaftsenglisch")))
                .andExpect(jsonPath("$.semester", contains(2, 3, 5)));
    }

    @Test
    void profilAnlegenUndBearbeiten() throws Exception {
        String profil = """
                {"name":" Alex ","hochschule":"HNU","studiengang":"BWL","semester":%d,
                 "study":true,"teach":false,"lernfaecher":["Statistik"]}""";
        String ort = "/api/profile/5"; // 1 bis 4 sind Demo-Profile
        mvc.perform(post("/api/profile").contentType(MediaType.APPLICATION_JSON).content(profil.formatted(1)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(5)).andExpect(jsonPath("$.name").value("Alex"));
        mvc.perform(put(ort).contentType(MediaType.APPLICATION_JSON).content(profil.formatted(2)))
                .andExpect(status().isOk());
        mvc.perform(get(ort)).andExpect(jsonPath("$.semester").value(2));
    }

    @Test
    void unvollstaendigesProfilWirdAbgelehnt() throws Exception {
        mvc.perform(post("/api/profile").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"semester\":\"\",\"study\":true,\"teach\":true}"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.fehler", hasSize(6)));
    }

    @Test
    void unbekanntesProfilGibt404() throws Exception {
        mvc.perform(get("/api/profile/999")).andExpect(status().isNotFound());
    }
}
