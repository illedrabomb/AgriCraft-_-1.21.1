# AgriCraft NeoForge 1.21.1 – zentrale Hauptmod-Prüfliste (20.11.2026)

**Journal-Nachtest v1.20 (08.12.2026):** 4/4 Nutzer-PASS auf dem dedizierten
Server, 0 fail/open. Das Suite-Feld `Singleplayer-Testwelt` war falsch;
der Nutzer bestätigte den Servermodus. Mehrere Kinder aus Karotte + Kartoffel
sind unterschiedliche Rezepte. [Auswertung](USER_PLAYTEST_V120_2026-12-08.md).

**Journal-Revision Version 1 (08.12.2026):** Rezeptsuche, Fortschrittszähler,
kompaktere Karten, sichtbare Bodenbedingungen und Bodenhilfe im Kandidaten
0.2.27-alpha. 293/293 Hauptmod-/20/20 Pam-Tests und beide Builds grün.
Minecraft-GUI-Nachtest [v1.20](test-tracker/CropGenetics-Journal-Nachtest-2026-12-08-v1.20.json)
laut Nutzerexport bestanden. Hauptmod/Pam-Add-on 0.2.27-alpha auf Client und Testserver installiert;
dedizierter Server mit beiden Versionen gestartet.
[Revision](JOURNAL_FINAL_REVISION_2026-12-08.md).

**Journal-Kapitel und Buchspalten (08.12.2026):** Code und Übersetzungen
angepasst; 292/292 Hauptmod-JUnit-Tests bestanden. Der manuelle GUI-Nachtest
der neuen Navigation bleibt offen. Kein neuer JAR-Build/Client- oder
Serveraustausch; installiert bleibt 0.2.26-alpha.
[Umsetzung und Belege](JOURNAL_CHAPTER_NAVIGATION_2026-12-08.md).

**Nutzerexport v1.19 (08.12.2026): alle 6 Nachtests pass, 0 fail/open.**
Suite und Fingerabdruck exakt geprüft, sieben Screenshots archiviert. Umgebung
laut Export Singleplayer 0.2.26. Frühere 14 Nutzer-PASS bleiben dokumentiert.
Weitere Kommentare noch offen: Zwei-Seiten-Buchlayout, passendere Navigation,
Böden aller sichtbaren Rezeptbeteiligten, Rezeptfilter/-sortierung, kompaktere
Karten, Entdeckt/Gesamt-Zähler, Schriftklarheit und auffindbare Bodenpflegehilfe.
Die bestehende Bodenhilfe ist auf Guide-Seite 5/5, aber nicht ausreichend
auffindbar/vollständig. [Auswertung und Belege](USER_PLAYTEST_V119_2026-12-08.md).
Nur Auswertung, keine neue JAR oder automatisch erteilte 1.0-Freigabe.


**0.2.26 installiert und Server geprüft (08.12.2026):** Hauptmod/Pam-Add-on
auf Client G: und Testserver identisch aktualisiert, Vorgänger und Welt gesichert.
17 Installer-/Guard-Tests grün; Versionen/TOML/SHA unabhängig nachgelesen.
Server läuft mit beiden 0.2.26-JARs: 139 Arten, 71 Mutationen, 97 Pam-Arten,
0 Crop-Genetics-Ladefehler. Fremder Pam-rabbit_food-Tagfehler bleibt separat.
[Datei-/Startbelege im Tester](https://github.com/illedrabomb/AI_Minecraft_Mod_tester/tree/dcad9ddf13f48f3dcb6b549b57c4897550772007/docs).
Client über CurseForge starten; sechs gezielte Nachtests v1.19 durchführen.
Keine neue visuelle Spielabnahme oder 1.0-Freigabe. Frühere Angaben unten zu
nicht installierter 0.2.26 beschreiben den Stand vor diesem Deployment.


**GUI-Ebenenprüfung, Kandidat 0.2.26-alpha (08.12.2026):** Zwei Fehler behoben:
JEI-Scissor musste in Fensterkoordinaten transformiert werden; Journal-Tooltips
wurden vor späteren Elementen gezeichnet und laufen jetzt nach allen Widgets.
Analyzer-Nativfolge beibehalten, eingebettetes Buch eingeschlossen. 288/288
Hauptmod-, 20/20 Pam-Tests und beide Builds grün. Keine neue visuelle Abnahme,
**nicht installiert**; Client/Server nach Dateinachlesung weiterhin 0.2.25.
[Audit/Belege](GUI_LAYER_AUDIT_0226_2026-12-08.md) ·
[Nachtests v1.19](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-08-v1.19.json).


**Gebündelte Korrekturen 0.2.25-alpha (07.12.2026):** Journal mit Tabs, Scrollliste,
allen verdeckten Rezeptkarten, lesbaren Namen und Bodenhilfe. Responsive Analyzer-
Grafik/Pointer, gemeinsame Journal-/JEI-Bedingungstabellen, G-Marker für genetische
Saat. Gewöhnliche Erde/Acker unter Sticks höchstens wet; Becken damp/watery;
Nährstoffe/Säure bleiben erhalten. 281/281 Hauptmod, 20/20 Pam, beide Builds grün.
[Umfang/Review](V117_FIX_BUNDLE_0225_2026-12-07.md) ·
[Sechs Nachtests v1.18](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-07-v1.18.json).
14 frühere Nutzer-PASS bleiben dokumentiert. Neue Client-Spielabnahme offen;
keine 1.0-Freigabe. Installation/Serverprüfung separat im Tester-Repository prüfen.


**Nutzerexport v1.17 (07.12.2026): 14 pass, 1 fail, 2 open.**
Suite und Fingerabdruck exakt geprüft, 15 Screenshots archiviert. Nutzerbeleg
für Singleplayer 0.2.24; keine neue Agenten-Spielausführung. Die 14 bestandenen
Fälle bleiben bestanden. Offen: Journal-Allgemeinansicht unbekannter Rezepte,
Journal/Analyzer-Oberfläche und gewünschte Wasserbeet-Pflicht für watery.
JEI-Tabelle, Bodenprüfer-Erklärung und Saatkennzeichnung als Kommentare erfasst.
[Auswertung/Belege](USER_PLAYTEST_V117_2026-12-07.md). Noch keine Codekorrektur
oder neue JAR; nächstes Paket gezielt auf diese Restpunkte beschränken.


**Wasserbeete 0.2.24-alpha (07.12.2026):** Schleichen + Schaufel auf freien Acker,
Wassereimer füllen, leerer Eimer entleeren (auch durch Sticks). Profile damp/watery;
Säure/Nährstoffe bleiben beim Wasserwechsel erhalten. Bodenfamilien-Tag erweitert
Standardacker um beide Beete; strikte eigene soil_block-Regeln bleiben strikt.
272/272 Core, 20/20 Pam und beide Builds grün. Keine neue Client-Spielabnahme.
[Bedienung/Review](WATER_PADS_0224_2026-12-07.md) ·
[TestGUI v1.17](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-07-v1.17.json).
Installation/Serverstart separat im Tester-Deploymentprotokoll prüfen.
Frühere Angaben unten zu fehlenden Wasserbeeten gelten für die alten Versionen.


**0.2.23 Bodenprüfer/Itembilder:** 264/264 Hauptmod-, 20/20 Pam-Tests und
Builds grün. Reine Bodeninspektion und aktive normale Saatmodelle für Add-ons.
Keine neue Spielabnahme. [Nachweis](SOIL_PROBE_AND_SEED_MODELS_0223_2026-12-07.md)
· [v1.16](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-07-v1.16.json).

**Pam-Saatliste 0.2.22 (07.12.2026):** Kreativ-/JEI-Varianten aus aktiven
Serverdaten statt nur 42 Vanilla-Arten. 259/259 Core, 20/20 Pam; Builds grün.
Reisvariante und vorhandene Mutation im realen Katalog geprüft, kein Spiel-PASS.
[Bericht](PAM_SEED_BROWSER_FIX_0222_2026-12-07.md) ·
[v1.15](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-07-v1.15.json).

**Journal 0.2.21-alpha:** Kinderrezeptzahl für bekannte Eltern sofort sichtbar,
Partner/Kind bis zur Kindentdeckung verdeckt. Hauptmod 256/256, Pam 20/20 und
beide Builds grün. Keine Spielabnahme. [Nachweis](JOURNAL_HIDDEN_RECIPES_0221_2026-12-06.md)
· [Gemeinsame v1.14](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-06-v1.14.json).

**Pam-Zweitprüfung 0.2.20-alpha:** 20/20 Add-on-Tests und Build grün;
Suspendierungsanzeige korrigiert, Bodenanforderungen dokumentiert. Hauptmod
0.2.18 bleibt unverändert. Keine Spielabnahme. [Review](PAM_REVIEW_0220_2026-12-06.md)
· [Pam-v1.13](test-tracker/CropGenetics-Pam-Addon-Nachtest-2026-12-06-v1.13.json).

**Getrenntes Pam-Add-on 0.2.19-alpha (06.12.2026):** 19/19 Add-on-Tests und
Build grün; 97 Saat-/Erntepaare und Wachstumsbilder geprüft, Diagnose korrigiert.
Hauptmod 0.2.18 bleibt bytegleich. Keine neue Hauptmod-/Spiel-/Release-Abnahme.
[Bericht](PAM_ADDON_0219_2026-12-06.md) ·
[Pam-Nachtests v1.12](test-tracker/CropGenetics-Pam-Addon-Nachtest-2026-12-06-v1.12.json).

**Gebündelter Kandidat 0.2.18-alpha (06.12.2026):** 251/251 Hauptmod- und
14/14 Pam-Tests, beide Builds erfolgreich. Stapelanalyse, eingebettetes Buch,
Journalbilder und 42-Arten-/38-Rezepte-Vanilla-Katalog technisch geprüft.
Kein neuer Spiel-PASS, keine Installation, keine Release-Freigabe.
[Umfang und Nachweise](CORE_BUNDLE_0218_2026-12-06.md) ·
[Sechs spätere Nachtests v1.11](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-06-v1.11.json).

**0.2.17-alpha / Konfig- und Pam-Audit (06.12.2026):** Hauptmod 240/240 Tests,
separates Pam-Add-on 14/14 mit echter Crops-JAR 1.0.9; Builds erfolgreich.
Generische Ergänzung fehlender Herkunft und getrennte Add-on-Paketierung
geprüft. Nutzerumgebung ist Singleplayer, Pam-Adapter fehlt im Client.
Installation/Spielprüfung `GE-13` und `MOD-01` noch offen, keine neue Live-Abnahme.
[Audit](CORE_PAM_CONFIG_AUDIT_2026-12-06.md) · [v1.10](test-tracker/CropGenetics-Herkunft-Pam-Nachtest-2026-12-06-v1.10.json).

**Zuchtanzeigen 0.2.16-alpha (06.12.2026):** 236/236 JUnit und Build erfolgreich;
Journal-Rezept nach Kind-Entdeckung, öffentliche Server-Zuchtrezepte in JEI.
Installation/GUI-Nachprüfung offen: `UI-08-CHILD`, `UI-11-BREED` in
[v1.8](test-tracker/CropGenetics-Zuchtanzeigen-Nachtest-2026-12-06-v1.8.json).
Nutzer meldete zusätzlich erfolgreiche Zucht aus zwei 10/10/10-Eltern mit Kind
4/4/4; Arten nicht benannt, daher kein vollständiger technischer GE-12a-PASS.
[Bericht](V1_BREEDING_DISPLAY_2026-12-06.md). Karottenstapeln bleibt offen.

**Sichtbare Version 0.2.15-alpha (06.12.2026):** Versionsfeld nachgezogen; :jar erfolgreich, gegenüber 230/230-Kandidat nur Mod-TOML geändert, 156 Klassen und Spielressourcen bytegleich. Noch nicht installiert, Server wieder aktiv. [Version/Hash/Austausch](V1_BUILD_VERSION_0215_2026-12-06.md) · [Fünf GUI-Nachtests v1.6](test-tracker/AgriCraft-V1-Fix-Nachtest-2026-12-06-v1.6.json).

**V1-Erntebedienung (06.12.2026):** gewöhnliches Item in Haupt-/Nebenhand erlaubt reife Ernte; aktive Items und abgelehnte Behandlungen bleiben ohne Ersatzernte. 230/230 Coretests und :build erfolgreich, Live-Nachtest offen. [Umfang](V1_HELD_ITEM_HARVEST_2026-12-06.md) · [Fünf GUI-Nachtests v1.5](test-tracker/AgriCraft-V1-Fix-Nachtest-2026-12-06-v1.5.json). Neuer gesonderter Kandidat, alter Vier-Fix-Kandidat unverändert.

**V1-Journal und Gesamtprüfung (06.12.2026):** doppelte Hintergrund-Unschärfe entfernt, Artseiten verlinken vollständige bekannte Zuchtkombinationen. Alle 226 Core-JUnit-Tests und :build erfolgreich. [Fix/Nachweis](V1_JOURNAL_RENDER_FIX_2026-12-06.md) · [Nur vier GUI-Nachtests](test-tracker/AgriCraft-V1-Fix-Nachtest-2026-12-06-v1.4.json). Client/Server müssen dieselbe neue JAR laden; Installation und Spielnachtest noch offen.

**V1-JEI-Papierhinweis (06.12.2026):** Infoseite nun an konkrete Seed-Untertypen, Ursprungssaat und Papier gebunden. 9 gezielte Coretests und :build erfolgreich; JEI-Spielnachtest offen. [Umfang](V1_JEI_PAPER_HINT_2026-12-06.md).

**V1-Karottenanalyse (06.12.2026):** normale analysierte Saat wird im Analyzer verlustfrei zum genetischen Seed normalisiert; Food-Defaults entfallen, gleiche Seedidentitäten stapeln. Fremde Komponenten bleiben geschützt. 22 gezielte Coretests bestanden, Live-Nachtest offen. [Umfang und Nachtest](V1_ANALYZED_SEED_FIX_2026-12-06.md).

**V1-Kaktuskorrektur (06.12.2026):** Crop-Sticks-Kaktus ohne Dornen und freie-Seiten-Pflicht; Item-Entities vom optionalen Dornenschaden ausgeschlossen, Vanilla-Kaktus unverändert. 16 gezielte Core-JUnit-Tests bestanden; Live-Nachtest/Installation offen. [Umfang, Review und Nachtest](V1_CACTUS_FIX_2026-12-06.md).

**Aktueller technischer Nachweis (23.11.2026):** Nach erneuter ausdrücklicher Freigabe besteht Quellcommit `e0670fae3ee63ec0552625a8750de0d38d57ca78` den gezielten ST-63-Test (1/1) und das Hauptmod-Gate **220/220 JUnit, :test :build erfolgreich**. [Bericht, Logs und JAR-Hash](test-results/core-regression-2026-11-23-st63/README.md). Keine Quelländerung im Nachlauf. Gameplay/GUI/Kompatibilität/Multiplayer und Beta-Freigabe bleiben offen; weitere Läufe separat freigeben.

**Gameplay-Nachweis (23.11.2026):** Derselbe Quellcommit besteht die automatisierten `UI-01`-/`UI-09`-/`UI-16`-Regressionspfade, vier Melonenzyklen (`ER-13`) und die Basiskompatibilität mit Jade/Identify. Zehn Kürbiszyklen (`ER-12`) bleiben ohne statistische Abnahme partial; JEI-Start, Kategorie, Serverbeitritt und Reload sind bestätigt, die UI-11-Unterfallmatrix bleibt partial. [Vollständiger Bericht](test-results/gameplay-automated-2026-11-23/README.md). Keine Source-Fixes, kein Multiplayer-/MineColonies-/Beta-Pass.

**Offener Katalog nach dem Nachlauf:** [Core-Regression 1.1](test-tracker/AgriCraft-Core-Regression-2026-11-23-v1.1.json) enthält noch **85 Fälle (83 Core + 2 optionale Mod-Fälle), 23 Multiplayer-Fälle und 31 Kopierbefehle**. `UI-01`, `UI-09`, `UI-12`, `UI-13`, `UI-16` und `ER-13` sind wegen des oben verlinkten Pass-Nachweises entfernt; `ER-12` und `UI-11` bleiben partial/offen. Die vollständige v1.0-Ausgangsliste bleibt unverändert.

**Verbindlicher Status:** Die nachfolgenden Häkchen trennen **statische Quellprüfung** von tatsächlich **ausgeführten Tests**. Ein geschriebener JUnit-Test ist nicht bestanden. Der separat freigegebene lokale Core-Lauf vom 23.11.2026 ist im [Originalbericht](test-results/core-regression-2026-11-23/README.md) dokumentiert (219/220 JUnit, ein Fehler). Diese damalige Einzelfreigabe gilt **nicht** als erneute Freigabe für weitere Build-, JUnit-, CI-, Minecraft- oder Simulationsläufe.

**ST-63 (historischer Quellfix-Stand vor dem oben belegten erfolgreichen Nachtest):** Der am 23.11. lokal ausgeführte JUnit-Fall `SeedChestRestrictedMenuTest.wrapperDelegatesEveryPlacementToContainerRules` schlug fehl: Die anonyme `Slot`-Unterklasse verwendete in `mayPlace` versehentlich das geerbte `Slot.index` (Menüindex) statt des Container-Slotindex. `restrictPlacement` benutzt jetzt `getContainerSlot()` beim serverseitigen `canPlaceItem`-Check; die bestehende Regressionstestquelle bleibt erhalten. **Nur Quellkorrektur, danach weder Build noch JUnit noch Minecraft ausgeführt.** [Fehlerbericht](test-results/core-regression-2026-11-23/README.md) · [Übergabe für externe Chats](EXTERNAL_CHAT_HANDOFF_2026-11-23.md).

**DOC-41 (Gradle-Versionsvorlauf, Quelländerung ungetestet):** Die beiden Core-only-Starter ermitteln nach explizitem Freigabe-Flag und Java-21-Prüfung die gewählte Gradle-Version, stoppen bei weniger als 8.5 **vor** den Gradle-Tasks und schreiben `GRADLE` ins Startmanifest. Der Kurzbericht weist die Version aus und warnt vor fehlender/ungültiger/zu alter Angabe. Zwei Python-Regressionstestquellen ergänzt (zusammen elf, **nicht ausgeführt**). Die bisher belegte Gradle-9.2.1-Umgebung und der ältere 212/212-JUnit-Lauf sind **keine** Abnahme des neuen HEAD. Keine Ausführung, kein UI-/Genetik-/NBT-Eingriff. [Vorlauf-Anleitung](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md).

**DOC-40 (Build-Vorlauf und offener Beta-Umfang, nur statisch):** [Statusabgleich 23.11.](CORE_BETA_READINESS_AUDIT_2026-11-23.md) trennt geprüfte Quellimplementierung, noch offene Core-Regressionsbelege, optionale spätere Features und die historische Gradle-7.4-Root-Wrapper-Falle. Core-Test-Gate, 91 manuelle Fälle und Freigaben bleiben unverändert; **kein Gradle, JUnit, Minecraft, CI oder Simulation ausgeführt.**

**DOC-39 (Menü-/GUI-Dokuabgleich, keine Testfreigabe):** [Klassische GUI](CLASSIC_ANALYZER_GUI_PORT_2026-11-22.md) und [ursprüngliches UI-01/UI-09-Paket](ANALYZER_SLOT_AND_JOURNAL_FIX_2026-11-22.md) hinsichtlich ihrer zeitlichen Abfolge und aktuellen Menütypen präzisiert. Analyzer heute mit `CropMenus` und `ClassicSeedAnalyzerScreen`; separate Seed Chest weiter Vanilla-3x9. `UI-01`/`UI-09`/`UI-15`/`UI-16` in Regression 1.0 offen. **Kein Build, JUnit, Minecraft, CI oder Simulation ausgeführt.**

**ST-62 (Chest-Shift-Klick-Härtung, ungetestet):** Vor Weitergabe an den geerbten `ChestMenu.quickMoveStack` bzw. das kombinierte Analyzer-Menü wird ein Spieler→Storage-Shift-Klick nur begonnen, wenn der autoritative Chest- bzw. Analyzer-Container das Item zulässt. Ungültige Altstapel können weiterhin **entnommen**, aber nicht nachgefüllt werden; Standalone prüft zusätzlich das Menü auf Gültigkeit vor dem Transfer. `SeedChestRestrictedMenuTest` um eine reine Containerfilter-Prüfquelle ergänzt. Regressionsfälle `UI-01`/`UI-16` in Core-Regression 1.0 plus Altbestands-/Blockabbau-Unterfall; **kein Build, JUnit, Minecraft oder CI ausgeführt**. [Details](ANALYZER_SLOT_AND_JOURNAL_FIX_2026-11-22.md).

**DOC-38 (historische Vorbereitung der vollständigen Core-Regressionsrunde 1.0):** Die [Core-Regressionssuite 1.0](test-tracker/AgriCraft-Core-Regression-2026-11-22-v1.0.json) wurde ursprünglich mit **91 Definitionen (89 Core + 2 optionale Mod-Support-Fälle)** und **35 Chat-Kopierblöcken** vorbereitet. Dieser Eintrag beschreibt den damaligen Ausgangskatalog; für offene Folgeprüfungen gilt inzwischen die oben verlinkte, reduzierte Regression 1.1. V1.0 bleibt für Nachvollziehbarkeit und alte Exporte unverändert.

**ST-61 (Standalone Seed Chest, ungetestet):** Vanilla-`ChestMenu` filterte bisher die 27 Saatgut-Slots nicht über `SeedChestBlockEntity.canPlaceItem`; `SeedChestRestrictedMenu` überschreibt nun serverseitig `Slot.mayPlace` ohne Menütyp-/Screen-Wechsel. `SeedChestRestrictedMenuTest` prüft Slotindex/-position und Containerfilter als Testquelle, **nicht ausgeführt**. UI-01-Regressionslauf um alleinstehende Seed Chest und Klickarten erweitern; clientseitige Vorhersage bleibt Risiko. [Details](ANALYZER_SLOT_AND_JOURNAL_FIX_2026-11-22.md).

**ST-60 (klassische Analyzer-GUI, ungetestet):** Drei Genwertzeilen und Pflanzenname im originalen Analyzer-Panel sind nun lokalisiert; die JEI-Analysehilfe in DE/EN stimmt wieder mit der 64er-Stapelregel überein. `ClassicSeedAnalyzerGuiResourcesTest` prüft die Textschlüssel und Hilfeaussage als Quelltest. **Kein Build, JUnit oder Minecraft-Lauf.** Verifikation: GUI in DE/EN, Stapeln mit gleichen/verschiedenen Data Components, JEI-Anzeige im gebündelten Testgate. [GUI-Details](CLASSIC_ANALYZER_GUI_PORT_2026-11-22.md).

**Geltungsbereich:** `integration/neoforge-1211-consolidation`, Hauptmod `neoforge-port/`. Add-ons sind bewusst ausgeschlossen. Bei jeder späteren Prüfung Datum, Commit-SHA, Testumgebung, Ergebnis, Log/Beleg und ggf. Fehlerticket ergänzen. `[x]` nur mit einem konkret überprüften Ergebnis setzen; `[-]` nicht benutzen, stattdessen Fehler im Nachweis dokumentieren.

**DOC-16 (Vorbereitung, keine Testfreigabe):** Für Sonntag ist ein durch Codex selbst ausführbarer, ausdrücklich opt-in Core-only-Vorlauf **vor** dem persönlichen Minecraft-Test beschrieben: [`CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md`](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md). Ergebnisse der technischen Gates bleiben bis zu echter Ausführung offen.

**DOC-18 (Triage-Regel, keine Testfreigabe):** Codex soll gemäß [`CODEX_TEST_TRIAGE_POLICY_2026-11-22.md`](CODEX_TEST_TRIAGE_POLICY_2026-11-22.md) nur eindeutig kausale kritische P0/P1-Defekte minimal selbst beheben; alle übrigen Probleme mit Test-ID/Log an den gemeinsamen Chat zurückmelden. Weitere Builds dort abstimmen; kein Test wurde durch diese Regel gestartet.

**DOC-19 (Berichtsvorbereitung):** Nach einem später freigegebenen Lauf erstellt `neoforge-port/scripts/summarize-core-gate.py` optional eine knappe `summary.md` nur aus seit dem Startmarker geschriebenen JUnit-XML-/JAR-Artefakten. Das ist kein passender Ersatz für die vollständige Gradle-/Minecraft-Testabnahme; bis dahin keine Ergebnisse abgehakt.

**DOC-20 (Parser-Regressionen, ungetestet):** `neoforge-port/scripts/test_summarize_core_gate.py` prüft später das Ausblenden alter Reports, die Darstellung von Failures/Skipped und das Erkennen kaputter XML-Dateien. Nur Testquelle geschrieben, keine Ausführung und kein Gate-Pass.

**ST-35 (Artenbremse, ungetestet):** Weitere `SpeciesGeneLimitsTest`-Fälle zu vier gemischten Eltern, permutationsunabhängiger Genobergrenze, fehlender Aufwertung schwacher Kinder und ungültiger Elternzahl/Nullvorlage hinzugefügt. Kein JUnit-Lauf und keine BAL-01-Simulation.

**DOC-21 (Windows-Startvorbereitung):** PowerShell-Starter `neoforge-port/scripts/core-test-gate.ps1` als Alternative für den lokalen Windows-PC ergänzt. Nur Quellreview, kein PowerShell-Lauf, kein Build, keine Testfreigabe.

**ST-36 (Ernte-/Papierremainder, ungetestet):** `CropHarvestBoundTest` deckt eine Gourd-Frucht trotz hohem Gain und ausbleibende Drops unbekannter/0-%-Produkte ab; `OriginalSeedRecoveryRemainderTest` prüft leere Eingaben und Komponenten beim einzelnen benannten Papier. Nur neue Testquellen, kein JUnit-/Minecraft-Lauf.

**ST-37 (Gourd-Gain-Korrektur, ungetestet):** ST-36 enthielt eine zu strikte Einzel-Item-Annahme. Nach [Nutzerentscheidung](GOURD_GAIN_YIELD_2026-11-21.md) bleibt **eine sichtbare Frucht**, aber Kürbis erhält pro Gain-Schritt +10 Prozentpunkte auf zwei Items, Melone liefert 3–7 Scheiben plus Gain−1. `CropHarvest` und eingebaute Melonendefinition angepasst, `GourdHarvestRulesTest` und `CropHarvestBoundTest` nachgeführt. Kein Test/Build. Alte physische Gourd-Lootpfade und spätere Drop-Multiplikator-Config separat.

**ST-38 (Kürbis-Ausbau, ungetestet):** ST-37 war für hohe Gain-Werte zu eng. Kürbis liefert nun 1–4 Items nach verschachtelten Ein-Wurf-Schwellen (Gain 2: 90 % 1/10 % 2; Gain 10: 10 % 1, jeweils 30 % 2/3/4). Reine Schwellenregressionen in `GourdHarvestRulesTest` ergänzt. Kein JUnit-/Minecraft-Lauf.

**ST-39 (Kürbis-Balance, ungetestet):** Nutzer hat die [weichere Gain-Kurve](GOURD_GAIN_YIELD_2026-11-21.md) bestätigt: Gain 2 81/19 statt 90/10; Gain 10 10/35/40/15 für 1/2/3/4 Stück, kumulative Schwellen abschnittsweise interpoliert. `GourdHarvestRulesTest` aktualisiert. Keine JUnit-/Minecraft-/Simulationsausführung.

**ST-40 (Drop-Multiplikator, ungetestet):** Neue Serverconfig `harvest.dropMultiplier` (0..64; Standard 1); Ernteprodukte nach Gain und vor finalem Ein-Stack-Cap gerundet skaliert. Einheitlicher Codepfad für Rechtsklick/Abbau, Standard-/Gourd-Ernte; keine Auswirkung auf Seed-/Crop-Sticks-Restitution beabsichtigt. `HarvestDropScalingTest` und `CropHarvestBoundTest` erweitert, aber kein Build/JUnit-/Minecraft-Lauf.

**ST-41 (Teststeuerung/Tracker, ungetestet):** Admin-Befehl `/cropgenetics harvestmultiplier` ergänzt (lesend, temporär 0..64 setzen, `reset`); `HarvestDropOverride` verwaltet eine pro laufendem Server nichtpersistente Vorgabe, ohne `harvest.dropMultiplier` auf Platte zu ändern. [v6-Tracker](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v6.json) mit **83 offenen Fällen** ergänzt ER-12–15, keine Import- oder Testausführung. Dedicated Server/Restart/Berechtigung bleibt Laufzeitnachweis.

**ST-42 (Operator-Testseed-Fixtures, ungetestet):** `/cropgenetics testseed <aktive-art> <gain:1..10>` gibt dem ausführenden Operator einen nicht analysierten genetischen Samen (`Growth=1`, `Strength=1`) ins freie Inventar; Validierung gegen aktive Datapack-Arten, kein Welt-Drop bei vollem Inventar, keine Konsole/Spieler ohne Rechte. `ER-12`/`ER-13` nutzen feste Kürbis-/Melonen-Gain-Stufen; `ER-15` kontrolliert ungültige Werte, Arten und Rechte. [Bedienung](test-tracker/README.md). **Nur Quell-/Dokumentreview; keine Build-, JUnit-, Minecraft- oder CI-Ausführung.**

**ST-43 (vollständige Testgenome, ungetestet):** Der bestehende Operator-Befehl akzeptiert nun zusätzlich `testseed <aktive-art> <growth> <gain> <strength>` mit jeweils 1–10. Die Kurzform mit einer Zahl bedeutet weiter Gain (`1/<gain>/1`); zwei Zahlen sind ungültig. Beide Pfade teilen Arten-, Inventar- und Rechteprüfung und erzeugen über `CropItems.seedWithGenome` echte, nicht analysierte Samen. `ER-13`/`ER-15` im aktuellen [v6-Tracker](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v6.json) angepasst. **Statisch geprüft, Testausführung offen.**

**ST-44 (Genomzuordnung der Testbefehle, Testquellen vorbereitet):** Die Ein-Zahl-Kurzform und vollständige Dreierform erzeugen ihr `Genome` nun über zwei explizite, reine Fabrikmethoden (`TestSeedGenomes`). Neue `TestSeedGenomesTest`-JUnit-Quellfälle prüfen 1/5/10-Gain, `10/5/3`-Reihenfolge, `10/10/10`, gültige Melonenart sowie Grenzen 0/11 je Statistik. Rechte, tatsächlich aktive Datapack-Art, Inventareinfügung und Brigadier-Befehlsbaum bleiben **separat** in `ER-15` ingame zu bestätigen. **Keine JUnit-/Build-/Minecraft-Ausführung.**

**ST-45 (Standard-Erntemenge bei Faktoren unter 1, ungetestet):** **MITTEL-Fund:** `CropHarvest.products` kappte Gain-/Datapack-Rohmengen bereits vor dem Drop-Faktor auf die Stackgröße; dadurch waren kleine Multiplikatoren bei großen Rohmengen zu schwach. Der Standardpfad akkumuliert jetzt die tatsächlichen Rohmengen als überlaufsicheres `long` und kappt erst **nach** dem Skalieren (gemeinsam mit Gourd-Pfad). `HarvestDropScaling` akzeptiert `long`; `CropHarvestBoundTest` enthält 128 × 0,5 → 64 und 4096 × 0,01 → 41, `HarvestDropScalingTest` den `Long.MAX_VALUE`-Grenzfall. [Balance-Details](GOURD_GAIN_YIELD_2026-11-21.md). **Quell-/NBT-Review, keine Tests ausgeführt.**

**ST-46 (Dedicated-Server-/JEI-Boundary, rein statisch):** `CropGeneticsMod` registriert ausschließlich gemeinsame Module und `PlantConditionsSync`; Rendering- und JEI-Klassen liegen unter `client/` bzw. `compat/jei/`. Der 1.21.1-Payload-Registrar ruft Handler laut offizieller NeoForge-Doku standardmäßig auf dem Hauptthread auf; kein belegter Codefehler für einen Umbau. **Restrisiko:** tatsächlicher Client-Classloader auf Dedicated Server, JEI-Optionalität und Login-/Reload-Reihenfolge nicht ohne Lauf beweisbar. [TG-04 in v6](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v6.json) in Varianten Server ohne JEI + Client ohne/mit JEI, Log-/JAR-SHA-Nachweis und Stoppsignal aufgeteilt. **Kein Test freigegeben/ausgeführt.**

**DOC-22 (Jade-/Identify-Kompatibilität, ungetestet):** Auf Nutzerwunsch [v6-Tracker](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v6.json) um **`UI-12` Jade** und **`UI-13` Identify** auf **85 offene Fälle** ergänzt. Getrennte Clientprofile mit Hauptmod, ohne Add-ons; Overlay-Text, normale Crop-Sticks-Interaktionen und Schutz unanalysierter Genwerte getrennt prüfen. Bisherige [Identify-Lücke](MANUAL_TEST_TRACKER.md) nicht als bereits implementiert ausgeben. **Keine Modinstallation, kein Import, kein Minecraft-Test.**

**ST-47 (HUD-Kompatibilitätslücke, ungetestet):** `CropInfoOverlay` unterdrückte die eigene Art-/Wachstumsstufenanzeige pauschal bei geladenem Jade/WTHIT, obwohl im aktuellen Hauptmod keine eigene Detailprovider-Anbindung für diese Mods vorhanden ist. Die Unterdrückung wurde entfernt; die eigenständige Zeile zeigt weiter nur Art und Stufe, keine Genwerte. `UI-12`/`UI-13` auf parallele Anzeige, Überlappungen und Gen-Schutz nachgeführt. **Statischer Code-/Clientreview; keine Laufzeitprüfung.**

**ST-48 (HUD-Taste und Journal, ungetestet):** Physischer Client registriert `key.cropgenetics.toggle_overlay` über `RegisterKeyMappingsEvent` (ursprüngliche Vorgabe **H**, durch ST-49 auf **F10** geändert), schaltet den eigenen HUD-Status bei `ClientTickEvent.Post` per `consumeClick` um und ignoriert Tasten während geöffneter Menüs. Status ist nur flüchtiger Clientzustand; keine Änderung an Blockentity-/Seed-NBT, keine Fernsteuerung anderer HUD-Mods. `SeedJournalScreen` besitzt nun die vierte Anleitungsseite und DE/EN-Sprachschlüssel; `CropJournalLocalizationContractTest` angepasst, [UI-14](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v6.json) neu. **86 offene Fälle; weder JUnit noch Client-/Serverlauf ausgeführt.**

**ST-49 (HUD-Standardtaste geändert, ungetestet):** Auf Nutzerwunsch die Vorgabe für `key.cropgenetics.toggle_overlay` von **H auf F10** verschoben, um seltener eine Buchstabentaste zu belegen. Client-Umbelegung bleibt möglich. Vierte Journal-Seite DE/EN, `UI-14` und [Tester-Anleitung](test-tracker/README.md) konsistent aktualisiert. Bestehende benutzerdefinierte Tastenbelegungen werden durch die geänderte Vorgabe nicht absichtlich zurückgesetzt. **Keine Minecraft-/JUnit-Ausführung.**

**ST-50 (Journal-Tasteneditor, ungetestet):** Vierte Seite zeigt nun den **live aus `KeyMapping.getTranslatedKeyMessage()`** gelesenen Wert statt einer statischen F10-Anzeige; ein anklickbarer Knopf wartet auf die nächste Taste. `Esc` verwirft, `Delete`/`Backspace` lösen die Belegung; der tatsächliche Wechsel läuft über `Minecraft.options.setKey`, `KeyMapping.resetMapping()` und `options.save()` und soll so das Vanilla-Steuerungsprofil konsistent halten. Neue DE/EN-UI-Texte und Lokalisierungs-Testquellen, [UI-14](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v6.json) um Persistenz/Abbruch erweitert. Keine Veränderung am serverseitigen Journal-Item oder NBT. **Noch keine Build-/JUnit-/Minecraft-Ausführung.**

**ST-51 (Journal-Scancode, ungetestet):** Beim Neu-Belegen im Journal wurde ein `GLFW_KEY_UNKNOWN` bisher auch dann ignoriert, wenn ein gültiger physischer Scancode geliefert wurde. `JournalKeyInput.resolve` lässt in diesem Fall Vanilla eine SCANCODE-Bindung bilden; ohne gültigen Code wird keine Bindung übernommen. Drei JUnit-Quellfälle für normale Tasten, gültige Scancodes und ungültige Eingaben ergänzt. Für `UI-14` bei geeigneter Hardware zusätzlich eine Taste ohne Key-Symbol, Abbruch und gespeicherte Einstellung prüfen; ohne entsprechende Hardware als nicht durchführbaren Unterfall dokumentieren. **Keine Tests ausgeführt.**

**ST-52 (Ernte-Stackgrenzen, statisch):** `CropHarvest.products` begrenzt jede zusammengeführte Item-Art nach dem Multiplikator auf `min(64, item.getDefaultMaxStackSize())`. Der bestehende Codepfad wurde ohne nachgewiesenen Korrekturbedarf geprüft. Zwei weitere JUnit-Quellfälle sichern doppelte Enderperlen-Produkte bei hohem Gain/Multiplikator auf **einen 16er-Stack** ab und verhindern Phantomstacks für mehrere Produktarten bei Multiplikator 0. `ER-14` muss die tatsächlichen Erntemengen und fehlende Extrastacks später im Spiel bestätigen. **Keine Tests ausgeführt.**

**ST-53 (JEI-Regelpakete mit doppelten Arten, ungetestet):** `PlantConditionsView` weist mehrere Einträge mit identischer Pflanzen-ID nun zurück. Der echte `AgriPlantsRegistry.Snapshot` liefert eindeutige IDs; ein präpariertes oder beschädigtes Netzwerkpaket konnte vorher jedoch widersprüchliche Regeln für dieselbe Art enthalten. `PlantConditionsWire.decode` verwendet denselben Konstruktor und verweigert damit die gesamte doppelte Liste statt sie im JEI-Cache still zu übernehmen. Zwei JUnit-Quellfälle für direkte View und manipulierte Wire-Daten vorbereitet. `UI-11i` bleibt als Netzwerk-/Fehlpakettest offen; keine Minecraft-/JUnit-Ausführung.

**ST-54 (Erntemultiplikator-Bedienung, ungetestet):** `/cropgenetics harvestmultiplier` zeigt Konfigurationswert und temporäre Überschreibung nun über DE/EN-Schlüssel; Setzen und `reset` benutzen dieselbe übersetzbare Rückmeldung, wobei `reset` wieder den Konfigurationsursprung anzeigt. Operatorpflicht, Serverbindung und Nichtpersistenz bleiben unverändert. JUnit-Quellvertrag prüft vier Schlüssel und die erforderlichen Zahlenplatzhalter in beiden Sprachen. `ER-14`/`ER-15` müssen später Befehl, Berechtigungen und Neustart tatsächlich bestätigen. Kein Build oder Spieltest durchgeführt.

**ST-55 (Testseed-Meldungen, ungetestet):** `/cropgenetics testseed` meldet unbekannte Art, volles Inventar und gescheiterte Einlage nun als DE/EN-übersetzbare **Fehler** (`sendFailure`) statt grünem Erfolgstext; erfolgreiche Ausgabe nennt Art und alle drei Genwerte lokalisiert. Genom-Erzeugung, Operatorpflicht und Item-Einlage bleiben unverändert. JUnit-Sprachvertrag prüft vier Schlüssel samt Platzhalterzahl; `ER-15` bleibt für echte Spieler-/Inventar- und Negativfälle offen. **Keine Tests ausgeführt.**

**ST-56 (JEI-Regelrahmen, defensiv und ungetestet):** Der `PlantConditionsWire`-Encoder prüft sein 256-KiB-Limit nun auch unmittelbar nach dem vollständigen Schreiben einschließlich Protokollkopf. Der bisherige Check pro Pflanze bleibt erhalten; für heutige gültige Einträge ist kein abweichendes Verhalten nachgewiesen. Eine JUnit-Quellregression hält den leeren, acht Byte langen Versionsrahmen fest. **Kein Test/Build/CI/Minecraft-Lauf.**

**ST-57 (Ernte-Phantomdrop, ungetestet):** Der registrierte Item-Eintrag `minecraft:air` war im normalen `CropHarvest.products`-Pfad bislang nicht von einem realen Ernteprodukt unterscheidbar, obwohl ein daraus erzeugter `ItemStack` leer ist. Der Code überspringt AIR nun wie unbekannte Item-IDs; ein JUnit-Quellfall prüft die Kombination AIR + gültiges Weizenprodukt ohne leeren Rückgabe-Eintrag. Keine Änderung am Gain-/Multiplikator-/Gourd-Modell oder an Item-Komponenten. `ER-03`/`ER-14` bleiben für tatsächliche Erntebelege offen. **Kein JUnit, Gradle, CI, Minecraft oder Simulation ausgeführt.**

**ST-58 (JEI-Snapshot-ID-Vertrag, ungetestet):** `PlantConditionsView.Entry` überprüft nun Pflanzen- und gewöhnliche Seed-IDs auf gültige Namespaces und maximal 128 Zeichen, sowie Seed-Listen auf höchstens 64 **eindeutige** IDs. Zuvor konnten formal fehlerhafte IDs in einem manipulierten Netzwerk-Snapshot erst in der späteren JEI-Darstellung auffallen. Der Decoder verwendet denselben Konstruktor und verwirft solche Pakete als Ganzes; legitime Serverprojektionen liefern bereits sortierte, eindeutige Seed-IDs. Direkte und Wire-JUnit-Quellfälle ergänzt, älteren Encode-Grenztest auf frühere Validierung angepasst. **UI-11i und echte JEI-/Netzwerkprüfung offen; keine Tests ausgeführt.**

**ST-59 (fehlgeschlagener Stufen-Sync, ungetestet):** `CropSticksBlockEntity.syncState` setzte die gespeicherte `TotalGrowthStages`-Zahl vor dem Blockupdate. Wenn ein Schutz-Hook `setBlock` verweigert oder der tatsächliche Zustand abweicht, stellten manche Aufrufer zwar `growthStage`/Fruchtflags zurück, aber nicht die frühzeitig geänderte Gesamtstufenzahl. `syncState` restauriert jetzt seinen vorherigen Totalwert auf **allen** Rückgabepfaden mit `false`, ohne Gene, Items oder Erfolgspfade zu verändern. [GE-10/ER-09-Rollback-Fixture](SUNDAY_CORE_TEST_FIXTURES_2026-11-22.md) präzisiert die spätere Abnahme in gesicherter Weltkopie. Kein verlässlicher isolierter JUnit-Blockupdate-Harness vorhanden; **kein Build/JUnit/CI/Minecraft/Simulation ausgeführt**.

**DOC-27 (Codex-Gate-Beleglage, ungetestet):** Der Sonntags-Kurzbericht kennzeichnet fehlende/defekte JUnit-XMLs, keine oder ausschließlich übersprungene Tests, Gradle-Fehler und fehlende JARs ausdrücklich als Warnungen, selbst bei Exitcode 0. Drei zusätzliche Python-Unittest-Quellfälle vorbereitet. Das ist **keine P0/P1-Automatikentscheidung oder Testfreigabe**; Rohlogs und JAR-Zuordnung bleiben manuell zu prüfen. Siehe [Codex-Vorlauf](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md).

**DOC-28 (Core-Gate-Provenienz, ungetestet):** Der Sonntagsbericht liest zusätzlich `manifest.txt` und druckt Git-Commit, Branch, Java und Core-only-Laufumfang. Fehlende/ungültige Werte erscheinen als Belegwarnung; Windows-UTF-8-BOM wird gelesen. Zwei Python-Unittest-Quellfälle vorbereitet. Die Angaben stammen aus dem Startskript, ersetzen aber weder GitHub-HEAD-Abgleich noch SHA-256/JAR-Inspektion. [Ablauf](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md). **Keine Ausführung.**

**DOC-29 (CodeQL-CI-Fehler, Korrektur nur vorbereitet):** Auf `master` scheitert CodeQL v1 beim Initialisieren mit `Resource not accessible by integration`, bevor Analyse/Build stattfinden. Auf dem **Integrationsbranch** ist jetzt v4 mit expliziten Berechtigungen und Java-`build-mode: none` vorbereitet. Trigger weiterhin nur `master`/PR/Schedule; bis zur separaten Freigabe kein CI-Lauf, kein Merge. Einstellungen und Erfolg später kontrollieren, siehe [CodeQL-Analyse](CODEQL_WORKFLOW_DIAGNOSIS_2026-11-21.md).

**DOC-30 (F0/F1-Bauhilfe, nur Quellvorbereitung):** Ein optionales Minecraft-1.21.1-Datapack erzeugt auf ausdrücklichen Befehl sechs bewässerte Terrainflächen für Basis- und Kreuzungsaufbauten. [Sicherheits-/Bedienhinweise](SUNDAY_CORE_FIELD_DATAPACK_2026-11-22.md) verlangen eine neue Wegwerf-Testwelt mit Backup; die Funktion entfernt Blöcke im Zielbereich. Keine Crop Sticks, Eltern oder Seeds werden gesetzt; die Genetik-/Gameplay-Abnahme bleibt vollständig offen. **Datapack weder installiert noch ausgeführt.**

**DOC-31 (F2/F3-Bauhilfe, nur Quellvorbereitung):** Dieselbe optionale Funktion erweitert den Bereich um ein getrenntes bewässertes Erntefeld F2 und eine ebene, **nur farblich markierte** F3-Plattform für Analyzer/Chest-Nachbarschaft und Diagonalkontrolle. Bisherige F0/F1-Offsets unverändert; Gesamtausdehnung jetzt X+0..173, Z+0..8, Y−1..+3. Es werden **keine** Blockentities/Items/Seeds angelegt; keine Ernte-, Geräte- oder Multiplayer-Prüfung wird damit ausgeführt. [Sichere Anleitung](SUNDAY_CORE_FIELD_DATAPACK_2026-11-22.md). **Nicht installiert/ausgeführt.**

**DOC-32 (Bauhilfe in Abschnitte getrennt, ungetestet):** Der vorhandene Aufruf `build_core_fields` bleibt als Kombination erhalten, delegiert aber an `build_f0_f1` und `build_f2_f3`. Bei gleicher Ankerposition können Tester einen Abschnitt separat vorbereiten, ohne die jeweils anderen Flächen erneut zu überschreiben. **Auch Teilaufrufe überschreiben ihr Gelände**, deshalb nur neue Wegwerf-Testwelt mit Backup; keine tatsächliche Ausführung oder Minecraft-Funktionsvalidierung. [Drei Aufrufvarianten](SUNDAY_CORE_FIELD_DATAPACK_2026-11-22.md).

**DOC-33 (Sonntag-Testsuite eindeutig, kein Test):** [Testabend-Runbook](SUNDAY_CORE_TEST_RUNBOOK_2026-11-22.md) und [F0–F5-Aufbauplan](SUNDAY_CORE_TEST_FIXTURES_2026-11-22.md) nennen jetzt ausschließlich **v8 mit 86 offenen Fällen** als bevorzugte Importdatei. Frühere widersprüchliche Empfehlungen für v2–v5 wurden als Historie kenntlich gemacht. Erweiterte Fallgruppen (`ER-12`–`ER-15`, `UI-10`–`UI-14`), ZIP-mit-Bildern-Backup und `suiteId`/`suiteFingerprint`-Trennung sind in der Einstiegskette sichtbar. v1–v7 sowie bisherige Ergebnisse bleiben unverändert. **Kein Import, keine Tests, keine Freigabe.**

**DOC-34 (Codex-/Tracker-Übergabe, kein Test):** Auch [Codex-Sonntags-Vorlauf](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md), [kritisch-only-Triage](CODEX_TEST_TRIAGE_POLICY_2026-11-22.md) und die [historische Tracker-Dokumentation](MANUAL_TEST_TRACKER.md) verweisen jetzt unmissverständlich auf die **86 manuellen v8-Fälle**. Die frühere 79er-/v5-Angabe und die irreführende Überschrift „unmittelbar zu verwendende“ 30er-Datei wurden korrigiert, ohne historische Dateiinhalte zu löschen. Technisches Core-Gate und persönlicher Minecraft-Test bleiben **zwei getrennte Freigaben**. Keine Ausführung.

**DOC-35 (v8-Kopierbefehle, statisch):** Alle 33 Kopierbefehlseinträge der aktuellen v8-Suite sind mit dem im Hauptmod registrierten `testseed`-/`harvestmultiplier`-Baum und Vanilla-`/reload` abgeglichen. Keine statisch erkannte Schreibweisenabweichung; `ER-15` enthält absichtlich ungültige Zwei-Zahlen-/Grenzwerte-Befehle. [Rechte, Inventarvorbedingungen und Negativfälle](SUNDAY_V8_COMMAND_STATIC_AUDIT_2026-11-21.md) für externe Tester dokumentiert, v8-JSON unverändert. **Kein Minecraft-Lauf oder Test bestanden.**

**DOC-36 (Codex-Start-/Blocker-Matrix, kein Test):** Die bestehende [Sonntags-Vorlauf-Anleitung](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md) trennt jetzt belegte Repo-Dateien von unbestätigten Voraussetzungen: kein NeoForge-Wrapper in `neoforge-port/` (historischer Gradle-7.4-Wrapper liegt im Root), Java-/Gradle-/PC-Verfügbarkeit ungeprüft, v8-Import/Welt und Spezial-Modprofile nicht bestätigt. Fehlende Voraussetzungen müssen als Umgebung/`blocked` gemeldet werden; keine automatische Installation oder voreilige Codeänderung. Codex-Vorlauf und persönlicher Minecraft-Test benötigen **separate Freigaben**. **Nur statischer Bestandsabgleich.**

**DOC-23 (Build-Artefaktidentität, ungetestet):** `summarize-core-gate.py` listet für **frisch erzeugte** JAR-Dateien nun Größe und SHA-256 statt nur Dateinamen. Neuer vierter Python-`unittest`-Quellfall prüft Inhaltshash und dass das Original nicht verändert wird. [Codex-Vorlauf-Anleitung](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md) angepasst. Der Hash beweist weder Build-Erfolg noch Codeursprung allein; weiterhin Commit-SHA, Modliste, Log und frische Testberichte nötig. **Weder Skript noch Tests oder Build ausgeführt.**

## 1. Bereits erledigte **statische** Quell-/Dokumentprüfung (keine Laufzeittests)

- [x] ST-01: Branch und Ausgangsübergaben (Handoff, Test-Gate, Multiplayerfälle) abgeglichen; Quellstand seit `70c3ffb0` fortgeschrieben.
- [x] ST-02: Seed-Pflanzung und Original-Seed-Rückwandlung auf Verlust fremder Data Components überprüft; Schutzcode ergänzt (`4257d6a0`, `00733e03`).
- [x] ST-03: Analyzer + Seed Chest: begrenzte Lager-Slots, Blockabbau-/Menü-Gültigkeitsprüfungen im Quellcode nachvollzogen (`ddd0dd32`, `276acafe`).
- [x] ST-04: Vier direkte Eltern sowie die vorhandene 3+-Reihenregel und Eltern-Blockzustände statisch geprüft (`b4af0955`). Wahrscheinlichkeiten unverändert.
- [x] ST-05: Gourd→Standard-Datapackwechsel und veraltete interne Fruchtkennung in Reload-/Harvest-/Loot-Pfaden geprüft (`a135543f`, `02c23b24`).
- [x] ST-06: Gourd-Ernte auf echte Reife und fehlende physische Besitzerkennung abgesichert (`e437397d`, `6345716e`, `986b2b91`, Testquelle `2c8a48be`).
- [x] ST-07: Ein Stack pro unterschiedlichem Ernteprodukt in `CropHarvest.products` im Quellcode bestätigt; der bereits vorhandene JUnit-Test ist **nicht** frisch ausgeführt.
- [x] ST-08: Rückgabe des Papiers beim Original-Seed-Rezept auf Erhalt sämtlicher Data Components umgestellt (`f5b3f067`); neuer JUnit-Quelltest (`9c1d80ea`) vorbereitet, nicht ausgeführt.
- [x] ST-09: JEI-Rezeptdarstellung auf fehlende Katalysator-/Papier-Restanzeige geprüft; wiederverwendbare Papier-Anleitung (`8ca2a7cb`, `b10e002c`, `f30a7c6b`) und Lokalisierungsquelltest (`4848de59`) ergänzt. Laufzeitprüfung offen.
- [x] ST-10: Wiederhergestellter Analyzer mit bereits eingelegtem Saatgut und Journal wird periodisch auf fehlende Pflanzenentdeckung und aktuelle Mutationshinweise abgeglichen (`80cc66ed`, `08247982`). Gemeinsam genutzte, idempotente Code-Logik statisch geprüft; Save/Reload-Test offen.
- [x] ST-11: Direkte Analyzer-Rechtsklicks verwenden für Client-Belegungsprognosen die öffentlichen Anzeige-Slots statt der nur serverseitig vollständigen Inventarslots (`311fce8e`). Statische Quellprüfung; Multiplayer-Laufzeit offen.
- [x] ST-12: Zweite Crop-Sticks-Lage wird nur bei bestätigtem Blockzustand verbraucht bzw. als Item ausgegeben (`88db8915`). Statisch geprüft; abgefangene/überschriebene Blockänderungen im Spiel noch offen.
- [x] ST-13: Seed-/Analyzer-/Chest-/Journal-/Papier-Datenpfade gemäß [`SEED_DATA_INTEGRITY_STATIC_AUDIT_2026-11-20.md`](SEED_DATA_INTEGRITY_STATIC_AUDIT_2026-11-20.md) gegen Quellstand `5254fbba` geprüft. **MITTEL-Risiko:** ein direkter übergroßer `Container.setItem`-Aufruf kürzt ohne Rest-Rückgabe; reguläre Slot-/Shift-Klick-Pfade weiter ungetestet. Keine Runtime-Prüfung.
- [x] ST-14: Handpflanzung und Kreuzungsnachwuchs bei fehlgeschlagenen/überschriebenen Blockzustandswechseln statisch abgesichert; kein Item-Verbrauch bzw. kein dauerhaft verstecktes Genom ohne bestätigtes `PLANTED` (`CR-14`). Ingame-Bestätigung offen.
- [x] ST-15: Wachstum, physische/interne Fruchtbildung und Standard-/interne Fruchternte behandeln einen nicht übernommenen Blockzustand als Fehlschlag; Wachstumsstufe/Fruchtmetadaten werden im betroffenen Pfad zurückgesetzt (`CR-15`). **Nur statischer Diff-/Quellreview.**
- [x] ST-16: Stage-Remap nach Reload, veraltete interne Gourd-Frucht und physische Fruchtbereinigung behalten bei abgewiesenem Blockupdate die vorherigen Wachstums-/Besitzmetadaten; spätere Wiederholung möglich (`CR-16`). **Statisch geprüft, nicht ausgeführt.**
- [x] ST-17: `CropSticksBlock.randomTick` auf `markInternalFruit` und fehlenden Aufruf von `GourdFruits.tryPlace` im aktiven Hauptmod-Wachstumspfad abgeglichen. Neue interne Frucht gegen historische physische Besitzer-Frucht in `CR-17` getrennt; kein Code-/Spieltest.
- [x] ST-18: `CrossBreeding`, `CrossFertilityRules`, `BreedingEngine` und Standardwerte von `CropBalanceConfig` auf vier direkte Eltern, 3+-Reihe und Ein-Eltern-Klonen abgeglichen; theoretische Einzel-Tick-Wahrscheinlichkeiten in `CR-18` dokumentiert. **Statisch, ohne Simulation oder Testausführung.**
- [x] ST-19: `SpeciesGeneLimits.apply` nach Auswahl der Kindart in `CrossBreeding.attempt` statisch geprüft: neue dritte Art maximal `4/4/4`, bereits beteiligte Ergebnisart höchstens eigener Bestwert je Gen oder 5; schwächere Werte bleiben erhalten. Art- und Standortvoraussetzungen anhand des gedeckelten Genoms geprüft; Same-Species-Kreuzung und Ein-Eltern-Klon unverändert. `SpeciesGeneLimitsTest` als JUnit-Quelle ergänzt, **nicht ausgeführt**.
- [x] ST-20: `BreedingEngine` auf robustheitsgewichtete vollständige Elternvorlage, 0–4-Punkte-Tabelle, +3-Grenze je Genwert, Mehrpunktverlust und 40-%-Rückgewinnung umgestellt. `CrossBreeding` gibt Reihenmodus gesondert weiter; bestehende Config-Multiplikatoren werden auf den neuen Tabellenfaktor normalisiert. `BalancedBreedingTest` neu, `RowEvolutionInheritanceTest` aktualisiert; **nur statische Quellprüfung, kein Build/Test/Simulation**.
- [x] ST-21: Doppelten Mutationsabschlag der 3+-Reihe im BAL-01-Code statisch entfernt: Normierung des historischen Reihen-Multiplikators `0,5` gegen Reihen-Baseline `0,5` statt gegen die Zahl der Eltern, während die 2-Eltern-Punktetabelle erhalten bleibt. `BalancedBreedingTest` um volle Vierpunkte-Reihe und reduzierten konfigurierten Reihen-Faktor ergänzt. **Quellreview, keine Testausführung**.
- [x] ST-22: `CrossBreeding.attempt` zählt maximal 20 unmittelbar aufeinanderfolgende reife Reiheneltern, behält höchstens vier als Genvorlagen und erhöht nur die Reihen-Entstehungschance; `CrossFertilityRules.rowFertilityMultiplier(int)` liefert 0,5 bei 3 bzw. 1,0 bei 20 Eltern und deckelt darüber. `CrossBreedingFertilityTest` um Grenzwerte erweitert. **Statische Prüfung; keine Testausführung**.
- [x] ST-23: Die reine Reihen-Auswahl in `StraightRowParents.scan` ausgelagert; `CrossBreeding.attempt` nutzt weiterhin `eligibleParent`, sodass fehlende/ungeladene Chunks, unreife Eltern und Lücken als `null` abbrechen. Elternlisten werden vor `Collections.shuffle` ausdrücklich veränderbar kopiert. `StraightRowParentsTest` für 3/4/20 Eltern, Abbruch an Distanz 2/5, maximale Probeentfernung 20 und exakt vier genetische Vorlagen **geschrieben, nicht ausgeführt**. Keine Änderung der Entstehungswahrscheinlichkeit gegenüber ST-22.
- [x] ST-24: **HOCH-Fund** in `SpeciesGeneLimits.apply`: Bisher wurde bei vollständig gleichartigen Eltern die Artenbegrenzung pauschal übersprungen, selbst wenn eine Datapack-Artenmutation ein Kind einer **neuen** Art lieferte (`10/10/10` möglich statt maximal `4/4/4`). Bedingung auf **gleiche Elternart UND gleiche Kindart** eingeengt; Testquelle `SpeciesGeneLimitsTest` für 2/4 gleiche Eltern mit neuer Kindart und Werte unterhalb der Grenze ergänzt. **Statisch geprüft, nicht ausgeführt**.
- [x] ST-25: Artenauswahl und Fallback in `CrossBreeding.chooseChildSpecies`, `SpeciesGeneLimits.apply` und `CropConditions.canGrow/matchesChemistry` statisch gegengeprüft: Sowohl Mutation als auch Elternart-Fallback verwenden das artspezifisch gedeckelte Kindgenom für Wachstumsfähigkeit; kein weiterer belegter Codefehler. Verifikation mit sechs deterministisch vorzubereitenden Welt-/Datapack-Fällen unter `GE-12` beschrieben, **nicht ausgeführt**.
- [x] ST-26: `rowEvolutionMutationMultiplier`-Configbeschreibung an die neue BAL-01-Punktepool-/Verlustregel angepasst (alte per-Stat-±1-Erklärung entfernt); `BalancedBreedingTest` um Config-Maximum 5, ausgeschaltete Mutation und ungültige Multiplikatoren erweitert. **Statischer Review, neue Testquellen nicht ausgeführt.** Offen für Balancetest: `0` Grundpunkte bleiben auch bei hohem Config-Multiplikator `0`.
- [x] ST-27: Vor dem Testabend vorhandene `RowEvolutionInheritanceTest`-Aussage „alle drei Werte können steigen“ mit einem deterministischen **3-Punkte-Wurf und Verteilung 0/1/2** tatsächlich im Testquellcode belegt: aus `1/1/1` wird `2/2/2`, Eltern bleiben unverändert. Vorher hatte der gleichnamige Test nur `4/1/1` geprüft. **Statischer Testquellreview, nicht ausgeführt.**
- [x] ST-28: `BalancedBreedingTest` um zwei deterministische Verlust-Randfälle erweitert: Drei tatsächlich verlorene Growth-Punkte ohne Rückerstattung verschlechtern `4/4/4` zu `1/4/4`; bei einem gewünschten 3-Punkte-Verlust von Growth `3` zählen nur die zwei tatsächlich möglichen Verluste, von denen genau einer über den 40-%-Wurf nach Gain übertragen wird (`3/2/1` → `1/3/1`). Eltern bleiben unverändert. **Nur Testquellen statisch geprüft; weder JUnit noch Simulation ausgeführt.**
- [x] ST-29 / UX-01: Serverseitige Seed-Pflanzablehnung in `CropPlantingFeedback` mit **konkreten Gründen** für Kreuzlage, Belegung, veränderte/fehlende Seeds, Boden, Wasser neben Zuckerrohr, Pilz-Licht, Kaktus-Nachbarn, Standort, Saison, Chemie und Strength-toleriertes Licht ergänzt. `CropSticksBlock.useItemOn` zeigt eine Aktionsleisten-Meldung nur nach tatsächlicher Ablehnung an und erhält die bisherigen Item-/Blockzustandsregeln. DE/EN-Lokalisierungsquelltest ergänzt; **statischer Review, keine JUnit-/Minecraft-Ausführung**. `UI-10` bleibt bis Live-Nachweis **offen**.
- [x] ST-30 / UX-02-Vorprüfung: `CropConditions`, `PlantRequirements`, `CropGeneticsJeiPlugin` und vorhandene Netzwerkpfade statisch auf **tatsächlich serveraktuelle** JEI-Pflanzenbedingungen geprüft. Kein allgemeiner Pflanzenregeln-Sync vorhanden; `registerRecipes` mit bekannten Arten ist keine sichere Abbildung von Server-Datapack-Overrides. [Versionierten Netzwerk-/JEI-Lifecycle, Datenminimierung und UI-11-Abnahmefälle](JEI_LIVE_PLANT_CONDITIONS_DESIGN_2026-11-21.md) festgelegt. **Historischer Vorab-Review vor den späteren UX-02-Etappen A–C; inzwischen ist Quellcode vorhanden, aber der reale UI-11-Nachweis bleibt offen. Keine Tests in diesem Review ausgeführt.**
- [x] ST-31 / UX-01-Nachreview: Falscher Boden zeigt jetzt die **konkrete aktive `soil_block`-ID** oder den vollständigen **`#soil_tag`**, statt nur „Boden ungeeignet“. Auch bei Datapack-Tags wird kein angeblich einzig gültiger Block erfunden. `CropPlantingSoilDescriptionTest` mit Block- und Tag-Fall als Quelltest vorbereitet; **weder JUnit noch Minecraft gestartet**. Bei `UI-10` Anzeige im Test ausdrücklich auf diese tatsächliche Regel prüfen; andere Pflanzbedingungen bleiben unverändert.

## 2. Ausführung ausstehend – zunächst ausdrücklich **gesperrt**

Freigabe durch den Benutzer erforderlich, **bevor** einer der folgenden Punkte ausgeführt oder abgehakt wird.

### Technisches Gate

- [ ] TG-01: Java 21 / NeoForge 1.21.1, exakte Branch-SHA und Modliste protokollieren.
- [ ] TG-02: Hauptmod `:test` über den freigegebenen Gradle-9.2.1-Wrapper ausführen; JUnit-Fallanzahl, Fehler und Report sichern.
- [ ] TG-03: Hauptmod `:build` ausführen; JAR, Ressourcen und Mod-Metadaten prüfen.
- [ ] TG-04: Dedizierten Server und Client starten; keine Lade-/Registry-/Classloaderfehler.
- [ ] TG-05: Datapack-Reload, Welt-Save/Restart und Chunk-Unload mit unveränderten Genen durchführen.

### Genetik, Pflanzung und Wachstum

- [ ] GE-01: Weizen und Karotte als einfache 1/1/1-Saat pflanzen, Reifestufen und Reife prüfen (`STK-04/GEN-01` ausdrücklich offen).
- [ ] GE-02: Zwei, drei und vier direkte reife Eltern; steigende Kreuzungschance und Genvererbung dokumentieren.
- [ ] GE-03: Ein-Eltern-Klonen und gesonderte 3+-Geradlinigen-Regel prüfen.
- [ ] GE-04: Mutation, Samenabbau, Analyse, Replanting und Gene 1/1/1 bis 10/10/10 prüfen.
- [ ] GE-05: Elternzustände und verwaiste Ziel-Blockentities nach Save/Reload prüfen (`GEN-02`).
- [ ] GE-06: Knochenmehl, normale Random-Ticks, Nährstoffverbrauch und Bodenvoraussetzungen (`CR-01`, `CR-02`, `CR-06`, `CR-07`).
- [ ] GE-07: Hinzufügen und Entfernen der zweiten Crop-Sticks-Lage, insbesondere fehlgeschlagene bzw. von Schutz-Plugins verhinderte `setBlock`-Änderungen (`CR-13`).
- [ ] GE-08: Abgewiesene oder überschriebene Blockzustandsänderung bei Handpflanzung und Kreuzungsnachkomme ohne Seed-Verlust oder unsichtbares Genom (`CR-14`, nur kopierte Testwelt).
- [ ] GE-09: Misslungene Wachstumsschritte erhöhen weder Wachstumsstufe noch verbrauchen sie Knochenmehl oder Bodennährstoffe (`CR-15`).
- [ ] GE-10: Abgewiesenes Stage-Remap nach Reload bewahrt `GrowthStage` und `TotalGrowthStages`, späterer erfolgreicher Remap rechnet nur einmal um (`CR-16`).
- [ ] GE-11: Kreuzungschancen mit 2/3/4 direkten Eltern und gesonderter lückenloser 3-/4-/10-/20-Eltern-Reihe unter protokollierter Serverconfig und gültigen Ziel-Ticks prüfen; dabei Unreife, Lücke und nicht geladene Chunks als Abbruch sowie maximal vier tatsächliche Genvorlagen nachweisen. Baseline-Soll: 15 % bei 3er-Reihe, 30 % bei 20er-Reihe, 45 % bei 4 direkten Eltern. Einfache Stichproben nicht als empirischen Prozentbeleg ausgeben (`CR-18` historisch vor Längenbonus).
- [ ] **GE-12:** Artenmutation und Fallback mit tatsächlicher Datapack-Regel in einer **Weltkopie** prüfen: (a) passende neue Art maximal `4/4/4`, (b) `chance=0` → geeignete Elternart, (c) neue Art nach Strength-Deckel am Ziel ungeeignet, (d) neu mutierte Art trotz sämtlich gleichartiger Eltern, (e) kein geeigneter Fallback → leeres Kreuz, (f) wiederholte Fremdkreuzung ohne schrittweises Umgehen der 5er-Eigenart-Grenze. Vollständige [Testvorbereitung und Nachweise](CROSSBREEDING_SPECIES_FALLBACK_TESTS_2026-11-20.md). **Offen, nicht ausgeführt.**

### Nachgelagerte Gameplay-Balance (bewusst offen)

- [ ] **BAL-01:** Vier `1/1/1`-Eltern mit Beste-Kinder-Auslese sollen `10/10/10` statistisch in **höchstens 70 Kindern** erreichen. **Im Quellcode** wird jetzt eine vollständige Elternvorlage direkt nach Robustheit gewichtet gewählt. Danach **0–4 Mutationspunkte** zufällig verteilen, höchstens **+3 pro Wert** (Überlauf verfällt). Negative Mutationen dürfen **mehr als 1 Punkt** kosten; je tatsächlich verlorenem Punkt **40 % Chance auf einen positiven Poolpunkt**, sonst endgültig verloren. **Hohe Robustheit senkt die Verlustchance**, und weniger Eltern sollen länger bis `10/10/10` benötigen. [Konkrete Verteilung, **direkte Robustheitsgewichtung statt Quadrat**, keine doppelte Nullpunkt-Chance, +3 pro Wert **relativ zur gewählten Elternvorlage** sowie Auswahlstrategie als **erste Quellimplementierung mit offenem Balancetest** dokumentiert](BAL01_GENETICS_PROPOSAL_2026-11-20.md); Parameter sind erste Balancewerte; spätere Nachjustierung abhängig von Testfreigabe und Ergebnissen. [Vollständige Aufgabenbeschreibung](CLASSIC_THREE_STAT_GENETICS_2026-11-18.md) unter BAL-01. **Implementiert und JUnit-Quellfälle ergänzt, aber nicht gebaut, simuliert oder getestet; 70-Kinder-Ziel nicht belegt.**
- [ ] **BAL-02 (Arten-Deckel + robustheitsgewichtete Vorlage implementiert; Test offen):** **Robustheitsgewichtete vollständige Elternvorlage** mit direktem Strength-Gewicht (`1/1/3` häufiger als `2/2/1`, `3/2/1`, `4/1/1`) ersetzt im Quellcode die alte unabhängige Genwert-Vererbung. **Artübergreifende Obergrenze nach Spielerwunsch ist im Code umgesetzt:** Pro Genwert maximal **5**, außer ein **Elternteil derselben Ergebnisart** besitzt bereits einen höheren Wert; wiederholte Kreuzung einer Kartoffel `5/5/5` mit einer perfekten Karotte darf sie nicht weiter verbessern. Eine neu mutierte **dritte Art** erhält unabhängig von Elternwerten höchstens **4/4/4 (festgelegt)**; durch negative Mutationen/Punkteverschiebungen können ihre Werte **niedriger** sein. Deckel **nach der derzeitigen Vererbung/Mutation**, Überlauf verfällt; neue Mutationspunkt- und Verlustlogik aus BAL-01 ist im Code, aber noch nicht ausgeführt/verifiziert. Normale same-species-Zucht und Ein-Eltern-Klon nicht pauschal deckeln. Die frühere **+5/6er-Regel ist überholt**. [Beispiele und Testmatrix](CLASSIC_THREE_STAT_GENETICS_2026-11-18.md) unter BAL-02. **Artenbegrenzung statisch geprüft, neue JUnit-Testfälle geschrieben, nicht ausgeführt; Laufzeit-/Balanceabnahme offen.**

### Ernte, Frucht und Item-Datensicherheit

- [ ] ER-01: Normales Rechtsklick-Ernten nur mit leeren Händen; keine Doppelernte, Regrowth unter Reife (`CR-03`).
- [ ] ER-02: Crop-Sticks-Abbau: genau ein genetischer Seed mit unverändertem Genom plus zulässige reife Produkte.
- [ ] ER-03: Maximal ein Stack je tatsächlich unterschiedlichem Produkt, auch bei hohem Gain und mehrfachen Datapack-Einträgen.
- [ ] ER-04: Kürbis/Melone – interne Frucht, zweiter Zyklus und kein Früchtestapel (`CR-04`, `PT-02`).
- [ ] ER-05: Wechsel GOURD→STANDARD mit bereits fertiger interner Frucht, unmittelbar danach Rechtsklick und Blockabbau (`HG-01`).
- [ ] ER-06: Gespeicherte interne Frucht mit nicht reifem Stamm darf weder per Rechtsklick noch beim Blockabbau Produkte ausgeben (`HG-02`, nur in kopierter Testwelt mit gezieltem Datapack-/NBT-Teststand).
- [ ] ER-07: Seeds mit externen Komponenten, OriginalSeed-Provenienz und geschützte Rückwandlung (`CR-08` bis `CR-11`).
- [ ] ER-08: **Ein Blatt** Papier bleibt nach einmaligem und wiederholtem Crafting im Gitter; Papierstapel behalten ihre genaue Menge und Komponenten; Shift-Klick erzeugt keine Duplikate oder Verluste (`CR-12`).
- [ ] ER-09: Misslungene Standard-/interne Gourd-Ernte erzeugt keine Produkte und lässt Frucht-/Altersdaten für einen später legitimen Versuch erhalten (`CR-15`).
- [ ] ER-10: Nach Datapack-Wechsel bzw. Entfernen physischer Frucht keine teilweise gelöschte interne Frucht-/Besitzkennung bei fehlgeschlagenem Update (`CR-16`).
- [ ] ER-11: Frisches internes Kürbis-/Melonenwachstum gegen historisch gespeicherte physische Nachbarfrucht abgrenzen; Altwelt ohne geeigneten Save als blockiert führen (`CR-17`).

### Analyzer, Chest, Journal, Client und Multiplayer

- [ ] UI-01: Analyzer/Chest-Slots, Shift-Klick von 64 Seeds, Journal und Inventargrenzen (`MP-01` bis `MP-17`).
- [ ] UI-02: Gleichzeitige Spieler, Entfernen von Analyzer/Chest während Klicks (`MP-08`, `MP-09`, `MP-17`, `MP-21`).
- [ ] UI-03: Seed-/Journal-Komponenten vor Zuschauern geschützt; Save/Reload leerer Slots (`MP-18`, `MP-19`).
- [ ] UI-04: Journal-Mutationen nach `/reload` ohne Buch-Neueinlage (`MP-20`).
- [ ] UI-05: Tooltip, verdeckte/analysierte Gene, Seed-Stapel, JEI, HUD und Stage-0-Visuals.
- [ ] UI-07: JEI zeigt die ausdrückliche Erklärung „Papier ist wiederverwendbar“ für genetische Seeds in Deutsch und Englisch; die vereinfachte Rezeptvorschau wird nicht als tatsächlich papierverbrauchend missverstanden.
- [ ] UI-06: Dedizierter Server und zwei Spieler: gespeicherte Gene, Slot-Sync und Mod-Entfernung ohne Datenverlust.
- [ ] UI-08: Bereits eingelegtes analysiertes Saatgut trägt nach Save/Reload fehlende Arten im Journal nach, ohne Entdeckungen oder Gene zu löschen (`MP-22`).
- [ ] UI-09: Belegter/leergeräumter Analyzer sagt direkte Seed- und Journal-Einlage auf Client/Server übereinstimmend voraus (`MP-23`).
- [ ] **UI-10 / UX-01 (Quellcode implementiert, Laufzeit offen):** Bei verweigerter Seed-Pflanzung auf Crop Sticks liefert der Server dem handelnden Spieler eine lokalisierte, konkrete Aktionsleisten-Meldung (z. B. falscher Boden, fehlendes Wasser bei Zuckerrohr, Licht, belegter Stick oder noch vorhandene Kreuzlage). Keine Gene preisgeben, keine Itemänderung. [Technische Vorgaben und Fallmatrix](LAST_PLAYTEST_REVIEW_AND_SEED_CONDITIONS_2026-11-21.md). Noch kein JUnit-/Minecraft-Test.
- [ ] **UI-11 / UX-02 (Quellimplementierung A–C vorhanden, Laufzeit offen):** JEI erklärt pro tatsächlich unterstützter Pflanzenart Boden, Licht, artspezifische Wasser-/Nachbarregeln und weitere Datapack-Bedingungen; serverautoritatives Anforderungsprofil darf auf dem Client nicht durch veraltete Standardangaben ersetzt werden. JEI bleibt optional. [Spezifikation](LAST_PLAYTEST_REVIEW_AND_SEED_CONDITIONS_2026-11-21.md). Die spätere Serverprojektion, Netzwerk-Synchronisierung und JEI-Info-Kategorie sind als Quellcode vorhanden; Build, JUnit und Spieltest des aktuellen HEAD sind noch offen.
  - **Etappe A, statischer Quellstand 21.11.:** `PlantConditionsView` liefert eine begrenzte, unveränderliche Serverprojektion; `PlantConditionsViewTest` ist vorbereitet, nicht ausgeführt. Netzwerk, JEI und UI-11-Abnahme weiter offen. [Technische Abgrenzung](JEI_LIVE_PLANT_CONDITIONS_DESIGN_2026-11-21.md).
  - **Etappe B, statischer Quellstand 21.11.:** Versionierter 256-KiB-Payload, Server-Sync bei Login/Datapack-Reload, Client-Clearing bei Logout/Fehler und `PlantConditionsWireTest` als Testquelle ergänzt. **Nicht ausgeführt**; JEI-Darstellung und vollständige UI-11-Abnahme weiterhin offen.
  - **Etappe C, statischer Quellstand 21.11.:** JEI-Laufzeit-Infoseiten mit DE/EN-Standortregeln, aktiven Seed-Links und Statusseite ergänzt; `PlantConditionsLocalizationContractTest` geschrieben, **nicht ausgeführt**. `@NonExtendable`-Informationsrezept, wiederholte Reloads und JEI ohne Server müssen im echten 19.x-Lauf gesondert geprüft werden. UI-11 bleibt **nicht bestanden**.
  - **Testvorbereitung v5, DOC-15:** `UI-11` und `UI-11a`–`UI-11i` als zehn offene Tracker-Einträge mit aktiven Datapacks, Reload, Serverwechsel, JEI-Optionalität und Fail-closed-Harness vorbereitet. [Abdeckungsreview](SUNDAY_CORE_V5_COVERAGE_AUDIT_2026-11-21.md). **Keine Laufzeitbelege.**
  - **ST-32 / JEI-Nachreview:** `@NonExtendable`-Implementierung durch eigene offizielle JEI-Rezeptkategorie ersetzt; `title` in DE/EN-Quelltest ergänzt. Reload-Cachewachstum und dedizierter Server bleiben mittlere offene Risiken, **nicht getestet**. [Fundmatrix](JEI_LIVE_PLANT_CONDITIONS_DESIGN_2026-11-21.md).
  - **ST-33 / Lifecycle-Härtung:** JEI-Rezeptvarianten auf höchstens 4096 je Runtime begrenzt, vorhandene Signaturen wiederverwendet, weitere Varianten mit lokalisiertem Warnstatus statt falschen Seed-Links verworfen. Anzeige beschreibt ausdrücklich den **zuletzt empfangenen** Snapshot, nicht einen im `/reload` entstehenden Stand. Quell-/Sprachprüfung nur statisch; `UI-11c/e/h` sowie Cache-Limit-Ausnahme **nicht ausgeführt**.
  - **ST-34 / Pre-Gate-Review:** Bereits geöffnete JEI-Seite wird gegen die vollständige aktive Pflanzen-/Seed-Signatur geprüft und zeigt bei ungültiger Zuordnung eine DE/EN-Warnung. Registrierung, Netzwerkgrenzen, optionale JEI-Ladung und Datenintegrität in [statischem Pre-Gate-Bericht](CORE_PRE_GATE_STATIC_REVIEW_2026-11-21.md) bewertet. **Keine technische Testfreigabe oder Laufzeitbestätigung.**

## 3. Dokumentation und Abschluss

- [x] DOC-01: Test-Gate dokumentiert: [`MAIN_MOD_TEST_GATE_2026-11-19.md`](MAIN_MOD_TEST_GATE_2026-11-19.md).
- [x] DOC-02: Detailfälle dokumentiert: [`MULTIPLAYER_INVENTORY_TEST_CASES_2026-11-19.md`](MULTIPLAYER_INVENTORY_TEST_CASES_2026-11-19.md).
- [x] DOC-03: Chat-/AI-Übergabe dokumentiert: [`INTEGRATION_COMPATIBILITY_HANDOFF_2026-11-19.md`](INTEGRATION_COMPATIBILITY_HANDOFF_2026-11-19.md).
- [x] DOC-06: Mobil lesbarer, nach Fall-IDs gegliederter Ablauf für den gemeinsam geplanten **Sonntagabend** vorbereitet: [`SUNDAY_CORE_TEST_RUNBOOK_2026-11-22.md`](SUNDAY_CORE_TEST_RUNBOOK_2026-11-22.md). **Nur Dokumentation; kein Test gestartet oder bestanden.**
- [x] DOC-07: Ausführliches [Hauptmod-Testgate](MAIN_MOD_TEST_GATE_2026-11-19.md) auf aktuelle Reihen-Entstehungschancen von 15 % (3 Eltern) bis 30 % (20 Eltern) berichtigt; [Sonntag-Ablauf](SUNDAY_CORE_TEST_RUNBOOK_2026-11-22.md) unterscheidet Basistest, GE-12-Weltkopie und statistische BAL-01-Abnahme. **Dokumentationsabgleich, nicht ausgeführt.**
- [x] DOC-08: Eigenständige, [Tracker-kompatible Testsuite Etappe 1](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v1.json) mit **16 offenen Hauptmod-Fällen** und neuer `suiteId` angelegt. Alte 30er-Suite/Ergebnisse bleiben separat; kein Test gestartet und kein Browser-Import behauptet. Vor Import vorhandene Ergebnisse exportieren, spätere inhaltliche Erweiterungen versionieren.
- [x] DOC-09: [Versionierte Webtool-Testsuite v2](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v2.json) mit **51 Core-Testfällen** einschließlich aller 23 Multiplayer-Szenarien und [eigenständiger Anleitung für externe Tester](test-tracker/README.md) vorbereitet; individuelle Schritte, erwartete Resultate und Belegpflicht. **Statisch auf JSON-Schema und eindeutige IDs geprüft, noch nicht importiert/ausgeführt.** Verbleibende Spezialfälle in weiterer Suite-Version vorbereiten.
- [x] DOC-10: [Webtool-Testsuite v3](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v3.json) umfasst **68 deutschsprachige Hauptmod-Fälle**: vollständige TG-/GE-/ER-/UI-/MP-IDs, sechs eigene Artenmutations-Unterfälle und zwei BAL-Abnahmen. Multiplayer-Szenarien für externe Tester übersetzt; [Import-/Durchführungsanleitung](test-tracker/README.md) fortgeführt. **Nur JSON-/ID-Prüfung, keine Testausführung und kein bestätigter Browserimport.** Alte Suite-Versionen und Ergebnisse getrennt lassen.
- [x] DOC-11: [Letzten dokumentierten Playtest 18.11. (27 Fälle: 25 pass, 1 fail, 1 blocked)](LAST_PLAYTEST_REVIEW_AND_SEED_CONDITIONS_2026-11-21.md) mit konkreten historischen Problembereichen und heutigem Quellcode **statisch** abgeglichen; Originalexport mit Einzelkommentaren **nicht im Repo vorhanden**, vollständige 27-Fälle-Abnahme daher **offen**. UI-10/UI-11 als neue, **noch nicht implementierte** Aufgaben ergänzt. Für eine künftige v4-Webtool-Suite eigene `suiteId` verwenden.
- [x] DOC-12: Neue [Webtool-Suite v4 mit 69 offenen Fällen](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v4.json) und eigener `suiteId` vorbereitet; `UI-10` beschreibt abgewiesene Pflanzungen/keinen Itemverbrauch in DE/EN. v3 bleibt unverändert. **Nur JSON-Struktur/IDs geprüft, kein Browserimport oder Testlauf.**
- [x] DOC-13: [Machbarkeits-/Sicherheitsreview für dynamische JEI-Bedingungen](JEI_LIVE_PLANT_CONDITIONS_DESIGN_2026-11-21.md) mit Event-Sync, Cache-Bereinigung, geänderten Datapacks und mehrsprachigen Prüfbelegen dokumentiert; für `UI-11` **noch keine Implementierung, kein Browser-/Spieltest**.
- [x] DOC-14: [Testwelt-Fixtures F0–F5 für externe Tester](SUNDAY_CORE_TEST_FIXTURES_2026-11-22.md) mit reifen 2/3/4-Direkteltern, separater 3/4/10/20-Reihe, Standardfrüchten, Papier-Crafting, Analyzer/Chest, Zwei-Spieler-Synchronisierung und streng isolierten Sonderwelten vorbereitet. [Sonntag-Ablauf](SUNDAY_CORE_TEST_RUNBOOK_2026-11-22.md) und [Tracker-Anleitung](test-tracker/README.md) verlinken den Aufbau. **Reiner Dokumentationsreview, keine Testwelt erstellt und kein Test ausgeführt.**
- [x] DOC-15: [Versionierte Core-Testsuite v5](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v5.json) mit **79 offenen Fällen** einschließlich `UI-11` plus neun unabhängigen JEI-Unterfällen und [statischem Abdeckungsreview](SUNDAY_CORE_V5_COVERAGE_AUDIT_2026-11-21.md) vorbereitet. Alle 69 Fälle aus v4 inhaltlich unverändert übernommen; v4 bleibt erhalten. **Nur JSON-/ID-/Dokumentabgleich, keine Ausführung oder Browserimport.**
- [ ] DOC-04: Jede ausgeführte Prüfung mit Commit, Ergebnis und Nachweis ergänzen; Fehler separat als offen markieren.
- [ ] DOC-05: Gemeinsamen Hauptmod-Test vollständig abnehmen; **erst danach** eigene Add-on-Testgates freigeben.

**Nächste Aktion:** weitere Hauptmod-Quellarbeit ohne Testausführung. Nach ausdrücklicher Freigabe mit TG-01 beginnen und diese Datei schrittweise fortführen.

## Lokaler Core-Vorlauf 22.11.2026

- Nutzerfreigabe für lokalen Core-only-Test erteilt. Ausgang: `7288dbc7bd8e83585de2ac7094f1f03203e30c35`, Windows 11, Temurin 21.0.12.1+1, Gradle 9.2.1.
- Erster Lauf `:test :build`: Exitcode 1, `compileJava` scheitert an fehlender schließender Klammer im `testseed`-Befehlszweig von `CropDataCommand.register`. Kein JUnit ausgeführt, kein JAR erzeugt. P1-Buildblocker, kein nachgewiesener Spieldefekt.
- Minimale Korrektur: `testseed`-Zweig vor dem Geschwisterzweig `harvestmultiplier` schließen. Statisch geprüft: nur eine Klammer, keine Rechte-/Genetik-/NBT-/Inventaränderung. Kein zusätzlicher Testquellfall nötig; Java-Kompilierung prüft die Syntax.
- Rohbeleg: `neoforge-port/build/core-gate-reports/20261122T165129Z-7288dbc7bd8e83585de2ac7094f1f03203e30c35/`. Einmaliger Folgelauf vorgesehen; Ergebnis noch offen. Minecraft-/MP-Abnahme unverändert offen.

- Folgelauf auf `cbe6f23a18e71bde5fdfedd8c53fa2f3395aeea7`: Exitcode 1, gleicher Syntaxfehler; erste Korrektur unvollständig. Zweite fehlende Klammer am Ende von `register` nun ebenfalls ergänzt. Statische Klammerzählung des Registrierungs-Ausdrucks ausgeglichen. Keine weitere Ausführung gemäß Ein-Folgelauf-Grenze. Kein JUnit und kein JAR nachgewiesen. Zweiter Rohbeleg: `build/core-gate-reports/20261122T165251Z-cbe6f23a18e71bde5fdfedd8c53fa2f3395aeea7/`. Erneuter Core-Lauf benötigt neue Freigabe; beide Klammerkorrekturen noch nicht durch erfolgreiche Kompilierung bestätigt.

## Erneuter freigegebener Core-Lauf 22.11.2026

- Ausgang `6862a993c0778171f1539147c97472ac6534ed60`, Java 21.0.12.1+1, Gradle 9.2.1. Klammerfehler nicht mehr gemeldet; `compileJava` scheitert an vier weiteren Fehlern. JUnit nicht erreicht, kein JAR. Beleg: `build/core-gate-reports/20261122T165839Z-6862a993c0778171f1539147c97472ac6534ed60/`.
- P1-Minimalfixes: `Reader`-/`JsonParser`-Imports im Reloadlistener; expliziter Stream-map-Typparameter für JEI-Wildcardliste; öffentlicher `ChestMenu(GENERIC_9x1, id, inventory, analyzer, 1)` statt nicht existierender Drei-Argument-Factory. Signatur im vorhandenen NeoForge/Minecraft-1.21.1-Quell-JAR geprüft; Analyzer hat neun Slots, Container und Standard-Menütyp bleiben erhalten. Keine ItemStack-/NBT-/Paketänderung. Statischer Diff geprüft, kein neuer Implementierung spiegelnder Test. Einmaliger Folgelauf noch offen. Zwei Deprecation-Warnungen in CropGeneticsClient als P3 unverändert.

- Folgelauf `077d70f70334b87acd3aaaaa0ec4ade854779ca2`: Hauptquellen kompiliert und JAR erzeugt, `compileTestJava` scheitert mit 100 ausgegebenen Fehlern zu fehlenden Minecraft/LWJGL/Serialization-Klassen. JUnit nicht ausgeführt; Gate Exitcode 1. Verdacht: fehlende Einbindung dieser Abhängigkeiten für die Test-SourceSet in `neoforge-port/build.gradle`, keine finale Ursachenbestätigung. Kein weiterer Lauf oder Testkonfigurations-Fix. JAR 385545 Bytes, SHA-256 `9e272b6c9ddf97d8a96dbee64ec27b595caea704bef68c79760f0ad0e41da27a`; kein erfolgreicher Gate-/Spielnachweis. Beide neuen Rohprotokolle unter `docs/test-results/core-gate-2026-11-22/`. Lokaler Zwischencommit 077d70f7 wird durch gemeinsamen Veröffentlichungscommit mit identischem Quellstand ersetzt.

## Zwei freigegebene Revisionen (22.11.2026)

Revision 1: sämtliche vorher ausgegebenen fehlenden Minecraft-/LWJGL-/Serialization-Symbole gemeinsam eingegrenzt: ModDev-JUnit-Unterstützung war nicht aktiviert. `neoForge.unitTest.enable()` plus `testedMod` nach offizieller ModDevGradle-JUnit-Anleitung ergänzt (https://github.com/neoforged/ModDevGradle#unit-testing-with-junit). Keine einzelnen Tests ausgeschlossen oder Assertions geändert. Nutzer erlaubt zwei gebündelte Korrektur-/Testdurchläufe. Ausführung noch offen.

Revision 1 auf `53ec07cdef11ffa11754648a37efe9b9e7bbe2cc`: Gradle-Konfiguration scheitert, da JUnit-Aktivierung vor NeoForge-Version stand. Eigener Konfigurationsfehler, keine Testausführung. Revision 2: Aktivierung nach Versions- und Mod-Deklaration verschoben; beide Voraussetzungen statisch geprüft. Zweiter freigegebener Lauf noch offen.

Revision 2 auf `c9a5bf9cf19abf31c1e746241d2ebd4a98249d20`: Gradle-Konfiguration erfolgreich; `compileTestJava` scheitert nun bei Abhängigkeitsauflösung. Explizites Test-Gson 2.11.0 kollidiert mit Minecraft 1.21.1 `strictly 2.10.1`; drei weitere Fehler laut Gradle mit identischer Ursache. Abweichende Test-Versionsvorgabe anschließend entfernt, sodass die Minecraft-Vorgabe gilt. Diese Endkorrektur nur statisch geprüft, nicht ausgeführt. Beide freigegebenen Läufe ausgeschöpft. Kein JUnit ausgeführt, kein frisches JAR. Alte JARs sind keine neuen Nachweise. Beide neuen vollständigen Belege in `docs/test-results/core-gate-2026-11-22/`; lokale Zwischencommits 53ec07cd/c9a5bf9c werden nicht einzeln veröffentlicht.

## Freigegebener Lauf ohne Codeänderungen

Ausgangspunkt `e670f19c03739cc2927ed47f5ac34c58eac3bbdf`, Windows, Java 21.0.12.1+1, Gradle 9.2.1. `:test :build` endet mit Exitcode 1: 212 Tests, 210 erfolgreich, 2 fehlgeschlagen, 0 übersprungen. Testkompilierung erfolgreich; `:build` nicht abgeschlossen, JAR nur UP-TO-DATE (kein frisches Artefakt).

Beide Fehler: `GeneticSeedStackingTest.defaultGeneticSeedIsAlwaysUnstackable` und `SeedInventoryStackLimitsTest.geneticSeedIsLimitedToOneEvenInChestWithSixtyFourCapacity`, jeweils Zeile 13. Test erzeugt `new GeneticSeedItem(new Item.Properties())` nach Registry-Freeze; `MappedRegistry.createIntrusiveHolder` wirft `IllegalStateException: Registry is already frozen`. Belegt ist ein Testaufbauproblem, kein nachgewiesener Gameplay-Stackfehler. Vorschlag für gemeinsame Korrektur: bereits registriertes genetisches Seed-Item verwenden statt nachträglicher Item-Erzeugung; hier nicht umgesetzt.

Keine Code-/Testquelländerung, keine Reparatur, kein weiterer Testlauf. Vollständige Gate-Logs, JUnit-XML und HTML-Berichte im Laufordner `20261122T170927Z-e670f19c03739cc2927ed47f5ac34c58eac3bbdf/`. Minecraft-Abnahme weiterhin offen.

## Erfolgreicher Core-Lauf nach Testfixture-Update

22.11.2026, geprüfter Commit `5ec9c3c7c497d3198402e28809dfd13d2e5f9d1c`, Java 21.0.12.1+1, Gradle 9.2.1, Windows 11. Nutzerfreigabe für GitHub-Sync und erneuten Core-Lauf. Fast-forward synchronisiert, keine lokale Code-/Teständerung.

`:test :build`: **BUILD SUCCESSFUL**, Exitcode 0, 212 Tests ausgeführt, 212 erfolgreich, 0 Failures, 0 Errors, 0 Skipped. Testtask tatsächlich ausgeführt. Beide früheren Registry-Freeze-Testfehler treten nicht mehr auf.

JAR-Task UP-TO-DATE: vorhandenes `cropgenetics-0.2.14-alpha.jar` wiederverwendet, **kein frisch erzeugtes JAR** in diesem Lauf. 385545 Bytes, SHA-256 `9e272b6c9ddf97d8a96dbee64ec27b595caea704bef68c79760f0ad0e41da27a`. Hauptquellen gegenüber Erzeugungsstand `077d70f7` unverändert (Git-Diff geprüft); JAR-Metadaten cropgenetics 0.2.14-alpha / Minecraft 1.21.1 / NeoForge ab 21.1.265 geprüft, keine Pam-/Farmer-/MineColonies-Namespace-Einträge gefunden. Der automatische Parser warnt wegen fehlendem frischen JAR; dies ist vom erfolgreichen Task-/JUnit-Ergebnis zu unterscheiden.

Vollständige Logs und JUnit-/HTML-Berichte im Ordner `20261122T171632Z-5ec9c3c7c497d3198402e28809dfd13d2e5f9d1c/`. Keine Minecraft-/Multiplayer-/Addon-Abnahme; 86 manuelle v8-Fälle bleiben separat offen.

## Automatisierter Core-Spieltest 22.11.2026

Core-Dev-Server und einzelner MCPFabric-Client auf a2fe5625 gestartet, Gameplay-Teilprüfungen und regulärer Persistenzneustart dokumentiert. Keine Codeänderung. Sechs v8-Fälle pass; keine vollständige Abnahme. UI-09 Journal-Direkteinlage unklar (P2-Verdacht, kein Modbugbeweis). Alle 86 Statuswerte und Logs/Screenshots im [Spieltestbericht](test-results/gameplay-core-2026-11-22/README.md). Historischer 212/212-JUnit-Nachweis separat.

## Core-Live-Etappe 2 am 22.11.2026

Auf Dokumentationscommit 4b2e78db, unveränderter JAR-Hash 9e272b6c…: ER-14/ER-03/ER-13/ER-08 pass; ER-12/UI-14 partial; UI-01/UI-09 fail (P2). Server-NBT bestätigt unzulässige Analyzer-Journal-/Füllslotannahme; Journal-Direkteinlage bei bestätigtem Sneak scheitert. Keine bestätigte Duplikation/Verlust, keine P0/P1-Reparatur und keine Codeänderung. Drop-Merging-Audit korrigiert einen Messfehler, keine statistische Kürbis-Abnahme. Vollständige strukturierte Fälle/Logs/Screenshots: [Etappe-2-Bericht](test-results/gameplay-core-2026-11-22-phase2/README.md). Ursprüngliche v8 und frühere Resultate unverändert; beide Programme beendet.

## Core-Regression 23.11.2026 – technischer Vorlauf

- Nutzerfreigabe zum Test des neuen Builds im lokalen Chat. GitHub-Ausgang `4eddb68c8d45c614b98f45ccb285cde13dd7f7f3`, sauberer neuer Checkout, Temurin 21.0.12.1+1, Gradle 9.2.1. Berichtsauswertung: 11 Python-Tests tatsächlich bestanden.
- Erster Core-Tasklauf scheitert in compileJava: zwei Typinferenzfehler an den Screen-Registrierungen in CropGeneticsClient:57/59. Kein JUnit/JAR. Beleg: `build/core-gate-reports/20261123T101023Z-4eddb68c8d45c614b98f45ccb285cde13dd7f7f3/`. P1-Buildblocker, kein bewiesener Spieldefekt.
- Minimalfix: Menü- und generischen Screen-Typ für beide Register-Aufrufe explizit angeben. Kein Menü-/NBT-/ItemStack-Verhalten geändert; Compiler ist der direkte Syntax-/Typnachweis. Statischer Diff geprüft; einmaliger freigegebener Folgelauf noch offen.

- Folgelauf 1c1b7cd4: 220 JUnit, 219 pass, 1 failure, 0 skipped; compileJava erfolgreich, :build wegen :test nicht abgeschlossen. Offener P2: SeedChestRestrictedMenu.restrictPlacement liest geerbten Menüindex statt Container-Slotindex (Bytecode bestätigt). Kein P2-Fix, kein Minecraftstart. Neues JAR 403187 Bytes, SHA-256 7408c8226446f85af40299df7161eae96c6c2c11be635f2b3350e42869308a2c, nicht abgenommen. [Vollständiger Bericht/Belege](test-results/core-regression-2026-11-23/README.md).

## Gießkannen P2 (optional, nach Core-Gate)
- [ ] CAN-01–09: siehe [Gießkannen-Testplan](TODO_V1_1_WATERING_CANS.md). Nur Basisfehler auf 1.0 vom Nutzer reproduziert; neuer Patch NOT RUN.
