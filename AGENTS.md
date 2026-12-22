# AGENTS.md – Study Buddy (Team "Buddy Guards")

Kontextdatei für KI-Agents, die in diesem Repo arbeiten. Lies diese Datei vollständig, bevor du
Artefakte erstellst oder änderst.

**Lies außerdem immer die [`README.md`](README.md).** Dort stehen Design Challenge, Product Goal,
Team und Rollen, Sprints, Meetings, Definition of Done/Ready und die eingesetzten Methoden.
Diese Datei ergänzt nur, was für KI-Agents zusätzlich wichtig ist. Single Source of Truth ist jedoch immer das Repo und dessen aktuelle Inhalte.

---

## 1. Kontext: Studienprojekt

- **Modul:** Customer Centricity und Agile Management (DEM5), Hochschule Neu-Ulm (HNU)
- **Prüfungsleistung 2:** Mündliche Prüfung auf Grundlage eines selbstständig durchgeführten
  agilen Projekts
- **Ziel:** Erlernte agile Arbeitsweisen anwenden, um eine **digitale Innovation** hervorzubringen
  und vorzustellen

### Schwerpunkte des Profs
Neben dem Ergebnis legt der Prof besonderen Wert auf:
1. **Projektmanagement**: nachvollziehbare Planung, Steuerung und Transparenz (Backlog, Sprint-Ziele,
   Verantwortlichkeiten, Fortschritt)
2. **Arbeit mit der Design Challenge**: Die Challenge ist roter Faden; jedes Ergebnis muss sich auf sie
   zurückführen lassen
3. **Scrum**: Rollen, Events und Artefakte sauber anwenden und sichtbar machen

### Rahmen laut Aufgabenstellung

- Kleingruppen à 5–6 Personen
- Design Challenge wird zu Beginn gemeinsam definiert
- 3 Iterationen; in jeder Iteration passende agile Methoden anwenden (u. a. **Design Thinking,
  Lean Startup, Scrum**)
- **Nach jeder Iteration ein Review-/Feedbacktermin** mit dem Prof
- Klare Rollenverteilung im Team

### Abzugebende Ergebnisse

1. **Präsentation**: Vorgehensweise + Ergebnis
2. **Erste funktionierende digitale Innovation**: bei uns ein **Clickdummy**

### Bewertung

- **70 % Team**, **30 % individuell**
- Der individuelle Beitrag wird über drei Quellen erfasst:
  1. **Contribution Check im Review**: Jede Person stellt kurz ihren Beitrag zur Iteration vor
  2. **Sichtbarer Beitrag im Backlog**: Nachvollziehbar, wer woran gearbeitet hat. Aufgaben bis zur
     Definition of Done und fachliche Unterstützung des Teams zählen gleich
  3. **Sprint-Reflexion**: Nach jeder Iteration festhalten, welche Aufgaben jede Person übernommen hat
     und welche Learnings sie mitnimmt

### Akzeptanzkriterien (jedes Artefakt sollte auf mindestens einen Punkt einzahlen)

- Vorgehen orientiert sich an agiler Arbeitsweise (Iterationen/Sprints)
- Verschiedene agile Praktiken/Methoden angewendet **und transparent kommuniziert, wann welche
  Methode warum** zum Einsatz kam
- Agile Meetingformate genutzt (Dailies, Weeklies, Retrospektiven o. ä.)
- Für jede Iteration ein **klares Sprint-Ziel**
- Digitales Backlog gepflegt
- Zwischenergebnisse in Reviews vorgestellt
- **Review-Feedback nachweislich in die Weiterentwicklung eingeflossen**
- Jede Person hat eine definierte Rolle (Crossfunktionalität)
- Herausforderungen in der Zusammenarbeit verdeutlicht
- Learnings aus der Zusammenarbeit aufgenommen
- Zusammenarbeit hat sich über die Zeit **sichtbar verbessert**

---

## 2. Produkt: feste Rahmenentscheidungen

- Zielgruppe: Studierende der Hochschule Neu-Ulm
- Kernfunktionen: Lernpartner-Matching und Vermittlung von Nachhilfe
- Bezahlung: Die App **vermittelt nur den Kontakt**, bezahlt wird außerhalb der App
- Lernort: vor Ort an der Hochschule und online
- Ergebnis ist ein **Clickdummy**, keine produktive Software

### Lean Canvas (Hypothesen, Stand 10.12.2026; aktuelle Fassung im Miro)

| Feld | Hypothese |
|---|---|
| 1 Problem | Lernpartner gesucht; Nachhilfelehrer gesucht → jeweils passend zu Fach/Studiengang |
| 2 Kundensegmente / Early Adopter | HNU-Studierende; Nachhilfelehrer:innen |
| 3 Alleinstellungsmerkmal | Sortierung nach Studiengang + Semester; Nachhilfe nach Thema; gemischte Gruppe → jeder lernt seins |
| 4 Lösungshypothese | App/Webseite, um Lernbuddy zu finden → extra Seite für Nachhilfe |
| 5 Kanäle | Flyer an der HNU; WhatsApp-Gruppen der Studiengänge + Semester |
| 6 Einnahmequellen | Zukunft: Werbeeinnahmen von Nachhilfeagenturen |
| 7 Kostenstruktur | Zukunft: Server |
| 8 Erfolgskriterien | Aufrufzahlen, Userkonten, (App-Review) |
| 9 Unfairer Vorteil | Selbst Studierende → eigene Validierung möglich |

---

## 3. Aktueller Stand: Repo als Single Source of Truth

Diese Datei ist kein Statusbericht. Den aktuellen Stand holst du dir bei jeder Aufgabe selbst (ggf. nochmal git pull vor Nachschauen ins Repo):

- **Repo-Inhalte:** alle Dateien und Ordner im Repo sowie die Git-Historie (`git log`)
- **Backlog:** GitHub Issues in `cali-cmyk/studybuddy` und das Project Board "kanban"
  (https://github.com/users/cali-cmyk/projects/5)
  - Felder im Board:
    - Status: Backlog / Ready / In progress / In review / Done
    - Priority: P0 / P1 / P2
    - Size: XS / S / M / L / XL
    - Assignees, Milestone, Start date, Target date
- **Workshop-Flächen:** Miro, https://miro.com/app/board/uXjVEGkFYjs=/
  (nur lesbar, wenn ein Miro-Zugang eingerichtet ist)

Regeln:
- Was im Repo oder im Backlog steht, gilt vor den Abschriften in dieser Datei.
- Fehlt eine Information, frag nach, statt sie anzunehmen.

---

## 4. Konventionen

### User Stories
- Neue Stories über die Issue-Vorlage [`.github/ISSUE_TEMPLATE/user-story.yml`](.github/ISSUE_TEMPLATE/user-story.yml)
  anlegen. Format und Definition of Ready stehen in der README.
- **Status, Priorität und Größe werden ausschließlich über die Felder im Project Board gepflegt**,
  nicht im Issue-Text. Priority: P0 = hoch, P1 = mittel, P2 = niedrig.
- Ältere Issues enthalten teils noch Angaben wie "Priorität:" oder "Status:" im Text. Diese sind
  veraltet. Es gelten die Board-Felder.
- **Jedes Issue braucht eine:n Assignee.** Das ist relevant für die individuelle Bewertung.

### Sprache & Stil
- Alle Inhalte auf **Deutsch**.
- Sachlich und knapp, Markdown-Tabellen für strukturierte Daten.
- Datumsformat `TT.MM.JJJJ`.

### Clickdummy
Leitplanken, keine starren Vorgaben:

- **Story-Bezug:** Umsetzungen im Clickdummy beziehen sich auf eine User Story im Backlog. Keine
  zusätzlichen Features ohne Rückfrage.
- **An den Design-Vorlagen orientieren:** Vor jeder neuen Seite die Vorlagen unter
  [`docs/vorlagen_plattform/`](docs/vorlagen_plattform/) ansehen und Aufbau, Farben und Ablauf daran
  ausrichten. Sinnvolle Abweichungen sind erlaubt, größere kurz begründen.
- **Gemeinsame Styles durchziehen:** Farben, Schriften und wiederkehrende Elemente (z. B. Kopfzeile,
  Karten, Buttons) zentral definieren und auf allen Seiten wiederverwenden, statt sie pro Seite neu
  zu gestalten.

### Git
- Nicht direkt auf `main` committen. Feature-Branch anlegen bzw. auf Namen zugewiesenen, bestehenden Branch verwenden und PR stellen.
- Branch-Namen: `<typ>/<kurzbeschreibung>`, z. B. `docs/add-personas`.
- Commits nach **Conventional Commits**: `docs: …`, `feat: …`, `fix: …`, `chore: …`.
- Nur committen oder pushen, wenn ein Mensch es ausdrücklich verlangt.
- über den User committen, nicht mit Kürzel/ Name Claude oder anderer KI

---

## 5. Arbeitsregeln für Agents

### Quellen
- Vor jeder Aufgabe den aktuellen Stand aus README, Repo und Backlog lesen (Abschnitt 3). Nicht aus
  dem Gedächtnis oder aus älteren Kopien arbeiten.
- Informationen, die für das Team oder den Prof sichtbar sein sollen, gehören in die README bzw.
  unter `docs/`, nicht in diese Datei. Diese Datei nur ändern, wenn sich Rahmen oder Regeln für
  Agents ändern.
- Widersprüche zwischen Quellen nicht still auflösen, sondern benennen.

### GitHub
- Auf Issues, PRs und das Project Board standardmäßig **nur lesend** zugreifen.
  Änderungen nur nach ausdrücklicher Freigabe.

### Inhaltlich
- Jedes neue Artefakt auf die **Design Challenge** zurückführen und einer **Methode und einem Sprint**
  zuordnen. Die Präsentation muss zeigen, *wann welche Methode warum* eingesetzt wurde.
- Beiträge immer **Personen zuordnen**, z. B. über Assignees, Autor:innen oder Reflexionen.
- **Review-Feedback** immer mit Datum festhalten und mit konkreten Backlog-Änderungen verknüpfen.
- Lean-Canvas-Inhalte sind Hypothesen. Validierte Punkte kennzeichnen, z. B. durch Interviews oder Tests.
- Neue Features gegen die Persona-Dealbreaker prüfen.
- Keine Fakten erfinden, z. B. Interviewergebnisse, Feedback des Profs oder Zahlen.
  Bei Lücken nachfragen.
