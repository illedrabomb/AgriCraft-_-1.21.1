# Hauptmod-/Pam-Audit und Samenherkunft – 0.2.17-alpha

## Ergebnis und Umfang

Auf Nutzerwunsch Hauptmod und optionalen Pam-Adapter gegen die aktuelle
Konfiguration, behobene Regressionen und die vereinbarte Modultrennung geprüft.
Hauptmod **240/240**, Pam-Add-on **14/14** Tests erfolgreich; beide Builds grün.
Die Pam-Tests laden die tatsächlich vorhandene Crops-JAR 1.0.9 und prüfen ihre
registrierten Bean-/Agave-Items. Das ist kein durchgeführter Spielwelt-PASS.

**Korrektur der Umgebung:** Der Nutzer testet die neuen Befunde im **Singleplayer**.
Damit zählt der integrierte Server dieser Clientinstanz. Die früher zusätzlich
geprüften Dateien des dedizierten Servers erklären den Singleplayer-Befund
nicht. In der geprüften Clientinstanz sind Hauptmod 0.2.16-alpha, Pam Crops
1.0.9 und Food Core 1.0.4 vorhanden, aber keine Mod-ID `cropgenetics_pam`.
Das fehlende Add-on erklärt die fehlende Saatzuordnung von Bean und Agave in
Pflanzstäben **und** Analysator. Noch keine neuen Dateien dort installiert.

## Geprüfte Konfiguration

Gefunden und unverändert gelesen:
`G:\Curse Forge Minecraft\Instances\Playtest- Eiegne Mods\config\cropgenetics-server.toml`.

| Einstellung | Gefundener Wert | Abgleich mit Hauptmod |
| --- | --- | --- |
| rowCrossEvolution | true | Standard; gemeinsame Vererbungs-/Evolutionslogik aktiv |
| rowEvolutionMutationMultiplier | 1.0 | Standard des gemeinsamen Punktpools, keine alten unabhängigen Genwürfe |
| crossFertilityMultiplier | 1.0 | Standard der Zuchterfolgsberechnung |
| fruitChanceMultiplier | 1.0 | Standard der Melonen-/Kürbis-Fruchtprüfung |
| dropMultiplier | 1.0 | Standard; Skalierung vor der Ein-Stack-Grenze |

Abgleich gegen `CropBalanceConfig` erfolgreich. Keine Konfigurationsdatei
bearbeitet. Eine gefundene Datei allein beweist weder einen temporären
Ernte-Override noch die im Speicher tatsächlich geladenen Werte. Diese wurden
in der laufenden Singleplayer-Welt nicht per Spielkommando ausgelesen.

## Konkrete Funde und Korrekturen

| Fund | Ursache | Änderung / Nachweis |
| --- | --- | --- |
| Identische sichtbare Karottengene, aber getrennte Stacks | `original_seed` fehlt bei einem bereits genetischen Samen; Analyse kopierte ihn unverändert | `analyzedSeedCopy` ergänzt nur eine fehlende, eindeutig aus aktiver Art/Saatzuordnung bestimmbare Herkunft. Vier zusätzliche Regressionstests im Hauptmod-Gate. |
| Pam-Adapter fehlt im Singleplayer | Pam Crops ist installiert, aber seine Integration nicht | Eigene `cropgenetics_pam-0.2.17-alpha.jar` gebaut. Keine Pam-Sonderlogik in die Hauptmod verschoben. Installation/Spielnachtest noch ausstehend. |
| Pam-JUnit konnte Minecraft-Typen nicht kompilieren | Add-on-Testkonfiguration hatte keinen Minecraft-Testklassenpfad | Eigenen ModDev-Unit-Testpfad aktiviert. |
| Gson-Konflikt nach Testpfadkorrektur | Harte Testversion 2.11.0 widersprach Minecraft 2.10.1 | Testabhängigkeit verwendet die Plattformvorgabe. |
| Pam-Testloader verweigerte Start | Die reale required-Abhängigkeit Pam Crops fehlte im Testprozess | Nur über explizites lokales `-PpamJar` in den Testlauf aufgenommen; nicht in die Add-on-JAR eingebettet. |
| Add-on erlaubte beliebige alte Hauptmod-Version | Metadaten nutzten `versionRange="*"` für die benötigte Hauptmod-API | Auf die gemeinsam geprüfte Version `[0.2.17-alpha]` gebunden. Keine umgekehrte Pam-Pflicht für die Hauptmod. |

## Absprachen und bereits korrigierte Logiken

| Regel | Prüfbasis und Ergebnis im untersuchten Umfang |
| --- | --- |
| Hauptmod ohne Fremdmod-Zwang | Haupt-JAR: 16 Pflanzen, 1 Mutation; keine Pam-Adapterklassen oder Pam-Pflanzendefinitionen. Hauptmod-Gate ohne Pam erfolgreich. |
| Je Fremdmod ein eigenes Add-on | Pam und Farmer bleiben getrennte Gradle-Module/JARs im selben Git. Nur Pam wurde hier zusätzlich gebaut/getestet; kein neues Farmer-PASS. AGENTS.md präzisiert die Grenze. |
| Keine fremden Assets/Klassen einbetten | Beide JARs ohne `com/pam/`-Klassen; reale Pam-JAR nur externe Testabhängigkeit. |
| Keine Gene beim Analysieren neu würfeln | Bestehende Werte und Anzahl bleiben erhalten; Änderungen erfolgen auf einer Kopie. Herkunft wird nie überschrieben. Unbekannte/mehrdeutige Zuordnung bleibt unverändert. |
| Volle Itemidentität statt nur sichtbarer Gene | Zusätzliche Komponenten bleiben bestehen; ungleiche Eigenschaften werden nicht zum Erzwingen eines Stacks entfernt. Regression mit benanntem Samen und nichttrivialen Genen. |
| Neue Art höchstens 4, gemischte Elternart höchstens 5 oder eigener höherer Elternwert | Gemeinsame `SpeciesGeneLimits`, Hauptmod-Gate und zusätzlicher Pam-Vertragstest mit konkreten Pam-Arten. Keine getrennte Pam-Vererbung implementiert. |
| Standardkonfiguration und gemeinsamer Punktpool | `CropBalanceConfig`, `BreedingEngine` und bestehende Balance-/Genetiktests im Hauptmod-Gate; keine Parameteränderung durch das Add-on. |
| Erntefaktor / höchstens ein Stack je Produkt | Gemeinsame `CropHarvest`-/`HarvestDropScaling`-Pfade. Zusätzlicher Test mit echter Bean-/Agave-Erntezuordnung bei Faktor 0 und 64; kein Überstack oder doppelter Produkteintrag. |
| Crop-Sticks-Kaktus sicher, Vanilla-Kaktus unverändert | Gemeinsamer Crop-Sticks-Kontaktpfad bleibt auf LivingEntity und explizite Pflanzeneigenschaft beschränkt; bestehende Kaktusprüfung im Hauptmod-Gate. Keine Änderung an Vanilla-Kaktus. |
| Wiederverwendbares Papier / verlustfreie Rückwandlung | Vorhandene Core-Prüfungen weiter grün; Pam-Vertragstest kontrolliert Rückwandlung auf den tatsächlichen ursprünglichen Saatgegenstand. Keine Fremdkomponenten gelöscht. |
| Keine geheimen Spielergene in öffentlicher Pflanzenhilfe | Öffentliche Regel-/Rezeptprojektion bleibt getrennt von persönlichen Item-/Journal-Komponenten; bestehende Sync-/Disclosure-Prüfungen im Hauptmod-Gate. Keine neue Pam-Netzwerkstrecke. |
| Explizite Pflanzenregeln vor automatischer Erkennung | Test lädt die echte Bean-Definition, führt Discovery aus und bestätigt, dass sie nicht überschrieben wird. Agave wird über den allgemeinen Pam-Saat-/Produktvertrag gefunden. |
| Keine erfundenen Saat-IDs | Bean und Agave werden aus der geladenen realen Minecraft-Registry gelesen: `beanseeditem`, `agaveseeditem`. Prüfung von Modellen allein wurde nicht als Registry-Nachweis gewertet. |
| Keine stillen Erweiterungen | Stapelanalyse, direkte Buchschaltfläche und bebildertes Journal hier nicht implementiert; diese Wünsche bleiben offen. Keine neuen Zuchtrezepte erfunden. |

Die fehlende Herkunft wird **erst beim erneuten Einlegen in den Analysator**
normalisiert. Kein globaler Inventar- oder Welt-Migrationslauf. Ein tatsächlich
verschiedener Samen soll weiterhin nicht mit einem anderen zusammenpassen.

## Artefakte und Nachtests

Bereitgelegt, noch nicht installiert:
`D:\local-agent\minecraft\seed-origin-pam-0.2.17-alpha-2026-12-06`.

- `cropgenetics-0.2.17-alpha.jar`: SHA-256
  `cf2bd36310f5d953b1b453a9877a8dbae0c0ec602b343fb953bce96c4251affa`.
- `cropgenetics_pam-0.2.17-alpha.jar`: SHA-256
  `678787dfa5554cda86fab1516cf1fcc40c2b683e11f73a8559aa4a62c1d60a53`.
  Enthält 37 explizite Pflanzen, 33 vorhandene Zuchtrezepte und die begrenzte
  Erkennung weiterer registrierter Pam-Crops. Keine Trees-/HarvestCraft-1-Laufzeitintegration.

Core-Versionsguard gegenüber beiden installierten 0.2.16-JARs erfolgreich.
Zur Installation Minecraft regulär beenden; vor jeder Zieländerung Zustand,
Versionsguard und Sicherungen erneut prüfen. Singleplayer benötigt das Add-on
in der Clientinstanz. Ein späterer dedizierter Pam-Test braucht auch dort die
echte Pam-Crops-Mod und das Add-on; nur Hauptmod-Update aktiviert Pam dort nicht.

[Prüfprotokoll und Konfigurationssnapshot](test-results/core-pam-audit-0217-2026-12-06/verification.json)
· [Core-Buildlog](test-results/core-pam-audit-0217-2026-12-06/core-build.log)
· [Pam-Buildlog](test-results/core-pam-audit-0217-2026-12-06/pam-build.log)
· [Zwei verständliche Nachtests mit Befehlen, v1.10](test-tracker/CropGenetics-Herkunft-Pam-Nachtest-2026-12-06-v1.10.json).

Statisches Review einschließlich ItemStack-/Komponentenabschnitt nach
`CODE_REVIEW_NBT_GUIDELINES.md`; Komponenten-API gegen
[NeoForge 1.21.1](https://docs.neoforged.net/docs/1.21.1/items/datacomponents/) abgeglichen.
Kein vollständiger Live-/Release-PASS durch diesen begrenzten Audit.
