# Study Buddy – Grundarchitektur

> Das digitale schwarze Brett zum gemeinsamen Lernen an der Hochschule Neu-Ulm
> Studienprojekt DEM5 · Team „Buddy Guards“ · 10.12.2026 – 14.01.2027
> **Status: Entwurf v2. Abgeleitet aus den User Stories #1–#24 und den Personas P-001 (Lena) / P-002 (Jonas). Abstimmung im Team ausstehend.**

---

## 1. Einordnung

Ziel ist laut Product Goal ein **klickbarer Prototyp**, keine produktive Software. Die Architektur ist deshalb bewusst schlank:

- **Frontend:** Vue.js (Single-Page-App)
- **Backend:** Java mit Spring Boot (REST-API)
- **Daten:** im Arbeitsspeicher mit Demo-Daten, keine echte Datenbank
- **Login nur simuliert:** Man wählt ein Demo-Profil (z. B. Lena oder Jonas). Registrierung und E-Mail-Bestätigung aus `grundseite.mmd` werden nur als Klickstrecke gezeigt.

---

## 2. Rollen

Die User Stories unterscheiden zwei Rollen. Technisch ist das **ein Nutzerkonto**, das zusätzlich Nachhilfe anbieten kann. Wer im 5. Semester Statistik-Nachhilfe gibt, sucht vielleicht selbst einen Lernpartner für BWL.

| Rolle | Persona | Kernbedürfnis | Stories |
|---|---|---|---|
| **Student:in** | Lena (P-001) | passende Lernpartner:innen & bezahlbare Nachhilfe finden | #1, #2, #3, #6, #8, #9, #10, #11 |
| **Nachhilfelehrer:in** | Jonas (P-002) | passende Lernende, klare Konditionen, vollständige Anfragen | #7, #12, #13, #14, #15, #24 |
| **beide** | | Kontakt, Termine, Bewertung | #4, #5, #16, #17 |

---

## 3. Systemüberblick

```mermaid
flowchart LR
    U["👩‍🎓 Studierende:r / Nachhilfelehrer:in<br/>(Browser)"]

    subgraph FE["Frontend · Vue.js"]
        direction TB
        V["Views<br/>Dashboard · Suche · Profil · Anzeigen<br/>Anfragen · Termine"]
        S["State (Pinia)<br/>eingeloggtes Demo-Profil, Filter,<br/>offene Anfragen"]
        A["API-Service<br/>HTTP-Aufrufe"]
        V --> S
        V --> A
    end

    subgraph BE["Backend · Java / Spring Boot"]
        direction TB
        C["REST-Controller<br/>/api/..."]
        SV["Services<br/>Matching · Anzeigen · Anfragen<br/>Termine · Bewertungen · Lernziel"]
        R["Repositories"]
        C --> SV --> R
    end

    D[("In-Memory-Daten<br/>+ Demo-Datensätze<br/>(Lena, Jonas, …)")]

    U --> V
    A -- "REST / JSON" --> C
    R --> D
```

---

## 4. Technologie-Stack

| Bereich | Technologie | Begründung |
|---|---|---|
| Frontend | Vue 3 + Vite | leichtgewichtig, schneller Einstieg |
| Routing | Vue Router | mehrere Seiten im Prototyp |
| State | Pinia | Demo-Login, Filter und Anfragen seitenübergreifend verfügbar |
| Backend | Java 21 + Spring Boot | Standard für REST-APIs, gute IDE-Unterstützung |
| Datenhaltung | In-Memory | kein DB-Setup, Demo-Daten beim Start |
| Austauschformat | REST / JSON | einfach, gut testbar |
| Projektsteuerung | GitHub (Issues, Weekly-Workflow, Discord) | User Stories & Weeklies an einem Ort |

---

## 5. Seiten & Navigation (Frontend)

Baut auf dem Ablauf in `docs/vorlagen_plattform/grundseite.mmd` auf und ergänzt die Seiten, die die User Stories brauchen.

```mermaid
flowchart TD
    Start(["Start"]) --> Login["Demo-Login<br/>Profil wählen"]
    Start --> Reg["Registrierung<br/>(nur Klickstrecke)"]
    Reg --> ProfilEdit
    Login --> Dash

    Dash["Dashboard<br/>Wochenziel · nächste Termine · neue Anfragen"]

    Dash --> Suche["Suche<br/>Personen & Anzeigen<br/>Filter: Fach, Thema, Format, Zeit, Angebotsart"]
    Dash --> ProfilEdit["Mein Profil bearbeiten<br/>Studium, Fächer, Lernziele,<br/>Lernformat, Verfügbarkeit, Wochenziel"]
    Dash --> MeineAnz["Meine Anzeigen<br/>erstellen · bearbeiten · löschen"]
    Dash --> Anfragen["Anfragen<br/>eingehend · ausgehend<br/>Zusage / Absage"]
    Dash --> Termine["Meine Termine<br/>sortiert · absagen · erledigt"]

    Suche --> ProfilView["Profil ansehen<br/>inkl. Bewertungen & Anzeigen"]
    ProfilView --> AnfrageForm["Kontaktanfrage<br/>Lernziel, Wissensstand, Zeitfenster"]
    AnfrageForm --> Anfragen
    Anfragen -- "Zusage" --> Termine
    Termine -- "erledigt" --> Bewertung["Bewertung abgeben<br/>Sterne + Feedback"]

    style Dash fill:#2196F3,color:#fff
    style Start fill:#4CAF50,color:#fff
```

**Wiederverwendbare Komponenten:** `ProfilCard`, `AnzeigeCard` (mit Badge *Gegenseitig* oder *Nachhilfe*), `FilterBar` (mit „Filter zurücksetzen“), `AvailabilityPicker` (Wochentag × Uhrzeit), `FormatBadge` (online / vor Ort), `StarRating`, `WochenzielProgress`.

---

## 6. Backend-Aufbau (Schichten)

```mermaid
flowchart TB
    subgraph API["Controller-Schicht"]
        PC["ProfilController"]
        SUC["SucheController"]
        AZC["AnzeigeController"]
        ANC["AnfrageController"]
        TC["TerminController"]
        BC["BewertungController"]
        MC["MetaController<br/>Studiengänge, Fächer"]
    end

    subgraph SRV["Service-Schicht"]
        MS["MatchingService<br/>Fach, Format, Zeit"]
        AZS["AnzeigeService"]
        ANS["AnfrageService<br/>Status-Logik"]
        TS["TerminService"]
        BS["BewertungService<br/>Durchschnitt"]
        LS["LernzielService<br/>Wochenfortschritt"]
    end

    subgraph REP["Repository-Schicht (In-Memory)"]
        R1["ProfilRepository"]
        R2["AnzeigeRepository"]
        R3["AnfrageRepository"]
        R4["TerminRepository"]
        R5["BewertungRepository"]
    end

    DL["DemoDataLoader"]

    PC --> R1
    PC --> LS
    SUC --> MS
    AZC --> AZS
    ANC --> ANS
    TC --> TS
    BC --> BS

    MS --> R1
    MS --> R2
    AZS --> R2
    ANS --> R3
    ANS --> TS
    TS --> R4
    LS --> R4
    BS --> R5
    DL --> REP
```

---

## 7. Domänenmodell

```mermaid
classDiagram
    class Profil {
        +Long id
        +String name
        +String studiengang
        +int semester
        +List~String~ faecher
        +List~String~ interessen
        +String lernziele
        +Lernformat format
        +int wochenzielSessions
        +boolean bietetNachhilfe
    }

    class Zeitfenster {
        +Wochentag tag
        +LocalTime von
        +LocalTime bis
    }

    class Anzeige {
        +Long id
        +String titel
        +String fach
        +List~String~ themen
        +Angebotsart art
        +Lernformat format
        +String preis
        +LocalDate datum
        +String beschreibung
    }

    class Kontaktanfrage {
        +Long id
        +String lernziel
        +String wissensstand
        +String nachricht
        +AnfrageStatus status
    }

    class Termin {
        +Long id
        +LocalDateTime zeitpunkt
        +String thema
        +String ortOderLink
        +TerminStatus status
    }

    class Bewertung {
        +int sterne
        +String feedback
    }

    class Angebotsart {
        <<enumeration>>
        GEGENSEITIG
        NACHHILFE
    }

    class Lernformat {
        <<enumeration>>
        ONLINE
        VOR_ORT
        BEIDES
    }

    Profil "1" --> "0..*" Zeitfenster : verfügbar
    Profil "1" --> "0..*" Anzeige : veröffentlicht
    Kontaktanfrage --> Profil : von
    Kontaktanfrage --> Profil : an
    Kontaktanfrage --> "0..1" Anzeige : bezieht sich auf
    Kontaktanfrage --> Zeitfenster : gewünschter Termin
    Kontaktanfrage "1" --> "0..1" Termin : führt zu
    Termin "1" --> "0..2" Bewertung : erhält
    Anzeige --> Angebotsart
    Anzeige --> Lernformat
    Profil --> Lernformat
```

**Abgeleitete Werte**, die nicht gespeichert, sondern berechnet werden:
- **Ø-Bewertung** eines Profils, aus allen Bewertungen (#5)
- **Wochenfortschritt**: Zahl der erledigten Termine dieser Woche im Verhältnis zu `wochenzielSessions` (#6)
- **freie Zeitfenster**: Verfügbarkeit minus bereits geplante Termine (#7)

---

## 8. Status-Logik: Anfrage & Termin

Beantwortet die Stories #17 (Zu-/Absage) und #4 (absagen / erledigt).

```mermaid
stateDiagram-v2
    direction LR
    state "Kontaktanfrage" as KA {
        [*] --> Offen : Anfrage senden
        Offen --> Angenommen : Zusage
        Offen --> Abgelehnt : Absage
        Offen --> Zurueckgezogen : Absender storniert
    }

    state "Termin" as T {
        [*] --> Geplant
        Geplant --> Erledigt : als erledigt markieren
        Geplant --> Abgesagt : absagen
        Erledigt --> [*] : Bewertung möglich
    }

    Angenommen --> T : Termin wird angelegt
```

Benachrichtigungen bleiben im Prototyp **in der App**: ein Badge am Menüpunkt „Anfragen“ und ein Hinweis im Dashboard. Es gibt keine E-Mails und keine Push-Nachrichten.

---

## 9. Zentraler Ablauf: vom Finden bis zur Bewertung

```mermaid
sequenceDiagram
    actor L as Lena (Studentin)
    participant FE as Vue-Frontend
    participant BE as Spring-Boot-API
    actor J as Jonas (Nachhilfe)

    L->>FE: Suche: Fach "Statistik", Format "vor Ort"
    FE->>BE: GET /api/suche?fach=Statistik&format=VOR_ORT
    BE-->>FE: Profile + Anzeigen (sortiert nach Passung)
    L->>FE: Profil von Jonas ansehen (Bewertungen, Preis)
    L->>FE: Anfrage mit Lernziel, Wissensstand, Zeitfenster
    FE->>BE: POST /api/anfragen
    BE-->>FE: Status OFFEN

    J->>FE: Dashboard zeigt neue Anfrage
    J->>FE: Zusage
    FE->>BE: POST /api/anfragen/{id}/zusage
    BE->>BE: Termin anlegen
    BE-->>FE: Status ANGENOMMEN + Termin

    Note over L,J: Termin findet statt

    L->>FE: Termin als erledigt markieren
    FE->>BE: POST /api/termine/{id}/erledigt
    L->>FE: 4 Sterne + Feedback
    FE->>BE: POST /api/termine/{id}/bewertung
    BE-->>FE: Ø-Bewertung von Jonas aktualisiert
```

---

## 10. Matching & Filter

**Filter** (#3, #8, #10, #16), kombinierbar und mit einem Klick zurücksetzbar:
Fach/Modul · Thema · Lernformat (online / vor Ort) · Angebotsart (gegenseitig / Nachhilfe) · Semester · Zeitfenster

**Sortierung nach Passung** (#9). Ein einfaches Punktesystem, das sich in der Präsentation gut erklären lässt:

| Kriterium | Punkte |
|---|---|
| je gemeinsames Fach | +3 |
| je gemeinsames Thema | +1 |
| gleiches Lernformat (oder „beides“) | +2 |
| je überschneidendes Zeitfenster | +1 |
| gleicher Studiengang | +1 |
| Semesterabstand ≤ 1 (nur bei „gegenseitig“) | +1 |

Personen **ohne zeitliche Überschneidung** werden nicht vorgeschlagen (#9). In der normalen Suche bleiben sie aber auffindbar.

---

## 11. API-Übersicht

| Methode | Endpunkt | Zweck | Story |
|---|---|---|---|
| `GET` | `/api/meta` | Studiengänge, Fächer, Themen | – |
| `GET` | `/api/demo-login` | Demo-Profile zur Auswahl | – |
| `POST` / `PUT` | `/api/profile`, `/api/profile/{id}` | Profil anlegen / bearbeiten | #1, #2, #9, #10, #12–14 |
| `GET` | `/api/profile/{id}` | Profil ansehen inkl. Ø-Bewertung | #11, #5 |
| `GET` | `/api/profile/{id}/fortschritt` | Wochenziel & Fortschritt | #6 |
| `GET` | `/api/suche?fach=&thema=&format=&art=&zeit=` | Personen & Anzeigen filtern | #3, #8, #16 |
| `GET` | `/api/profile/{id}/vorschlaege` | passende Lernpartner:innen | #9 |
| `POST` / `PUT` / `DELETE` | `/api/anzeigen`, `/api/anzeigen/{id}` | Anzeigen verwalten | #24 |
| `GET` | `/api/profile/{id}/freie-zeitfenster` | buchbare Zeiten | #7 |
| `POST` | `/api/anfragen` | Kontaktanfrage senden | #15 |
| `GET` | `/api/anfragen?an=&von=` | eingehende / ausgehende Anfragen | #17 |
| `POST` | `/api/anfragen/{id}/zusage` · `/absage` | Anfrage beantworten | #17 |
| `GET` | `/api/termine?profil=` | Terminübersicht, sortiert | #4 |
| `POST` | `/api/termine/{id}/erledigt` · `/absagen` | Termin abschließen / absagen | #4 |
| `POST` | `/api/termine/{id}/bewertung` | Bewertung abgeben | #5 |

---

## 12. Vorschlag zur Priorisierung (Entscheidung beim Product Owner)

Das Product Goal verlangt: Profil anlegen, Lernpartner finden, Nachhilfe entdecken, mit Nutzer:innen testen. Daraus ergibt sich folgender Vorschlag:

| Priorität | Umfang | Stories |
|---|---|---|
| **Must** (Product Goal) | Profil, Suche & Filter, Profil ansehen, Anzeigen | #1, #2, #3, #8, #9, #10, #11, #12, #14, #16, #24 |
| **Should** | Kontaktanfrage mit Lernziel, Zu-/Absage, Verfügbarkeit buchbar | #7, #13, #15, #17 |
| **Could** | Terminübersicht, Bewertungen, Wochenziel | #4, #5, #6 |

**Hinweise fürs Backlog-Refinement.** Einige Stories überschneiden sich stark und könnten zusammengelegt werden:
- #1 und #2: Profil anlegen
- #7 und #13: Verfügbarkeit von Nachhilfelehrer:innen
- #10 und #14: Lernformat online / vor Ort, einmal für Lernende, einmal für Lehrende
- #3 und #8: Suche und Filter

---

## 13. Projektstruktur (Monorepo)

```
studybuddy/
├── frontend/                Vue-App
│   └── src/
│       ├── views/           Dashboard, Suche, Profil, Anzeigen, Anfragen, Termine
│       ├── components/      ProfilCard, AnzeigeCard, FilterBar, StarRating, …
│       ├── stores/          Pinia: auth (Demo-Login), suche, anfragen
│       ├── services/        API-Aufrufe
│       └── router/
├── backend/                 Spring-Boot-App
│   └── src/main/java/de/hnu/studybuddy/
│       ├── api/             Controller + Request-Objekte
│       ├── service/         Matching, Anzeigen, Anfragen, Termine, Bewertungen, Lernziel
│       ├── repository/      In-Memory-Speicher
│       ├── domain/          Profil, Anzeige, Kontaktanfrage, Termin, Bewertung
│       └── config/          CORS, Demo-Daten (Lena, Jonas, …)
├── docs/
│   ├── architektur.md       dieses Dokument
│   ├── personas/
│   └── vorlagen_plattform/
└── .github/                 Issue-Vorlagen, Weekly-Workflow
```

---

## 14. Bewusst nicht im Scope

| Thema | Warum nicht | Bezug |
|---|---|---|
| Echter Login, E-Mail-Bestätigung, „nur verifizierte HNU-Studierende“ | Aufwand und Datenschutz; im Prototyp simuliert | `grundseite.mmd`, Lena Need 5 |
| Bezahlung (z. B. PayPal) | Preis wird nur angezeigt, gezahlt wird privat | Jonas |
| Chat | Kontaktanfrage mit Freitext reicht für den Test | #15, #17 |
| E-Mail- oder Push-Benachrichtigungen | nur Badges in der App | #17 |
| Echte Datenbank | Prototyp braucht keine Persistenz | – |
| Lerngruppen (mehr als 2 Personen) | in `grundseite.mmd` erwähnt, aber keine Story dazu | offen |

---

## 15. Offene Entscheidungen fürs Team

- [ ] Reicht für die Nutzertests ein Figma-Klickdummy, oder testen wir mit der Vue-App?
- [ ] Ist „Lerngruppen ansehen“ (aus `grundseite.mmd`) Teil des Prototyps? Dann fehlt noch eine User Story.
- [ ] Wer bewertet wen: nur Lernende die Nachhilfe, oder beide Seiten gegenseitig?
- [ ] Zeitfenster: Wochentag + Uhrzeit (wie in #7) oder grober (Vormittag/Nachmittag/Abend)?
- [ ] Wie läuft die Kontaktaufnahme nach der Zusage weiter (Mail-Adresse anzeigen, Discord, nur Termin)?
- [ ] Sollen doppelte Stories (siehe Abschnitt 12) im Refinement zusammengelegt werden?
