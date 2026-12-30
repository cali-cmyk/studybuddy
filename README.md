# Study Buddy

**Das digitale schwarze Brett zum gemeinsamen Lernen an der Hochschule Neu-Ulm.**

Studierende der HNU finden über Study Buddy passende Lernpartner:innen, z. B. nach Studiengang,
Semester, Fach und verfügbaren Zeiten. Studierende aus höheren Semestern können dort Nachhilfe anbieten.

Studienprojekt im Modul *Customer Centricity und Agile Management* (DEM5), Hochschule Neu-Ulm
Projektzeitraum: 10.12.2026 – 14.01.2027 · Endpräsentation: 14.01.2027

---

## Design Challenge

> Wie könnten wir Studierenden der HNU ermöglichen, schnell und unkompliziert passende
> Lernpartner:innen und Nachhilfe zu finden, sodass sie motivierter lernen und ihre Prüfungen
> erfolgreicher bestehen?

## Product Goal

> Bis zum 14.01.2027 liegt ein klickbarer Prototyp vor, mit dem HNU-Studierende ein Profil anlegen,
> passende Lernpartner:innen finden und Nachhilfeangebote entdecken können. Der Prototyp ist mit
> echten Nutzer:innen getestet.

## Ergebnis

Wir entwickeln einen **Clickdummy**, keine produktive Software.

## App starten

Vue-Frontend (`frontend/`) und Java-Backend (`backend/`) nach der
[Grundarchitektur](docs/architektur.md). Voraussetzung: Java 21 und Node.js ab 22.12.

```bash
# Terminal 1: Backend auf Port 8080 (Windows: mvnw.cmd spring-boot:run)
cd backend
./mvnw spring-boot:run

# Terminal 2: Frontend
cd frontend
npm install
npm run dev
```

Danach http://localhost:5173 öffnen. Die Daten liegen nur im Arbeitsspeicher: Nach einem Neustart des
Backends sind wieder die Demo-Daten da. Backend-Tests: `./mvnw test` im Ordner `backend`.

## Miro agiles Projekt-Board

<img width="1112" height="824" alt="Entwurf 1" src="https://github.com/user-attachments/assets/16d8a9d5-20ea-4c69-a796-86934934f23d" />

<img width="1098" height="816" alt="Entwurf 2" src="https://github.com/user-attachments/assets/4d83dfeb-0d82-414b-a333-0d20e09f3772" />

<img width="1126" height="758" alt="Entwurf 3" src="https://github.com/user-attachments/assets/1535f372-d575-44c6-8c9a-259ab9da395c" />

---

## Team "Buddy Guards"

| Rolle | Person | GitHub |
|---|---|---|
| Product Owner | Paul | [@rnkpaul](https://github.com/rnkpaul) |
| Scrum Master | Tim | [@veldnastar](https://github.com/veldnastar) |
| Developer | Bünyamin | [@Sifirim](https://github.com/Sifirim) |
| Developer | Jan | [@cali-cmyk](https://github.com/cali-cmyk) |
| Developer | Patrizia | [@paki6](https://github.com/paki6) |
| Developer | Tabea | [@Bea0283](https://github.com/Bea0283) |

- **Product Owner:** verantwortet den Produktwert, priorisiert das Backlog und formuliert User Stories.
- **Scrum Master:** moderiert Weeklies, Reviews und Retrospektiven und räumt Hindernisse aus dem Weg.
- **Developers:** arbeiten cross-funktional an Research, Wireframes, Prototyp, Testing und Qualität.

**Teamwerte:** Offenheit/Kommunikation · Fokus · Respekt · Eigeninitiative · Hilfsbereitschaft

**Spielregeln:**
- Pünktlichkeit und Timeboxing
- Feedback direkt und konstruktiv
- Rolle treu bleiben
- Kein Fingerpointing

---

## Vorgehen

Wir arbeiten nach **Scrum** in drei Sprints von je etwa einer Woche. Sprint 2 liegt über den
Weihnachtsferien und ist deshalb etwas länger. Innerhalb der Sprints setzen wir Methoden aus
**Design Thinking** und **Lean Startup** ein.

### Meetings

| Format | Form | Rhythmus |
|---|---|---|
| Sprint Planning | in Präsenz, in der Vorlesung | zu Beginn jedes Sprints |
| Weekly | online | 1× pro Woche |
| Sprint Review | in Präsenz, in der Vorlesung, mit Feedback vom Prof | am Ende jedes Sprints |
| Retrospektive | in der Vorlesung | am Ende jedes Sprints |

### Definition of Done

Eine User Story ist fertig, wenn:
- [ ] alle Akzeptanzkriterien erfüllt sind,
- [ ] sie im Clickdummy umgesetzt und klickbar ist,
- [ ] mindestens ein weiteres Teammitglied sie geprüft hat,
- [ ] der Product Owner sie abgenommen hat,
- [ ] das Issue im Board auf *Done* steht und eine verantwortliche Person zugewiesen ist.

### Definition of Ready

Eine User Story darf in einen Sprint, wenn:
- [ ] sie im Format *„Als [Rolle] möchte ich [Funktion], um [Nutzen] zu erreichen."* formuliert ist,
- [ ] Akzeptanzkriterien vorhanden sind,
- [ ] Priority und Size im Board gesetzt sind,
- [ ] sie sich auf die Design Challenge zurückführen lässt.

### Eingesetzte Methoden

| Methode | Rahmenwerk | Zweck | Ergebnis |
|---|---|---|---|
| Team Canvas | Scrum / Teamarbeit | Rollen, Werte, Regeln und Ziele klären | [Miro-Board](https://miro.com/app/board/uXjVEGkFYjs=/) |
| Personas | Design Thinking | Zielgruppen und ihre Bedürfnisse verstehen | [docs/personas](docs/personas/README.md) |
| Lean Canvas | Lean Startup | Geschäftsmodell als prüfbare Hypothesen festhalten | [Miro-Board](https://miro.com/app/board/uXjVEGkFYjs=/) |
| Product Backlog mit User Stories | Scrum | Anforderungen sammeln, priorisieren und verteilen | [GitHub Project Board](https://github.com/users/cali-cmyk/projects/5) |

---

## Wo finde ich was?

| Inhalt | Ort |
|---|---|
| Product Backlog, Status und Zuständigkeiten | [GitHub Project Board "kanban"](https://github.com/users/cali-cmyk/projects/5) |
| User Stories | [GitHub Issues](https://github.com/cali-cmyk/studybuddy/issues) |
| Team Canvas, Lean Canvas, Workshop-Ergebnisse | [Miro-Board](https://miro.com/app/board/uXjVEGkFYjs=/) |
| Personas | [docs/personas](docs/personas/README.md) |
| Architektur | [docs/architektur.md](docs/architektur.md) |
| Ursprünglicher Clickdummy (HTML) | [clickdummy](clickdummy) |
| Kontext für KI-Assistenten | [AGENTS.md](AGENTS.md) |
