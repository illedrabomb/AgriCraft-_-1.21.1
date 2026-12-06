# Journal: verdeckte Kinderrezepte – 0.2.21-alpha

Eine im Journal entdeckte Pflanze zeigt jetzt **sofort die Zahl ihrer
Kinderrezepte**, auch solange deren Kindarten noch unbekannt sind.
Beispiel: **Weizen + ??? → ???**. Anderes Elternteil und Kind werden erst
nach Entdeckung der **Kindart in diesem Journal** sichtbar. Nur die Kenntnis
des zweiten Elternteils genügt nicht.

Das ist dieselbe allgemeine Buchfunktion für Hauptmod und alle geladenen
Pflanzen-Add-ons. Keine Pam-Speziallogik in der Hauptmod. Beide neuen JARs
tragen **0.2.21-alpha**, Pam verlangt exakt diese Hauptmodversion.
**Nicht installiert; keine neuen Spieltests oder Release-Freigabe.**

## Bedienung und Zählregel

- Bekannte Pflanze in der Pflanzenliste auswählen. Die Schaltfläche
  **Kinderrezepte: N** zeigt alle aktiven Kombinationen mit ihr als Elternteil.
- Auf großen Oberflächen erscheinen bereits zwei Vorschaukarten. Ein Klick
  öffnet alle Kinderrezepte dieser Pflanze, zwei Karten pro Seite, mit
  Vor-/Zurück und **Zur Pflanze**. Kleine Oberflächen nutzen dieselbe
  gefilterte Ansicht ohne überlagerte Schaltflächen/Seitenhinweise.
- Unbekannte Partner/Kindarten haben Fragezeichen statt echter Icons,
  Namen oder Artkennungen. Auch die Tooltips enthalten nur `???`.
- Kindart entdeckt: Beide fehlenden Angaben werden sichtbar; die Gesamtzahl
  bleibt gleich. Individuelle Samen-Gene werden dafür nicht offengelegt.
- Vertauschte Elternreihenfolge und unterschiedliche Chancen-/Standortvarianten
  derselben Eltern-Kind-Kombination zählen einmal. Verschiedene unbekannte
  Kombinationen bleiben trotz identischer Fragezeichen als einzelne Karten
  erhalten. Ein Rezept, in dem die ausgewählte Pflanze nur das Kind ist,
  zählt nicht als ihr Kinderrezept. Die globale Liste entdeckter Zuchtrezepte
  bleibt weiterhin zugänglich.
- Keine geladenen Regeln: ausstehende Daten statt erfundener Null. Bei
  Regelwechsel, Weltwechsel oder veränderter Buchentdeckung werden Zähler,
  Maskierung und Seitenumfang aus dem aktuellen Stand neu aufgebaut.

Standardbeispiele aus den tatsächlichen Ressourcendateien:

| Pflanze | Kinderrezepte |
| --- | ---: |
| Weizen, nur Hauptmod | 4 |
| Weizen, mit Pam-Add-on | 7 |
| Bohne, mit Pam | 3 |
| Agave, mit Pam | 0 |

Datapacks und weitere Add-ons können diese Zahlen ändern. Die automatische
Pam-Saaterkennung erfindet keine Artenkreuzungen. Alle Pflanzenregeln und
Mutationsressourcen bleiben unverändert. JEI und die öffentliche Rezeptprojektion
werden nicht durch die Buchmaskierung verändert; sie ist eine Buchdarstellung,
keine Geheimhaltung der öffentlich geladenen Moddaten.

## Ausgeführte technische Prüfungen

- Hauptmod: **256 Tests, 0 failures, 0 errors, 0 skipped; `:test :build` grün**.
- Anschließend Pam: **20 Tests, 0 failures, 0 errors, 0 skipped;
  `:pam-hc2:test :pam-hc2:build` grün**, tatsächliche Pam Crops 1.0.9.
- Fünf neue Journaltests: zunächst bekannte Eltern ohne Kindentdeckung,
  maskierte Identitäten auch bei bekanntem anderem Elternteil, Aufdeckung
  für beide Elternrichtungen, keine Veränderung der Buchentdeckungen,
  deduplizierte Kombinationen ohne Verlust gleicher Fragezeichen-Karten,
  nur Elternrollen gezählt, Reload/Weltverlust/unbekannte Auswahl sowie
  gemischte Vanilla-/Pam-IDs und Arten ohne Rezept.
- Bestehende Aufdeckung nach Kindentdeckung und Layout-Prüfungen bleiben grün.
  Ein erster Lauf hatte eine falsche alphabetische Reihenfolge in einer neuen
  Testerwartung; korrigiert, vollständiges Hauptmod-Gate erneut ausgeführt.
  Der erste Log bleibt erhalten.
- [Neue gemeinsame TestGUI-Datei v1.14](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-06-v1.14.json):
  fünf offene Hauptmod-Fälle aus v1.11, sechs Pam-Fälle aus v1.13 und zwei
  neue Journalprüfungen. **13 eindeutige IDs**, Originalvalidator erfolgreich.
  Alle Versionsangaben auf 0.2.21 aktualisiert; ältere Dateien/Ergebnisse erhalten.

## Statisches Review und Datenintegrität

Review gemäß `CODE_REVIEW_NBT_GUIDELINES.md`: Änderungen betreffen nur die
clientseitige Anzeigeprojektion, Navigation, Übersetzungen und Versionen.
Es werden weder Entdeckungen erzeugt noch ItemStacks, Gene, Mengen, Inventare,
Weltzustände, Komponenten oder gespeicherte Journal-Daten geändert.

Die maskierten Karten enthalten die verdeckten IDs bereits im View-Modell
nicht mehr; Rendering und Tooltips bekommen an diesen Stellen nur fehlende
Werte und zeigen generische Fragezeichen. Gültige aktuelle Serverregeln
bleiben die einzige Rezeptquelle. Keine neue RPC-/Netzwerkstrecke.

Pflanzen-/Mutationsressourcen der Hauptmod sowie alle Pam-Daten/Visuals sind
gegenüber dem bisherigen Kandidaten bytegleich. Hauptmod-JAR weiterhin ohne
Pam-/Farmer-Inhalte. Die tatsächliche grafische Darstellung und Mausbedienung
wurden noch nicht im laufenden Spiel geprüft.

## Kandidaten und Nachweise

Separat bereitgelegt:
`D:\local-agent\minecraft\journal-hidden-0.2.21-alpha-2026-12-06`.

| Datei | SHA-256 |
| --- | --- |
| cropgenetics-0.2.21-alpha.jar | `2a4ed1a4d4995eb56499b137ad0978bbaf82244dd52073a4bb5485fa798b260b` |
| cropgenetics_pam-0.2.21-alpha.jar | `a5ed996e4b470b34a7b6a7bf46c301aa7f7935ed68f6decf3551c07811ee394d` |

[Prüfprotokoll und Counts](test-results/journal-hidden-0221-2026-12-06/verification.json) ·
[Hauptmod-Log](test-results/journal-hidden-0221-2026-12-06/journal-hidden-0221-core.log) ·
[Pam-Log](test-results/journal-hidden-0221-2026-12-06/journal-hidden-0221-pam.log).
Gezielte JUnit-XMLs und der ursprüngliche Fehlerlog liegen im selben Ordner.
