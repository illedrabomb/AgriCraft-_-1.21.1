# Übergabe AgriCraft – 30.11.2026

## Verifizierter Repository-Stand

- Repository: https://github.com/illedrabomb/AgriCraft-_-1.21.1
- Lokaler Checkout: `D:\guthub repositorys\AgriCraft-core-regression-2026-11-23`
- Branch: `integration/neoforge-1211-consolidation`; niemals ungefragt auf master arbeiten.
- Am 30.11.2026 abgeglichener lokaler/GitHub-HEAD vor dieser Übergabe: `f00a37316c7174b991018974b3ddb5b104b37c7d`.
- Unversioniert: `neoforge-port/Test-mods/`. Enthält lokale Zusatzmods, nicht committen oder löschen.
- Hauptprojekt: `neoforge-port/`, Minecraft 1.21.1, NeoForge 21.1.265, Java 21, Crop Genetics 0.2.14-alpha.

## Letzte abgeschlossene Arbeit

Auf Nutzerauftrag wurde die vorhandene Core-Regression 1.1 für den lokalen Minecraft-Spieltest-Agenten angereichert, zunächst ausschließlich GE-01. Grundlage war `docs/AI_PLAYTEST_AGENT.md` im Tracker-Repository `illedrabomb/Mod-Test-Tracker-Minecraft`, Branch `docs/local-ai-gameplay-playtesting`, Commit `22298c9761a0c316631f62aa7cee4885e6487764`. Auf main war diese Anleitung zum Zeitpunkt der Prüfung nicht vorhanden.

- Neue Datei: `docs/test-tracker/AgriCraft-Core-Regression-2026-11-29-v1.2.json`.
- Suite-ID: `agricraft-core-neoforge-1211-regression-20261129-v1.2`.
- Commit `f00a37316` wurde auf den Integrationsbranch gepusht.
- 85 IDs in unveränderter Reihenfolge; keine Duplikate. Die übrigen 84 Fälle sind strukturell unverändert und noch nicht für Agentenausführung angereichert.
- GE-01 enthält Voraussetzungen, benannte Gene, Blockstates, Quellen, drei zusätzliche Command-Blöcke, Beobachtungen, Sicherheitsgrenzen und MANUAL-Fälle. Insgesamt 34 Command-Blöcke.
- JSON wurde geparst, IDs und unveränderte Fälle verglichen; keine Spieltests, Builds oder JUnit für dieses Dokumentationspaket ausgeführt. Produktionscode unverändert.
- `docs/test-tracker/README.md` verweist auf v1.2. Frühere Suiten/Ergebnisexporte bleiben ihrem ursprünglichen Stand zugeordnet.

### Fachliche Grundlage GE-01

- Arten: `minecraft:wheat_plant`, `minecraft:carrot_plant`.
- Unveränderte normale Seeds: `minecraft:wheat_seeds`, `minecraft:carrot`; sie erzeugen `growth=1, gain=1, strength=1`.
- Einfache Crop Sticks auf `minecraft:farmland`, Rohlicht 9–15 bei strength=1.
- Block: `cropgenetics:crop_sticks`; nach Pflanzung `cross=false, planted=true, stage=0, fruit=false`, `species=wheat` bzw. `carrot`.
- Gebündelte Definitionen: acht Stufen, interne und sichtbare Stufe 0–7; Reife bei 7. Erfolgreiches Knochenmehl erhöht um genau eine Stufe.
- Natürliche Grundchance bei growth=1: 0.775 pro geeignetem Random-Tick bei Umgebungsfaktor 1. Keine garantierte Echtzeitdauer.
- Stage-0-Texturen: `minecraft:block/wheat_stage0`, `minecraft:block/carrots_stage0`, Geometrie `hash`.
- Commands: `/cropgenetics data summary`; optional `/cropgenetics testseed minecraft:wheat_plant 1 1 1` und entsprechende carrot-Variante. OP-Level 2; testseed benötigt einen Spieler mit freiem Inventarslot.

### Grenzen und noch notwendige Präzisierungen

- ASSISTED, kein vollständiger autonomer Runner-Vertrag: Tracker ignoriert zusätzliche automation-Metadaten.
- Tatsächlicher Lauf-Build/JAR-Hash, aktive Datapacks, Weltkopie und Fähigkeiten müssen pro Lauf erfasst werden; v1.2 kennzeichnet unbekannte Werte.
- Unanalysierte Client-Genome werden maskiert. Clientseitige 1/1/1-Werte allein beweisen keine serverseitige Genomerhaltung.
- Stage-0-Rendering erfordert Screenshotprüfung; Blockstates allein reichen nicht.
- Vor Durchführung den Knochenmehlpfad gegen parallele natürliche Random-Ticks absichern: Sonst kann eine beobachtete Stufe zusätzlich natürlich wachsen. v1.2 legt hierfür noch keine vollständig ausgearbeitete Pause-/Wiederherstellungsprozedur fest.
- Zeit-/Aktionslimits sind Agentenbudgets, keine fachlich garantierten Wachstumszeiten. Bei Unklarheit MANUAL/BLOCKED statt PASS.
- Aufräumen, Item-Entfernung und Weltänderungen benötigen konkrete Freigabe; die Metadaten erteilen diese nicht.
- Natürliche Wachstumsbeobachtung und visueller Teil dürfen durch den Knochenmehlpfad nicht stillschweigend als vollständig abgenommen gelten.

## Bisherige Testnachweise

- Auf Quellcommit `e0670fae3ee63ec0552625a8750de0d38d57ca78`: 220/220 JUnit und :test/:build erfolgreich; gezielter ST-63-Test 1/1. Bericht: `docs/test-results/core-regression-2026-11-23-st63/README.md`.
- Historischer Lauf davor: 219/220 wegen Seed-Chest-Menüindex statt Containerindex; nicht als aktueller Fehler behandeln.
- Gameplay-Bericht: `docs/test-results/gameplay-automated-2026-11-23/README.md`. UI-01, UI-09, UI-16, ER-13 sowie Jade-/Identify-Basiskompatibilität dokumentiert; ER-12 und JEI teilweise geprüft.
- Keine vollständige Gameplay-/GUI-/Multiplayer-/Beta-Abnahme. Hauptmod zuerst, Add-ons später.
- Bekannte gebaute JAR: `neoforge-port/build/libs/cropgenetics-0.2.14-alpha.jar`; historisch verifizierter SHA-256 `313fb7466b110cdf5e5c255196e387e2f4393049500705a4830b22a93f79a08e`.

## Lokale Minecraft-Instanz und Server

- CurseForge-Profil: `G:\Curse Forge Minecraft\Instances\Playtest- Eiegne Mods`.
- Die genannte AgriCraft-JAR wurde in dessen `mods` kopiert und per Hash verglichen.
- CurseForge-Profil verwendet NeoForge 21.1.267; Entwicklungsserver 21.1.265.
- Serververzeichnis: `D:\guthub repositorys\AgriCraft-core-regression-2026-11-23\neoforge-port\run\playtest-server`.
- Aktueller verwendeter Weltordner: darin `world`.
- Adresse: `localhost:25565`.
- Der Server wurde zuerst versehentlich mit neuer Survival-Welt statt der angekündigten alten isolierten Testwelt gestartet. Spätere Neustarts verwendeten dieselbe neue `world`. Die alte Belegwelt unter `work/gameplay-20261123-e0670fae/server/isolated-core-world` ist davon getrennt.
- Zusatzmods werden über `neoforge-port/test-mods` und `-PloadTestMods` geladen. AgriCraft wird aus dem Entwicklungsprojekt geladen; keine zweite AgriCraft-JAR dort hinzufügen.
- Zuletzt dokumentierte Zusatzmods: BlockUI, Domum Ornamentum 1.0.237-snapshot, Identify, Jade, JadeColonies, JEI, MezzConfig, MineColonies, MultiPiston, Structurize, TownTalk, Watering Cans und zuletzt MCPFabric 1.0.1+1.21.1.
- Letzter bestätigter Start: 29.11.2026, 21:17:30, mit MCPFabric und den übrigen Mods. Aktueller Prozessstatus am 30.11. wurde nicht geprüft.
- Startlogs: `neoforge-port/run/playtest-server-launch/`, zuletzt `server-mcpfabric.out.log` und `.err.log`.
- `illedrabomb` wurde als OP-Level 4 in ops.json eingetragen; Offline-UUID `26788561-037f-3636-92a5-3df3f70c1150`.
- Server läuft laut letzter Konfiguration mit `online-mode=false` und bindet alle Interfaces, nicht ausschließlich Loopback. Nicht als authentifizierten öffentlichen Server behandeln.
- Frühere Neustarts wurden leider per Prozessabbruch vorgenommen. Künftig regulär speichern und mit `stop` beenden; auch ein leerer Server kann noch Weltänderungen schreiben.

### Beenden und starten

Im Minecraft-Chat als Operator:

```text
/save-all flush
/stop
```

In einer echten Serverkonsole ohne führenden Slash. Nach vollständigem Ende in PowerShell:

```powershell
Set-Location 'D:\guthub repositorys\AgriCraft-core-regression-2026-11-23\neoforge-port'
$env:JAVA_HOME = 'D:\guthub repositorys\Minecraft_mods\Lena\jdk-21.0.12.1+1'
& 'G:\Android\Gradle\wrapper\dists\gradle-9.2.1-bin\2t0n5ozlw9xmuyvbp7dnzaxug\gradle-9.2.1\bin\gradle.bat' --no-daemon runServer -Pplaytest -PloadTestMods
```

Nicht den historischen Forge-Wrapper im Repository-Root verwenden. Vor Start sicherstellen, dass kein zweiter Prozess dieselbe Welt geöffnet hat.

## Tracker-Importproblem

Die Meldung „Ungültiger oder doppelter Test: TG-05“ wurde auf den alten lokalen Tracker unter `D:\guthub repositorys\mod-test-tracker` zurückgeführt: Er akzeptiert nur Command-Strings. TG-05 enthält das erste Command-Objekt; die Suite hat keine doppelte ID. Aktuellen Tracker verwenden. Der versuchte Patch scheiterte ohne Dateiänderung. In diesem Tracker-Checkout existieren fremde lokale Änderungen/Dateien; nicht überschreiben.

## Arbeitsregeln und nächster Schritt

- Kurze deutsche Fortschrittsmeldungen; Nutzer möchte keine unnötigen wiederholten Kontrollen.
- AGENTS.md und docs/AI_START_HERE.md beachten, tatsächlichen Branch-HEAD prüfen.
- Ohne konkrete Freigabe keine Gradle-/JUnit-/Minecraft-/MP-/CI-Tests oder Simulationen. Frühere Freigaben gelten für ihre jeweiligen Aufgaben.
- Testvorbereitung statisch zulässig. Ergebnisse nur mit Commit, Umgebung und Belegen zuordnen.
- Produktionswelten, Zusatzmods und bestehende Ergebnisse erhalten.
- Nächster fachlicher Schritt: GE-01-Agentenablauf insbesondere hinsichtlich natürlicher Ticks, serverseitiger Genombelege und Bildprüfung vervollständigen; danach auf Auftrag weitere Fälle anreichern. Keine Testfreigabe aus dieser Übergabe ableiten.
