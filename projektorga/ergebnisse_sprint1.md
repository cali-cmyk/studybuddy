# Ergebnisse Sprint 1 
10.12. - 17.12.26

## Sprint-Ziel
- Personas vervollständigen
- Empathy Map pro Persona erstellen
- Erste UX-Vorlagen für alle Seiten erstellen
- User Stories festlegen und schätzen
- Wöchentliche Agenda einführen, für weniger Ablenkung in Meetings
- Timeboxing einführen
- grobe Architektur festlegen

## Fortschritte (pro Person)

### Jan
#### Grundarchitektur: 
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
Bewährter Aufbau: Vue.js und Spring Boot wie im vorherigen Projekt, das Team kennt den Stack bereits
In-Memory-Datenhaltung: keine echte Datenbank nötig, da wir einen klickbaren Prototyp bauen

Neu: State(pinia), damit mehrere Views auf dieselben Daten zugreifen können (Profil, Filter bei der Suche etc.) 

#### Agenda: 

Workflow & Issue-Template inkl. automatischer Erinnerung über Discord umgesetzt. 

<img width="2014" height="964" alt="grafik" src="https://github.com/user-attachments/assets/2a201700-340e-4ed2-b608-39d552a6ca64" />



### Patrizia
#### UX
- UX Vorlage für BuddySuche Hauptseite
- UX Vorlage für Profilinhalte und -aufbau
- UX Vorlage von Lernbuddy suche
- Ablaufdiagramm Profil erstellen über Mermaid

#### Prüfungsleistung
- Prüfungsleistung im Blick erhalten und erinnern



### Paul
#### Product Backlog
- Die User Stories mit den Empathy Maps und den UI/UX-Entwürfen abgeglichen und prüfbare Akzeptanzkriterien ergänzt.
- Zwei fehlende Schritte als eigene Stories angelegt: Lernbuddy-Gesuch veröffentlichen (#31) und auf eine Anzeige antworten (#32). Die Zu- oder Absage bleibt separat in #17.
 


### Tabea
#### Empathy Map
- Empathy Map erstellt + mit Team durchgesprochen
- Grundlage für weitere Entscheidungen bzgl. Systemaufbau/ Frontend

#### Projektorganisation
- Organisation innerhalb GitHub-Projekt und Meetingprotokolle festlegen

### Bünyamin
#### Empathy Map
- Empathy Map erstellt + mit Team durchgesprochen
- Grundlage für weitere Entscheidungen bzgl. Systemaufbau/ Backend
  
### Tim
### Scrum Master Tasks
- moderieren der Weeklies und Sprintplannung
- unterstützen des PO bei Product-Backlog Management
- generelle Organisationsunterstützung innerhalb des Teams


## Gruppenfortschritte
- besseres Einhalten + Einschätzen der Meetingzeiten -> Timeboxing
- Weniger Abschweifen von Themen + Aufgaben -> Agenda strukturiert durchgehen


## Retrospektive (s. Flipchart)
### Liked
- Dokumentation
- Gute Kommunikation
- „Kurze“ und zielgerichtete Termine
- Agenda
- Gute Zusammenarbeit
- Teamzusammenhalt
- Spaß beim Projekt
- „I like the team“

### Learned
- Eine Agenda ist sehr wichtig und hilfreich
- Zusammenarbeit klappt mit Agenda und Timeboxing besser
- Bessere Orga = bessere Ergebnisse
- Strukturierter in die Meetings gehen
- Es geht auch ohne Stress
- Für die Zukunft: mehr Zeit nehmen, auch direkt vor dem Meeting

### Lacked
- Zeitmanagement
- Anwesenheit bei kurzfristigen Terminen
- Zeit für Meetings mit allen


## Präsentation
1. Intro + Was hat sich Team intern verbessert
2. Empathy Maps
3. Architektur
4. UX-Designs
5. Ausblick nächster Sprint + Outro

## Offene Punkte
-
