# Journal: sichtbare Kapitel und zwei Buchseiten (08.12.2026)

## Änderung im Quellcode

- Die fünf Guide-Kapitel sind als beschriftete Schaltflächen unten im Buch direkt erreichbar. Die Kurztexte heißen Start, Gene, Zucht, Anzeige und Boden; Tooltips zeigen die vollen Kapitelüberschriften.
- Guide-Absätze werden zusammenhängend und möglichst gleichmäßig auf beide sichtbaren Buchseiten verteilt. Erst wenn deren Höhe nicht reicht, wird gescrollt. Das Einleitungskapitel zeigt seine vier Werkzeuge zusammen.
- Die Pfeile für Guide, Pflanzenliste und Rezepte wurden entfernt. Die vorhandenen Scrollleisten und das Mausrad bleiben für längere Listen verfügbar.
- Die sichtbare Buchfalte trennt Guide- und Pflanzenansicht. Die Rezeptansicht erhält ihre eigene spätere Layoutkorrektur.

## Prüfung und Grenzen

Statische Prüfung: geänderte Pfade, Kapitelübersetzungen und Layoutgrenzen kontrolliert; keine Änderung an Save-Daten, Item-Identitäten, Rezeptlogik oder Server-Autorität. `git diff --check` ohne Befund. Das Spaltenverfahren bewahrt die Absatzreihenfolge und verhindert Überlappungen für die getesteten Bildschirmgrößen.

Am 08.12.2026 bestanden `:test` im Hauptmod mit **292 Tests, 0 Fehlern**. Vier neue Tests prüfen Verteilung, Reihenfolge, Scrollbedarf und kleine Bildschirmgrößen. Belege: [Testprotokoll](test-results/journal-chapters-2026-12-08/core-test.log), [JUnit-XML](test-results/journal-chapters-2026-12-08/GuideColumnFlowTest.xml) und [Prüfstatus](test-results/journal-chapters-2026-12-08/verification.json).

**Kein JAR-Build, keine Installation und keine visuelle Prüfung im Spiel für diese Änderung.** Auf Client und Server bleibt 0.2.26-alpha installiert. Vor einer Auslieferung die eingebettete Modversion erhöhen und die Versions-/Hash-Sperre des Testers anwenden. Die übrigen Rückmeldungen aus [v1.19](USER_PLAYTEST_V119_2026-12-08.md) bleiben offen: Böden sichtbarer Rezeptbeteiligter, Rezeptsuche/-sortierung, kompaktere Karten, Entdeckt/Gesamt-Zähler, Schriftklarheit und vollständige Bodenpflegehilfe.

Das Journal ist ein Java-`Screen` mit dynamischer `GuiGraphics`-Darstellung. Es gibt keine importierbare Layoutdatei für einen Webeditor. Eine genaue visuelle Abnahme braucht den Minecraft-Client und echte Screenshots daraus.
