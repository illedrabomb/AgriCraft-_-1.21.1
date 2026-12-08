# Journal-Revision für Version 1 (08.12.2026)

## Umfang

- Die Rezeptseite zeigt den Fortschritt als entdeckte / insgesamt vorhandene eindeutige Zuchtkombinationen. Die Zählung bezieht sich auf den gewählten Elternfilter oder die Gesamtübersicht, nicht auf den Textsuchfilter.
- Das Suchfeld findet nur Pflanzen, deren Name auf der Rezeptkarte bereits sichtbar ist. Verdeckte Eltern und Kinder liefern weder Treffer noch eigene Bodenhinweise.
- Rezeptkarten verwenden 43 statt 52 GUI-Punkte pro Reihe. Pflanzennamen bleiben in Minecraft-Schriftgröße 1 und erscheinen bis zu zwei Zeilen; der volle Name steht im Tooltip. Für jede sichtbare beteiligte Art erscheint ein Bodenhinweis mit den öffentlichen Bedingungen im Tooltip.
- Das Kapitel Boden erläutert Wasserbeet, Wasserbehandlung und Knochenmehl anhand der vorhandenen Interaktionspfade. Für Säure wird keine nicht vorhandene Behandlung behauptet.

Der vorherige Commit `40cc63473` enthält bereits die direkt anwählbaren Kapitel und die Verteilung des Guides auf zwei sichtbare Seiten.

## Prüfung und Auslieferung

Die Such- und Fortschrittsregeln werden mit einem zusätzlichen JUnit-Fall auf verdeckte Identitäten und deduplizierte Rezepte geprüft. Die Übersetzungsschlüssel sind Teil des bestehenden Sprachvertrags. Eine visuelle Minecraft-Abnahme bleibt erforderlich, insbesondere für kleine GUI-Skalen und die Lesbarkeit der kompakten Karten.

Der Kandidat **0.2.27-alpha** wurde mit 293/293 Hauptmod- und 20/20 Pam-JUnit-Tests sowie beiden JAR-Builds geprüft. Der Add-on-JAR fordert exakt Hauptmod 0.2.27-alpha. Der Versions-/Hash-Guard des Testers meldet für beide JARs auf Client und Server `UPGRADE`.

Kandidaten unter `D:\local-agent\minecraft\journal-final-0.2.27-alpha-2026-12-08`:

| JAR | SHA-256 |
| --- | --- |
| `cropgenetics-0.2.27-alpha.jar` | `98ceca5eb707883a4fed2c6f5dfe857d63b3c6d41b1848e345c8812c23aad320` |
| `cropgenetics_pam-0.2.27-alpha.jar` | `30c55d08ad699172ac45fb92f40ef179edcfb96fe04f3d0121d8d03e0e09ea54` |

[Build-/Testprotokoll](test-results/journal-final-revision-2026-12-08/build.log) und [Prüfstatus](test-results/journal-final-revision-2026-12-08/verification.json). Die neue [TestGUI-Datei v1.20](test-tracker/CropGenetics-Journal-Nachtest-2026-12-08-v1.20.json) enthält nur vier offene Sichtprüfungen und keine vorausgefüllten Ergebnisse.

**Nachtrag 08.12.2026:** Client G: und dedizierter Testserver wurden nach regulärem Server-Stopp auf beide 0.2.27-alpha-JARs aktualisiert. Der Installer meldete `VERIFIED` für vier Austausche; Welt und Vorgänger-JARs sind gesichert. Unabhängige Nachlesung bestätigte je genau eine aktive JAR pro Mod und die oben genannten Hashes. Der Server startete mit `Done`; NeoForge meldet Hauptmod/Pam-Add-on 0.2.27-alpha und Ports 25565/25600 sind offen. [Installations- und Startnachweise im Tester](https://github.com/illedrabomb/AI_Minecraft_Mod_tester/tree/feat/minecraft-toolbox/docs). Der bekannte fremde Pam-Tagfehler `minecraft:rabbit_food` ist weiterhin im Log; kein Crop-Genetics-Ladefehler beobachtet.

**Visuelle Spielabnahme noch ausstehend.** Der Nutzer startet den Client neu und kann danach die vier Fälle der v1.20 ausführen. Die Rezeptkarten verwenden volle Textgröße; die gemeldete Unschärfe in anderen Journal- oder Analyzer-Texten ist damit nicht als behoben nachgewiesen.

**Nachtrag nach dem Nutzerexport:** Alle vier v1.20-Sichtprüfungen wurden auf dem dedizierten Server als PASS gemeldet. Die obige Formulierung beschreibt den Stand vor diesem Export. [Ergebnis und Screenshot](USER_PLAYTEST_V120_2026-12-08.md).
