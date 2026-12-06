# Manueller Testexport v1.7 vom 06.12.2026

Quelle: `test-results-2026-12-06 (2).zip`, exportiert um 19:37:53 Europe/Berlin.
Die eingebettete Suite stimmt inhaltlich mit der vollständigen v1.7 im Repository
überein. Sie nennt Crop Genetics 0.2.15-alpha; der Export enthält keinen unabhängig
ausgelesenen Laufzeit-JAR-Hash. Quellstand für diese Einordnung: `0666ac83a`.

Unveränderte [Originalresultate](results-original.json), zwei Originalbilder und
[Herkunft/Prüfsummen](provenance.json) sind hier gesichert. Die früheren Exporte
bleiben unverändert. Keine Spielaktionen, Builds oder neuen automatisierten Tests
bei dieser Auswertung. Kommentare und Bilder werden als Testbelege und Wünsche
ausgewertet; sie lösen keine eigenständige Codeänderung aus.

## Gemeldeter Stand

49 Einträge: **42 pass, 2 fail, 5 blocked**. Das sind die Bewertungen des manuellen
Exports, keine hier neu reproduzierten Ergebnisse. Bestehende PASS nicht pauschal
erneut testen. Für technische Sonderfälle ohne beigefügte Einzelnachweise wird
keine zusätzliche vollständige technische Abnahme behauptet.

- **GE-13, fail:** Eine im Analysator untersuchte normale Karotte stapelt laut
  Kommentar weiterhin nicht mit einem bereits analysierten Karottensamen.
  Das bleibt ein offener Fehlerbericht. Der aktuelle Code normalisiert normale
  Saat in `CropItems.analyzedSeedCopy`, erhält aber unbekannte Zusatzeigenschaften
  vorsichtig. Ohne beide konkreten Itemidentitäten, Werte, Analysezustände,
  Herkunft und Zusatzdaten lässt sich die Ursache noch nicht bestimmen.
  Unterschiedliche Gene oder andere Eigenschaften dürfen weiterhin getrennt bleiben.
- **GE-12a, fail:** Es fehlen verständliche Zuchtinformationen. Gewünscht werden
  Rezepte im Buch, sobald die Ergebnisart analysiert ist, und immer sichtbare
  Rezepte in JEI. Die zwei Bilder veranschaulichen die gewünschte Darstellung;
  sie sind kein Nachweis der fehlenden technischen 100-%-Zuchtvorbereitung von
  GE-12a und belegen keinen Fehler der 4er-Grenze.
- **Blockiert:** GE-12c, BAL-02, BAL-01, MOD-01 und MOD-02. Keine Umdeutung zu PASS
  oder Fehler; optionale Modfälle bleiben optional.
- **GE-12 ist im Export pass**, obwohl GE-12a fehlschlägt und GE-12c blockiert ist.
  Diese Übersicht bedeutet deshalb keine vollständige Abnahme ihrer Unterfälle.
  Der rohe Ergebnisstand wird nicht umgeschrieben.

## Zuchtinformation gegen aktuellen Quellstand

Die mitgelieferte Standardregel ist **Weizen + Kartoffel → Karotte**, mit
Artenchance 0,75. **Karotte + Kartoffel → eine weitere Art** ist kein gebündeltes
Standardrezept. Ein leeres Ziel bei dieser Kombination beweist daher keinen Defekt.
Andere aktive Server-Datenpakete wurden bei dieser Auswertung nicht ausgelesen.

Derzeit zeigt das Journal nur Kombinationen, bei denen **beide Elternarten und
die Kindart** im Buch entdeckt wurden (`JournalMutationRules.revealedTriples` und
`SeedJournalItem.knownMutations`). Der Wunsch, allein mit entdeckter Kindart das
Rezept zu sehen, weicht davon ab und ist als gewünschte Verhaltensänderung erfasst.
Die aktuelle JEI-Anbindung enthält Pflanzenbedingungen und Rückwandlungshilfen,
aber keine eigene Zuchtrezept-Kategorie wie auf dem Vergleichsbild.

Für eine verständliche Standard-Zuchtanleitung: zwei reife Pflanzen Weizen und
Kartoffel direkt gegenüber um einen leeren doppelten Pflanzstab auf geeignetem,
bewässertem Acker; Eltern in einfachen Stäben, alle auf gleicher Höhe. In der
Nähe warten, entstandenes Kind abbauen und den Samen analysieren. Nachwuchs ist
zufällig, nicht jeder Versuch muss eine Karotte liefern. Der vorbereitete
GE-12a-Sonderfall mit sicherer Artenauswahl ist davon getrennt.

## Weitere Wünsche aus den Kommentaren

- **GE-13:** mehrere unanalysierte oder analysierte Samen gleichzeitig in den
  Analysator legen. Der aktuelle Analysator begrenzt auf **einen Gegenstand**
  (`SeedAnalyzerBlockEntity.getMaxStackSize`). Die v1.7 beschreibt das ausdrücklich
  als bisherigen Umfang; Stapelverarbeitung ist eine Erweiterung, nicht die
  bereits gelieferte Korrektur der Karottenidentität.
- **UI-04, weiterhin pass:** Schaltfläche im Analysator, die das eingelegte Buch
  öffnet, ohne es herausnehmen zu müssen. Als Erweiterungswunsch festgehalten.

## Erntemengen aus den gemeldeten Summen

| Pflanze | Ertrag | Ernten | Produkte | Beobachteter Durchschnitt | Rechnerischer Standardmittelwert |
| --- | ---: | ---: | ---: | ---: | ---: |
| Kürbis | 1 | 30 | 30 | 1,000 | 1,00 |
| Kürbis | 2 | 30 | 34 | 1,133 | 1,19 |
| Kürbis | 5 | 30 | 51 | 1,700 | 1,78 |
| Kürbis | 8 | 30 | 70 | 2,333 | 2,38 |
| Kürbis | 10 | 30 | 74 | 2,467 | 2,60 |
| Karotte | 1 | 30 | 70 | 2,333 | 2,50 |

Die gemeldeten Kürbismittel steigen mit dem Ertragswert. Abweichungen vom
rechnerischen Mittel sind bei Zufall möglich. Der Karottenkommentar nennt
30 Klicks; die Auswertung übernimmt sie als gemeldete Ernten, ohne die Reife
jedes Klicks nachträglich bestätigen zu können. Es fehlen Einzelmengen und eine
vorab vereinbarte statistische Entscheidungsgrenze. Daher deskriptive Stichprobe,
keine hier zusätzlich abgenommene exakte Wahrscheinlichkeitskurve oder Kontrolle
aller Einzelgrenzen.

## Nächste getrennte Arbeitspakete

1. Konkretes nicht stapelbares Karottenpaar und geladenen Build vergleichen,
   Ursache feststellen, dann gezielt korrigieren und nachprüfen.
2. Gewünschte Zuchtanzeigen im Journal und JEI als eigenen Funktionsumfang
   umsetzen; Standardkombinationen verständlich erklären.
3. Analysator-Stapel und Buch-Schaltfläche als separate Erweiterungen behandeln.

Keine pauschale Releasefreigabe aus den beiden Übersichten ableiten. Kein neues
Testergebnis und keine Modauslieferung durch das Archivieren dieses Exports.

## Originalbilder zu GE-12a

![Gewünschte Buchansicht mit Zuchtkombinationen](screenshots/GE-12a/shot-1796581595933-u0dwnc50krk.png)

![Gewünschte JEI-Zuchtrezeptansicht](screenshots/GE-12a/shot-1796581613477-qt9ymoffww8.png)
