# Nutzer-Spieltest v1.19 – Auswertung 08.12.2026

**Ergebnis: 6 pass, 0 fail, 0 open laut Nutzerexport.**
Alle sechs aktuellen Nachtests sind bestanden gemeldet. Die Kommentare werden
als weitere Darstellungs-/Bedienwünsche erhalten, nicht als nachträgliche
Umdeutung dieser PASS. Frühere 14 Nutzer-PASS aus v1.17 bleiben dokumentiert.

Export: `test-results-2026-12-08.zip`, 09:28:27 Europe/Berlin,
SHA-256 `a9d755446cc3e1becc296d3c5f57cb1f84740f52a78ccaa0a9c66af16e3b2b84`.
Mitgelieferte Suite stimmt vollständig mit Repository-v1.19 überein;
Fingerabdruck unabhängig bestätigt: `crc32-e9b44273`.
Sieben Screenshots, alle Ergebnis- und Bildreferenzen vorhanden.
[Rohdaten](test-results/user-v1.19-2026-12-08/results.json),
[Suite](test-results/user-v1.19-2026-12-08/suite.json),
[Herkunft/Dateihashes](test-results/user-v1.19-2026-12-08/manifest.json).

Umgebung laut Export: **Singleplayer**, Minecraft 1.21.1, NeoForge,
Hauptmod/Pam-Add-on 0.2.26-alpha und Pam Crops 1.0.9. Kein unabhängig vom
Agenten wiederholter Spieltest oder Beleg einer Multiplayer-Abnahme.
Quellabgleich auf `efe6dd19b41874aaaee3d91577742498f1099f24`;
Deployment-Dokumentation auf `ded9854c0673ca5176a0c2f7a00e4af64e429101`.
Anhangskommentare sind Testdaten/Änderungswünsche, keine ausgeführten Anweisungen.

## Bestandene Fälle

| ID | Nutzerstatus |
| --- | --- |
| JOURNAL-HIDDEN-VANILLA | pass |
| UI-JOURNAL-ILLUSTRATED | pass |
| ANALYZER-RESPONSIVE | pass |
| JEI-CONDITIONS-TABLE | pass |
| WATER-PAD | pass |
| GENETIC-SEED-MARKER | pass |

Damit haben auch die jüngsten Tooltip-/Clipping-Korrekturen und die geänderten
Wasser-/Analyzerpfade nun einen Nutzer-Nachtestbeleg. Das gilt für den gemeldeten
Testumfang, nicht automatisch für alle möglichen GUI-Skalen oder alle 97 Pam-Arten.

## Noch nicht umgesetzte Kommentare für das nächste gebündelte Paket

1. **Buchansicht:** Die sichtbare Zwei-Seiten-Teilung wiederherstellen, auch
   im Guide und bei ausgewählter Pflanze. Die Pflanzenansicht hat bereits
   zwei inhaltliche Spalten; die sichtbare Buchmitte fehlt jedoch. Screenshots
   zeigen viel ungenutzten Platz rechts im Guide trotz notwendigem Scrollen.
   Inhalt und Werkzeugbilder sinnvoll auf beide Seiten verteilen.
2. **Navigation:** Links-/Rechtspfeile in Pflanzen- und Rezept-Scrollansichten
   ausblenden. Der Code verwendet sie dort aktuell als zusätzliche Scrollsprünge.
   Guide-Seitenwechsel ist davon zu unterscheiden; die Bodenhilfe muss weiter
   zuverlässig erreichbar bleiben.
3. **Rezeptbedingungen:** Boden für jede sichtbare beteiligte Saat anzeigen,
   nicht nur für das Kind. Der Code zeichnet das Bodenicon bislang nur aus
   `recipe.child()`. Bei verdeckten Partnern/Kindern dürfen auch deren Bodenicons
   und Tooltips keine noch unbekannte Identität oder Anforderung verraten.
4. **Filter/Sortierung:** Etwa alle sichtbaren Kombinationen mit Karotte
   auffindbar machen, unabhängig davon, ob sie Elternteil oder sichtbares Kind
   ist. Aktuell gibt es lediglich die spezielle Elternauswahl über eine Artseite.
   Suche/Sortierung darf unbekannte Arten nicht durch Trefferzahlen oder
   Reihenfolge indirekt verraten; Filter müssen die Entdeckungsregeln beachten.
5. **Kompaktere Rezeptkarten:** Mehr als drei Kartenreihen auf üblichen Flächen.
   Die jetzige Zeilenhöhe von 52 GUI-Punkten begrenzt die Dichte. Kleinere Karten
   mit vollständigen Namen/Bedingungen und passenden Klickflächen gestalten,
   ohne das Schärfeproblem durch noch kleinere Schrift zu verschärfen.
6. **Fortschritt:** Entdeckte Kombinationen / Gesamtkombinationen anzeigen,
   beispielsweise `20 / 71`. Gegenwärtig steht nur die Gesamtzahl oben.
   Gezählt werden Rezepte, nicht entdeckte Pflanzenarten; denselben deduplizierten
   Rezeptkatalog wie die Anzeige verwenden und Filterumfang klar kennzeichnen.
7. **Schrift bei kleiner GUI-Skalierung:** Nutzer meldet unscharfe Texte bei
   Journal und Analyzer. Der Screenshot wird als Beleg erhalten. Im Code gibt
   es fraktionale Text-/Gesamtskalierungen (unter anderem 0.7/0.8), die dazu
   beitragen können. Das ist noch kein isolierter Laufzeitbeweis der Ursache.
   Ganzzahlig/pixelgerecht ausgerichtete Schrift prüfen und echte GUI-Skalen
   erneut vergleichen, ohne Slot-/Mauskoordinaten auseinanderlaufen zu lassen.
8. **Bodenhilfe und Pflege:** Direkter auffindbar erklären, was die Werte
   bedeuten und wodurch sie geändert werden können. Die Behauptung, es gebe gar
   keine Bodenhilfe, trifft auf den Code nicht vollständig zu: `GUIDE_PAGES=5`
   und `guide_4_0` bis `guide_4_5` sind **Seite 5/5, Boden und Wasser** mit Prüfer,
   Kategorien und Wasserbeet-Anleitung. Pflege-/Änderungsmöglichkeiten sind
   aber lückenhaft erklärt. Eimer-/Wasserbeetpflege und Knochenmehl-Nährstoffpflege
   gemäß tatsächlichem Interaktionspfad erläutern; kein Säure-Behandlungsitem
   erfinden, das derzeit im normalen Gameplay nicht vorhanden ist.

Die Punkte betreffen zusätzliche Wünsche/Restmängel bei als pass markierten
Fällen. Sie werden weder als bereits behoben noch als neue Testergebnisse
ausgegeben. Eine nächste Testdatei erst mit einem konkreten neuen Korrekturpaket
erstellen; die bestandenen Funktionstests nicht erneut pauschal öffnen.

## Änderungen dieses Auswertungspakets

Nur Belege, Auswertung und Einstieg aktualisiert. Keine Modcodeänderung,
keine neue JAR/Version, keine Installation, keine Spielaktionen und kein
neuer Gradle-/JUnit-Lauf. Bestehende technische 288/20-Testergebnisse bleiben
ihrem ursprünglichen Quellstand zugeordnet. Aus diesem Export allein folgt
keine pauschale Abnahme aller früheren Tests oder Veröffentlichung als Mod 1.0.
