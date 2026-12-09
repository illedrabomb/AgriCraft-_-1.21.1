# AgriCraft NeoForge 1.21.1 – Schnelleinstieg für neue Chats

**Gießkannen P2:** separates `:watering-cans`-Add-on im Quellstand; Nutzer-JAR intern 1.0.6, Basisfehler im Multiplayer 1.0 reproduziert. [Analyse und Nachtests](TODO_V1_1_WATERING_CANS.md). Kein Add-on-Build oder Laufzeittest; Core-Gate zuerst.

**1.1-Spieltestkandidat (09.12.2026):** `1.1.0-beta.1`, gebaut auf Basis
`1da01c48e` mit angepasstem Feuchtigkeitstest: leeres Beet DRY, Strohbeet DAMP,
gefülltes Beet WATERY gemäß 1.1-Profil. 307 Hauptmod- und 20 Pam-Tests grün.
Hauptmod SHA-256 `5d759aca2163d1b41a6995e424d3a82a080e4cfb9b82e19aef736083a19c5676`,
Pam-Add-on `0b9a6c71378f129326829f9075870b0f75c1c6a8aa3ce5d4cc4756e688310edc`.
Testinstallation und Startnachweis stehen im Tester-Repository; die manuelle
Spielabnahme ist offen. Testsuite: [1.1-Validierung](test-tracker/AgriGenesis-1.1-Validierung-v1.0.json).

**Aktuelle 1.1-Entwicklung:** [Roadmap](ROADMAP.md) und [experimentelle Bücher](EXPERIMENTAL_BOOK_DEVELOPMENT.md). Bestätigtes Doppelseitenlayout, scrollbare Karten und Serverbedingungen im Quellstand; vollständige Erntedaten/Wachstumsbilder und native Patchouli-Anbindung offen. Keine 1.1-Builds oder Tests freigegeben.

**1.1-Todo:** Gefüllte Wasserbeete sollen benachbarten Boden im Umkreis von
einem Block bewässern. [Aufgabe und offene Details](TODO_V1_1_WATER_BED.md).

**AgriGenesis Namespace-Umstellung (08.12.2026):** Hauptmod-ID `agrigenesis`,
Pam-ID `agrigenesis_pam`, Ressourcen und Paketnamen umgestellt; bestehende
`cropgenetics`-Welten benötigen Migration und sind nicht kompatibel. JAR-Builds
und 293 Hauptmod-/20 Pam-JUnit-Tests erfolgreich, Pam mit lokaler Crops-JAR.
Neue JARs `agrigenesis-1.0.0.jar` SHA-256
`91503fa67d263d69936c5ae97179113ddeaa1806b5ab3bb3c330e6224ddd1d92` und
`agrigenesis_pam-1.0.0.jar` SHA-256
`1543f4b66ad151346cf7fce173e422f37c1ff41fc91cda54d0780de6897ef679`.
Kein Spielstart oder Sichttest nach Namespace-Wechsel, keine Veröffentlichung;
die frühere Spielabnahme bezog sich auf den alten Namespace. Herkunftsprüfung
weiterhin offen. Alte 1.0.0-Kandidaten nicht mit diesen verwechseln.

**Logo vorbereitet (08.12.2026):** Nutzerlogo unverändert unter
`neoforge-port/src/main/resources/agrigenesis-logo.png` eingebunden, README und
NeoForge-Metadaten verweisen darauf. Noch kein neuer JAR-Build oder Sichttest;
der vorhandene 1.0.0-Kandidat enthält dieses Logo nicht. Die gewünschte
Umstellung der Mod-IDs auf `agrigenesis` und die Asset-Herkunftsprüfung sind
weiterhin offen und vor Veröffentlichung zu erledigen.

**AgriGenesis-Releasestand (08.12.2026):** Sichtbarer Modname AgriGenesis;
technische IDs `cropgenetics` und `cropgenetics_pam` bleiben für Weltkompatibilität.
Beide 1.0.0-JARs gebaut, MIT-Text mit InfinityRaider-Copyright und Credits im
JAR geprüft. Hauptmod SHA-256 `18f20e772c1f39a76462ebe1397d04b79b65e3b718d528b49c8d0222c4628b7e`,
Pam-Add-on `dc89899a66c65ee125032fddd21eabb64ebf01a5b9db9bef48114e89c4964bdd`.
Nicht installiert oder veröffentlicht; vollständige Herkunftsprüfung aller Assets
steht noch aus. JARs nicht unter gleicher Version mit anderem Inhalt austauschen.

**1.0.0 vorbereitet (08.12.2026):** Hauptmod und Pam-Add-on gebaut; 293
Hauptmod- und 20 Pam-Tests bestanden. Gegenüber den getesteten 0.2.27-alpha-JARs
änderte sich ausschließlich `META-INF/neoforge.mods.toml`; der Pam-Test benötigt
die Pam-Crops-JAR über `-PpamJar`. Noch keine Installation oder Veröffentlichung
der 1.0.0-JARs. Der historische Forge-Quellbaum `src/` wurde aus dem aktiven
Branch entfernt und ist in Git bei `0c2f9fc14` weiterhin abrufbar. Alte
Root-Gradle-Dateien und CI sind historisch; NeoForge liegt in `neoforge-port/`.

**Version-1-Gesamttest (08.12.2026):** Der Nutzer meldet den zusammenhängenden
Smoke-Test auf 0.2.27-alpha als erfolgreich. Er nutzte dafür seinen bestehenden
Testlauf; **kein neuer Tracker-Export** liegt für diesen Bericht vor. Die eigens
erzeugten v1.21-/v1.22-Dateien sind deshalb keine aktuellen Importaufträge.
Der frühere Nutzerexport belegt bereits 150 Kürbisernten über fünf Gain-Stufen
und 30 Karottenernten bei Gain 1; diese Stichproben nicht erneut anfordern.
Die 1.0.0-Versionierung und der JAR-Inhaltsvergleich sind vorbereitet; eine
Spielprüfung der neu versionierten JARs und Veröffentlichung stehen noch aus.
[Erntebeleg und Grenzen](test-results/manual-2026-12-06-v17-export2/README.md).

**Nutzerexport Journal v1.20 (08.12.2026): 4/4 pass, 0 fail/open.** Der Nutzer
bestätigte den dedizierten Server als Testumgebung; das alte Suite-Feld
`Singleplayer-Testwelt` ist falsch. Der Screenshot mit mehreren
Karotte/Kartoffel-Karten zeigt verschiedene Kinder, keine identischen Rezepte.
[Auswertung und Belege](USER_PLAYTEST_V120_2026-12-08.md). Keine neue JAR oder
pauschale 1.0-Abnahme durch diesen Export.

**Letzte Journal-Revision für Version 1, Kandidat 0.2.27-alpha (08.12.2026):** Rezeptsuche
über sichtbare Namen, Fortschritt, kompaktere Karten, Bodenhinweise je sichtbarer
Art und ergänzte Bodenpflegehilfe. 293/293 Hauptmod- und 20/20 Pam-Tests sowie
beide JAR-Builds grün. Hauptmod/Pam-Add-on 0.2.27-alpha auf Client G: und
Testserver installiert; Server mit beiden Versionen gestartet. Visuelle
Spielabnahme v1.20 ist inzwischen als Nutzer-PASS dokumentiert (siehe oben).
[Umfang](JOURNAL_FINAL_REVISION_2026-12-08.md) ·
[Nachtests v1.20](test-tracker/CropGenetics-Journal-Nachtest-2026-12-08-v1.20.json) ·
[Patchouli als mögliche Version-1.1-Aufgabe](TODO_V1_1_BOOK.md).

**Journal-Navigation im Quellstand vorbereitet (08.12.2026):** Fünf direkt
anwählbare Kapitel, Guide über beide Buchseiten und keine Listenpfeile mehr.
292/292 Hauptmod-JUnit-Tests grün; kein JAR-Build und keine Spielabnahme.
Client und Server laufen weiter mit 0.2.26-alpha. Vor Auslieferung neue
eingebettete Version vergeben. Die übrigen v1.19-UX-Punkte bleiben offen.
[Änderung und Belege](JOURNAL_CHAPTER_NAVIGATION_2026-12-08.md).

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


**Bodenprüfer + Saatgrafiken 0.2.23-alpha (07.12.2026):** Lesendes herstellbares
Item zeigt Ist-/Sollwerte; genetische Add-on-Saat verwendet das normale
Saatmodell. Vanilla- und Beetbilder unverändert. Reis benötigt watery;
normaler Pam-Acker ist ein anderer Pflanzpfad. Water Pads/Trocknungsaktion
fehlen weiterhin. 264/264 Core, 20/20 Pam, beide Builds grün.
[Bericht](SOIL_PROBE_AND_SEED_MODELS_0223_2026-12-07.md) ·
[Nachtests v1.16](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-07-v1.16.json).
Keine neue Spielabnahme; Installation/Start im Tester-Deploymentbericht prüfen.

**Pam-Saatliste 0.2.22-alpha (07.12.2026):** Kreativ/JEI übernehmen alle aktiven
Server-Arten, einschließlich Reis; deutsche Reisnamen im Add-on ergänzt.
259/259 Hauptmod-, 20/20 Pam-Tests und beide Builds grün. Keine neue Spielabnahme.
[Fix und Grenzen](PAM_SEED_BROWSER_FIX_0222_2026-12-07.md) ·
[Nachtests v1.15](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-07-v1.15.json).
Die 0.2.21-Dateien wurden auf beiden Instanzen tatsächlich installiert; frühere
„nicht installiert“-Zwischenstände unten historisch. Neuer Auslieferungsstand
im Tester-Deploymentprotokoll prüfen.

**Aktuell Hauptmod + Pam 0.2.21-alpha, nicht installiert:** Journal zeigt für
entdeckte Eltern sofort die Kinderrezeptanzahl und Karten `Pflanze + ??? → ???`.
Partner und Kind werden erst nach Entdeckung der Kindart sichtbar. Gemeinsame
Logik für Vanilla/Pam; keine Änderung der Genetik oder Pflanzenregeln.
Hauptmod 256/256, Pam 20/20 und Builds grün. [Bericht](JOURNAL_HIDDEN_RECIPES_0221_2026-12-06.md)
· [Gemeinsame Nachtests v1.14](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-06-v1.14.json)
mit 13 Fällen ersetzt die älteren Installations-/Nachtestangaben. Keine Spielabnahme.

**Aktuell Pam-Add-on 0.2.20-alpha, nicht installiert:** Zweitprüfung korrigiert
die Anzeige einer bereits vom Kern gesperrten Discovery. 20/20 Pam-Tests und
Build grün; Hauptmod 0.2.18 unverändert. Bodenbedingungen aller 37 expliziten
Arten dokumentiert: Reis watery, Blaubeere/Erdbeere damp, übrige wet.
[Review](PAM_REVIEW_0220_2026-12-06.md) · [Anleitung](PAM_ADDON_GUIDE_DE.md) ·
[Pam-Nachtests v1.13](test-tracker/CropGenetics-Pam-Addon-Nachtest-2026-12-06-v1.13.json)
ersetzt v1.12. Keine neue Installation oder Spielabnahme.

**Pam-Add-on 0.2.19-alpha (06.12.2026), nicht installiert:** Benötigt weiterhin
die unveränderte Hauptmod 0.2.18-alpha. 97 Pam-Arten mit passenden Wachstumsbildern;
Diagnose zählt jetzt nur Pam. 19/19 Tests und Add-on-Build erfolgreich, Hauptmod-JAR
bytegleich zum 251/251-Kandidaten. 37 explizite + 60 erkannte Arten, 33 Pam-Rezepte.
Keine Spielabnahme. [Bericht](PAM_ADDON_0219_2026-12-06.md) ·
[Anleitung](PAM_ADDON_GUIDE_DE.md) ·
[Pam-Nachtests v1.12](test-tracker/CropGenetics-Pam-Addon-Nachtest-2026-12-06-v1.12.json).
Der ältere Pam-Fall MOD-01 aus v1.11 wird dadurch ersetzt; dessen fünf Hauptmod-Fälle bleiben gültig.

**Aktuell: gebündelter Kandidat 0.2.18-alpha (06.12.2026), nicht installiert.**
Stapelanalyse bis 64, Buch direkt im Analysator, bebildertes Journal und vollständiger
Vanilla-Zuchtkatalog: 42 Arten/38 Rezepte einschließlich 22 Blumen. Drei Startsaaten
für alle Oberwelt-Arten; Nether/End gesondert. Hauptmod 251/251 und Pam 14/14,
beide Builds grün. Client/Server weiterhin 0.2.16. Erst alle Probleme bündeln,
danach gemeinsam installieren/spielen; jetzt keinen Neustart verlangen.
[Bericht und Nachweise](CORE_BUNDLE_0218_2026-12-06.md) ·
[Zuchtanleitung](VANILLA_BREEDING_0218_DE.md) ·
[Sechs spätere Nachtests v1.11](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-06-v1.11.json).

**Audit / Kandidat 0.2.17-alpha (06.12.2026):** Nutzer testet im **Singleplayer**.
Client enthält Pam Crops, aber keinen Pam-Adapter. Fehlende eindeutige Samenherkunft
wird beim erneuten Analysieren ergänzt. Hauptmod 240/240, getrenntes Pam-Add-on
14/14 Tests mit echter Pam-JAR 1.0.9; beide Builds erfolgreich. Keine Pam-Definitionen
in Haupt-JAR. Gefundene Konfigwerte entsprechen Standard, keine Live-Override-Abfrage.
Beide 0.2.17-JARs wurden bereitgelegt, nie installiert und durch den obigen
0.2.18-Kandidaten ergänzt. [Audit, Absprachen, Hashes und Grenzen](CORE_PAM_CONFIG_AUDIT_2026-12-06.md)
· [Nachtests v1.10](test-tracker/CropGenetics-Herkunft-Pam-Nachtest-2026-12-06-v1.10.json).

**Neuer v1.9-Export (06.12.2026, 20:34):** 6 pass, 1 fail, 3 blocked laut Nutzer.
Samenbild: identische Gene, aber `original_seed` nur an einem Stack. Ein Rezept
entspricht dem tatsächlich geladenen Katalog. Pam: Bean statt belegtem Bean Seed,
keine Zusatzpflanzen im Serverbild; Adapter/Servermodbestand offen. BAL-01 laut
Kommentar für V1 zurückgestellt, kein Statistiknachweis. [Originale und Einordnung](test-results/manual-2026-12-06-v19-export3/README.md).

**Installation und offene Tests (06.12.2026):** 0.2.16-alpha auf beendetem
Server und Client installiert, eingebettete Version/Hash und eine aktive JAR
je Ziel bestätigt. Sicherungen und Tester-Deploymentbericht vorhanden,
Neustart/Live-Nachtest offen. [Nur offene Punkte v1.9 mit Kopierbefehlen](test-tracker/CropGenetics-Offene-Punkte-mit-Befehlen-2026-12-06-v1.9.json):
3 direkt prüfbare Fälle, 5 offene Spezial-/Statistik-/Modfälle, 2 noch nicht
implementierte Wünsche. [Samen unterscheiden und Befehle](OFFENE_TESTS_MIT_BEFEHLEN_2026-12-06.md).

**Zuchtanzeigen 0.2.16-alpha (06.12.2026):** Journal-Rezept nach Kind-Entdeckung;
JEI-Zuchtrezepte mit verständlicher DE/EN-Anleitung aus aktuellem Serverstand.
236/236 Tests und :build erfolgreich. Neue Version/JAR-Hash und Guard für beide
Ziele geprüft; anschließend auf beiden beendeten Instanzen installiert.
Karottenpaarvergleich weiter offen;
keine Änderung der Zuchtberechnung. [Nachweis und offene Punkte](V1_BREEDING_DISPLAY_2026-12-06.md)
· [Zwei Nachtests v1.8](test-tracker/CropGenetics-Zuchtanzeigen-Nachtest-2026-12-06-v1.8.json).

**Manueller v1.7-Export (06.12.2026, 19:37):** 42 pass, 2 fail, 5 blocked laut
Nutzerexport. Offen: Karottensamen-Stapeln und verständliche Zuchtanzeigen;
zusätzliche Wünsche: Analysator-Stapel und Buch direkt öffnen. GE-12-Übersicht
ersetzt keine offenen Unterfälle. [Originalresultate, Bilder und Einordnung](test-results/manual-2026-12-06-v17-export2/README.md).

**Verständliche Spieltests (06.12.2026):** [Vollständige v1.7 mit 49 Einträgen](test-tracker/AgriCraft-Spieltest-einfach-2026-12-06-v1.7.json)
erklärt alle 48 Restfälle plus Ernten mit Gegenständen in Alltagssprache;
aktuelle Fix-Nachtests integriert, Multiplayer ausgelassen. Vorherigen GUI-Lauf
als ZIP sichern, dann Tests laden. Keine neuen Spielergebnisse.
[Import und Umfang](SPIELTEST_EINFACH_2026-12-06.md).

**Installation/Versionssperre (06.12.2026):** 0.2.15-alpha auf beendeten Server
und Client installiert, eingebettete Version/Dateiname/SHA auf beiden Seiten
bestätigt; Neustart/Live-Abnahme offen. AGENTS.md schreibt Versionswechsel bei
geänderter Auslieferung verbindlich vor. Tester-Guard blockiert gleiche Version
bei anderem Hash; neun Regressionstests einschließlich Installerpfaden bestanden.
[Stand](V1_BUILD_VERSION_0215_2026-12-06.md).

**Sichtbare Version 0.2.15-alpha (06.12.2026):** Versionsfeld nachgezogen; :jar erfolgreich, gegenüber 230/230-Kandidat nur Mod-TOML geändert, 156 Klassen und Spielressourcen bytegleich. Noch nicht installiert, Server wieder aktiv. [Version/Hash/Austausch](V1_BUILD_VERSION_0215_2026-12-06.md) · [Fünf GUI-Nachtests v1.6](test-tracker/AgriCraft-V1-Fix-Nachtest-2026-12-06-v1.6.json).

**V1-Erntebedienung (06.12.2026):** gewöhnliches Item in Haupt-/Nebenhand erlaubt reife Ernte; aktive Items und abgelehnte Behandlungen bleiben ohne Ersatzernte. 230/230 Coretests und :build erfolgreich, Live-Nachtest offen. [Umfang](V1_HELD_ITEM_HARVEST_2026-12-06.md) · [Fünf GUI-Nachtests v1.5](test-tracker/AgriCraft-V1-Fix-Nachtest-2026-12-06-v1.5.json). Neuer gesonderter Kandidat, alter Vier-Fix-Kandidat unverändert.

**V1-Journal und Gesamtprüfung (06.12.2026):** doppelte Hintergrund-Unschärfe entfernt, Artseiten verlinken vollständige bekannte Zuchtkombinationen. Alle 226 Core-JUnit-Tests und :build erfolgreich. [Fix/Nachweis](V1_JOURNAL_RENDER_FIX_2026-12-06.md) · [Nur vier GUI-Nachtests](test-tracker/AgriCraft-V1-Fix-Nachtest-2026-12-06-v1.4.json). Client/Server müssen dieselbe neue JAR laden; Installation und Spielnachtest noch offen.

**V1-JEI-Papierhinweis (06.12.2026):** Infoseite nun an konkrete Seed-Untertypen, Ursprungssaat und Papier gebunden. 9 gezielte Coretests und :build erfolgreich; JEI-Spielnachtest offen. [Umfang](V1_JEI_PAPER_HINT_2026-12-06.md).

**V1-Karottenanalyse (06.12.2026):** normale analysierte Saat wird im Analyzer verlustfrei zum genetischen Seed normalisiert; Food-Defaults entfallen, gleiche Seedidentitäten stapeln. Fremde Komponenten bleiben geschützt. 22 gezielte Coretests bestanden, Live-Nachtest offen. [Umfang und Nachtest](V1_ANALYZED_SEED_FIX_2026-12-06.md).

**V1-Kaktuskorrektur (06.12.2026):** Crop-Sticks-Kaktus ohne Dornen und freie-Seiten-Pflicht; Item-Entities vom optionalen Dornenschaden ausgeschlossen, Vanilla-Kaktus unverändert. 16 gezielte Core-JUnit-Tests bestanden; Live-Nachtest/Installation offen. [Umfang, Review und Nachtest](V1_CACTUS_FIX_2026-12-06.md).

**Stand:** 23.11.2026. Diese Datei ist eine Navigationshilfe, kein Ersatz für den aktuellen Git-Stand.

**Aktueller technischer Nachweis (23.11.2026):** Nach erneuter ausdrücklicher Freigabe besteht Quellcommit `e0670fae3ee63ec0552625a8750de0d38d57ca78` den gezielten ST-63-Test (1/1) und das Hauptmod-Gate **220/220 JUnit, :test :build erfolgreich**. [Bericht, Logs und JAR-Hash](test-results/core-regression-2026-11-23-st63/README.md). Keine Quelländerung im Nachlauf. Gameplay/GUI/Kompatibilität/Multiplayer und Beta-Freigabe bleiben offen; weitere Läufe separat freigeben.

**Automatisierter Gameplay-Nachlauf (23.11.2026):** Auf demselben Quellcommit bestehen `UI-01`, `UI-09`, `UI-16`, `ER-13` sowie die Basiskompatibilität mit Jade und Identify; `ER-12` bleibt wegen kleiner Stichprobe partial, JEI wegen offener UI-11-Unterfälle partial. [Bericht, Logs und Screenshots](test-results/gameplay-automated-2026-11-23/README.md). Keine Quelländerung, kein Multiplayer-/MineColonies-/Beta-Pass.

**Historischer Core-Lauf 23.11. vor dem ST-63-Nachtest:** Nach dem im lokalen Codex-Chat freigegebenen Lauf scheiterten zunächst zwei GUI-Typinferenzstellen; der P1-Fix wurde danach kompiliert. Im Folgelauf: **219/220 JUnit erfolgreich, ein P2-Fehler in `SeedChestRestrictedMenuTest`** (Menü- statt Containerindex), 11 Parser-Tests erfolgreich. Der Seed-Chest-Index ist **jetzt im Quellcode korrigiert, aber seitdem nicht erneut gebaut oder getestet**; die 219/220 sind historisch, **kein** grünes Gate. Kein Minecraftstart oder Runtime-Abnahme dieses Stands. [Originalbericht](test-results/core-regression-2026-11-23/README.md) · [Vollständige Übergabe für einen Chat ohne Projektkontext](EXTERNAL_CHAT_HANDOFF_2026-11-23.md).

**Core-Etappe 2 ausgeführt:** [Bericht und Belege](test-results/gameplay-core-2026-11-22-phase2/README.md): 4 pass, 2 partial, 2 P2-fail (UI-01 falsche Slotannahme; UI-09 Journal-Direkteinlage). Gleicher Hauptmod-Build, keine Codeänderung. Diese Befunde gehören zum historischen v8-Lauf; P2-Quellkorrekturen und Original-GUI sind inzwischen vorbereitet, aber auf dem neuen HEAD noch nicht gebaut oder im Spiel geprüft.

**Neue, ungetestete Core-Regel:** [Identische genetische Seeds stapeln bis 64 / testseed-Artenvorschläge](GENETIC_SEED_STACKING_AND_COMMAND_SUGGESTIONS_2026-11-22.md). Bisherige 212/212-Belege beziehen sich auf den älteren Commit; neue JUnit-/Spielprüfung ist offen. UI-01/UI-09 bleiben separat offen.

**Aktuelles Quellpaket (ungetestet):** [Analyzer-Slotschutz und Journal-Direkteinlage](ANALYZER_SLOT_AND_JOURNAL_FIX_2026-11-22.md). UI-01/UI-09 aus dem Live-Test wurden gezielt adressiert; gemeinsame GUI-/Inventar-Regression vor Beta offen.

**Klassische Analyzer-GUI (ungetesteter Quellstand):** [Original-Atlas, eigene Menütypen und DNA-/Chest-Ansicht](CLASSIC_ANALYZER_GUI_PORT_2026-11-22.md). Erst nach gebündeltem Build/JUnit-/Spieltest abnehmen; GUI und UI-01/UI-09 sind noch nicht runtimebestätigt. **ST-60:** Genwerte und Artenname jetzt DE/EN-lokalisiert; JEI-Stapeltext auf aktuelle 64er-Regel korrigiert. Prüffallquelle ergänzt, nicht ausgeführt.

**ST-61 (ungetestet):** Die allein geöffnete Seed Chest erhält einen serverseitig gefilterten Vanilla-3x9-Menüpfad; damit sind Nicht-Saatgut-Einlagen nicht mehr vom permissiven `ChestMenu`-Slot abhängig. [UI-01-Ergänzung und Testschritte](ANALYZER_SLOT_AND_JOURNAL_FIX_2026-11-22.md). Client-Vorhersage, Cursor/Shift/Hotbar und Save-Reload im gebündelten Test prüfen; kein neuer Lauf.

**Aktueller offener Testkatalog:** [Core-Regression 1.1 mit 85 Restfällen (83 Core + 2 optionale Mod-Fälle), 23 Multiplayer-Fällen und 31 Kopierbefehlen](test-tracker/AgriCraft-Core-Regression-2026-11-23-v1.1.json). Die belegten Fälle `UI-01`, `UI-09`, `UI-12`, `UI-13`, `UI-16` und `ER-13` wurden auf Nutzerwunsch aus der offenen Liste entfernt; `ER-12` und `UI-11` bleiben partial und offen. Regression 1.0 mit 91 Definitionen bleibt unveränderte Historie. Weitere Ausführung ist nicht automatisch freigegeben.

**ST-62 (ungetestet):** Standalone- und verbundene Seed Chest blockieren nun auch im Shift-Klick-Vorlauf nicht zulässige **Alt-Items**, ohne deren Entnahme zu sperren; Standalone prüft ein veraltetes Menü vor Transfer. [Risiken und Regression](ANALYZER_SLOT_AND_JOURNAL_FIX_2026-11-22.md). Die Core-Regressionsrunde 1.0 verwendet die bestehenden `UI-01`/`UI-16`-IDs; keine neue Version oder Testausführung.

**DOC-41 (23.11., ungetestet):** [Core-Gate-Starter](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md) prüfen vor einem **erst später freigegebenen** Tasklauf die tatsächliche Gradle-Version: Java 21 braucht zum Ausführen von Gradle mindestens **8.5**; der alte Forge-7.4-Root-Wrapper wird abgewiesen. `GRADLE` steht künftig in Manifest und Kurzbericht. Zwei zusätzliche Parser-Regressionstests vorbereitet (11 insgesamt), **nicht ausgeführt**. Hauptmod und Core-Regression 1.0 inhaltlich unverändert; keine automatische Freigabe.

**DOC-40 (23.11., statisch):** [Core-Beta-Bereitschaft und kleine Restarbeiten](CORE_BETA_READINESS_AUDIT_2026-11-23.md) abgeglichen. Der `gradlew` im Repository-Root ist der **historische Forge-7.4-Wrapper**, kein Wrapper für das separate NeoForge-Projekt `neoforge-port/`; deshalb historische Aufrufe und Core-Gate-Anleitung korrigiert. `UI-11` besitzt inzwischen Quellcode A–C, bleibt aber ohne aktuelle Laufzeitabnahme. Die historische Karotten-Kreuzung, Original-GUI, Seed-Chest, Journal, Multiplayer und BAL-01 bleiben Nachtests; optionale spätere Features nicht mit einem Core-Beta-Blocker verwechseln. **Keine Tests/Builds ausgeführt; Regression 1.0 unverändert.**

**DOC-39 (23.11., statisch):** [GUI-Vertrag](CLASSIC_ANALYZER_GUI_PORT_2026-11-22.md) und [ursprüngliche P2-Doku](ANALYZER_SLOT_AND_JOURNAL_FIX_2026-11-22.md) abgeglichen: der aktuelle Analyzer nutzt eigene Menütypen und die klassische Oberfläche; nur die separate Seed Chest bleibt beim Vanilla-3x9-Screen. Regression 1.0 unverändert, kein neuer Test.

## Lokaler Vorlauf 22.11.2026

Erneuter freigegebener Lauf auf `5ec9c3c7`: **212/212 JUnit-Tests erfolgreich, 0 übersprungen, :test :build erfolgreich (Exitcode 0)**. Keine lokale Code-/Teständerung. JAR-Task UP-TO-DATE; vorhandenes Artefakt mit Hash dokumentiert, kein frisches JAR erzeugt. Vollständige Belege unter `docs/test-results/core-gate-2026-11-22/`. Für neue Regression 1.0-Fälle ist ein neuer SHA-gebundener Build erforderlich; diese frühere JUnit-Abnahme ist keine Spiel-/MP- oder GUI-Abnahme.

## Automatisierter Spieltest 22.11.2026

Core-Server und einzelner instrumentierter Client auf a2fe5625 gestartet, Pflanzen/Ernte/Analyzer und Persistenzneustart geprüft. Sechs v8-Fälle pass, keine vollständige Abnahme. UI-09 Journal-Direkteinlage unklar (P2-Verdacht, kein bestätigter Modbug); Spezial-/GUI-/MP-Fälle offen. [Bericht und alle 86 Statuswerte](test-results/gameplay-core-2026-11-22/README.md). Client/Server beendet, keine Codeänderung.

## In 60 Sekunden starten
1. Repository `illedrabomb/AgriCraft-_-1.21.1`, Branch `integration/neoforge-1211-consolidation` öffnen. **HEAD aktuell abrufen** – hier keine unveränderliche HEAD-SHA behaupten.
2. `AGENTS.md` beachten; dann die betroffenen Quelldateien und nur benötigte Detaildokumente lesen.
3. Vor jedem Arbeitspaket letzte Commits und offene Tests prüfen; niemals alte Dokumentaussagen blind als aktuellen Codezustand übernehmen.

## Projekt und Entscheidungen
- Hauptmod: `neoforge-port/`; Minecraft 1.21.1 / NeoForge / Java 21.
- Zusammenhängende Entwicklungsarbeit bevorzugt. **Build, JUnit, CI-Ausführung, Minecraft-/Multiplayer-Lauf erst nach ausdrücklicher Testfreigabe des Nutzers.**
- Hauptmod-Testgate vor Add-on-Testgate; Pam's HarvestCraft 2 und Farmer's Delight optional, MineColonies später separates optionales Add-on.
- Genetik-/Erntesicherheit, Datenkomponenten von Seeds, Analyzer-/Chest-/Journal-Synchronisierung und Gourd-Fruchtzyklen nicht ohne Regression berücksichtigen.

## Derzeitiges Gate (aus Dokumentation, vor neuem Lauf verifizieren)
- [Zentrale Hauptmod-Prüfliste](MAIN_MOD_VERIFICATION_CHECKLIST_2026-11-20.md): ST-01 bis ST-31 als **statisch** geprüft; TG-/GE-/ER-/UI-Laufzeittests weiterhin offen. [GE-12-Fallback-/Artenmutationsmatrix](CROSSBREEDING_SPECIES_FALLBACK_TESTS_2026-11-20.md) vorbereitet, nicht ausgeführt. `ST-31` präzisiert Boden-Ablehnungen um aktive Block-/Tag-IDs; `ST-30` war nur der historische JEI-Vorreview; **spätere UX-02-Etappen A–C enthalten Quellcode**, Laufzeitabnahme `UI-11` bleibt ausstehend.
- Ältere lokale Erfolge vom 17.11.2026 belegen **nicht** den inzwischen veränderten Branch.
- Zuletzt dokumentierte Quelländerungen betreffen u. a. Journal-Nachtrag, Client-Belegungsprognose am Analyzer sowie abgesicherte Crop-Sticks-Lagenwechsel. **Nicht im Spiel bestätigt.**
- Der Pflanzungs-/Kreuzungsübergang verwirft ein neu gesetztes Genom wieder, falls `PLANTED` nicht als Blockzustand übernommen wird (`CR-14` / `GE-08`); die Interaktion bleibt bis zum späteren Test unbestätigt.
- Auch Wachstum und die Standard-/internen Gourd-Fruchtübergänge bestätigen Erfolg nur nach übernommenem Blockzustand (`CR-15`, `GE-09`, `ER-09`); ingame unbestätigt. **Workflow:** gemäß `AGENTS.md` ein gemeinsamer Commit pro vollständigem Arbeitspaket (Code + Prüffälle + Doku).
- Save-/Datapack-Reload: Stage-Remap und Bereinigung alter Fruchtkennungen übernehmen Daten erst nach bestätigtem Blockzustand (`CR-16`, `GE-10`, `ER-10`). Nur statischer Befund.
- **Fruchtmodell:** Neue Kürbis-/Melonenfrüchte sind intern; physische Nachbarfrüchte mit Besitzer-Token betreffen alte Save-Stände. `CR-17` trennt beide Fälle für den Testabend. Kein Gameplay-Test.
- **Kreuzungstest:** `CR-18` enthält historische 2/3/4-Eltern-/Reihen-Baselines (30/37,5/45/15 %). **Neuer Reihen-Längenbonus:** 3 lückenlose reife Eltern 15 %, bis 20 Eltern 30 %; vier direkte Eltern 45 % bei Config-Multiplikator 1. Nur vier Reiheneltern vererben Gene, weitere steigern nur die Entstehungschance (`ST-22`, `GE-11`). Robustheit beeinflusst im aktuellen Code **nicht** die Kind-Entstehungschance. Keine Laufzeitprüfung.
- **Offene Balance-Aufträge [`BAL-01`/`BAL-02`](CLASSIC_THREE_STAT_GENETICS_2026-11-18.md):** Vier `1/1/1`-Eltern mit Beste-Kinder-Auslese → statistisch ≤ 70 Kinder bis `10/10/10`; 0–4 Mutationspunkte, max. +3/Wert, Mehrpunkt-Verluste und 40-%-Punkterückgewinnung. Hohe Robustheit bevorzugt die **vollständige Elternvorlage** und senkt Mutationsverluste. **Artübergreifende Schranke:** Pro Kindwert höchstens **5, außer ein Elternteil derselben Kindart besitzt bereits mehr**; eine neu entstehende dritte Art höchstens **4/4/4**, auch bei perfekten Eltern. Das ist **keine Mindestgenetik**: Verluste und Verschiebungen können zu niedrigeren Werten führen. Erst nach Mutationen deckeln, Überschuss verfällt; frühere +5/`6/6/6`-Idee **überholt**. **Arten-Deckel nun in `SpeciesGeneLimits.apply`/`CrossBreeding.attempt` eingebaut**; JUnit-Quellfälle vorbereitet. [BAL-01-Punktetabelle und direkte Robustheitsgewichtung](BAL01_GENETICS_PROPOSAL_2026-11-20.md) nun im `BreedingEngine`-Quellcode implementiert, einschließlich Reihen-/Config-Skalierung. **Unbewiesene Balance:** ≤ 70 erfolgreiche Kinder bis `10/10/10`; doppelte Reihen-Punktbremse statisch beseitigt (Reihen-Baseline 0,5); tatsächliche Reihen-/Config-Balance beim Test prüfen. **Keine Simulation, kein JUnit-/Minecraft-Test ausgeführt.**
- Ein [statisches Seed-/Inventar-/NBT-Audit](SEED_DATA_INTEGRITY_STATIC_AUDIT_2026-11-20.md) zu Quellstand `5254fbba` dokumentiert einen **mittleren Integrationsrisikofall** bei direktem, übergroßem `Container.setItem`; reguläre Spielermenüs sind dadurch nicht als fehlerhaft nachgewiesen. Kein Laufzeittest.
- Nächste Aktion: aktuellen HEAD und offene Quellarbeit abgleichen; nur noch für das aktuelle Arbeitspaket notwendige Änderungen durchführen. Für Tests gesondert Freigabe einholen.
- **Historische Planung:** Der gemeinsame Core-only-Test war für **Sonntagabend, 22.11.2026** ins Auge gefasst; der [kurze Testabend-Ablauf](SUNDAY_CORE_TEST_RUNBOOK_2026-11-22.md) und das [Hauptmod-Testgate](MAIN_MOD_TEST_GATE_2026-11-19.md) sind an die neue 3–20er-Reihe angeglichen (`DOC-07`). Basistest, GE-12-Testwelt und statistische BAL-01-Abnahme bleiben getrennte Nachweisschritte, **nicht freigegeben oder ausgeführt**. Fehlende Freigabe bleibt Blocker für jede Testausführung.
- **Webtool-Vorbereitung `DOC-08`:** [Neue Core-Testsuite Etappe 1](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v1.json) mit 16 offenen Fällen und eigener `suiteId` vorbereitet; alte 30er-Testdaten niemals ohne Export ersetzen. Weitere Fälle vor dem Testabend in einer gesondert versionierten Suite ergänzen; Import oder Testausführung bislang nicht bestätigt.
- **Webtool-Vorbereitung `DOC-09`:** [Erweiterte Core-Testsuite v2](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v2.json) enthält 51 unabhängig beschriebene Fälle inklusive `MP-01`–`MP-23`; [Bedienanleitung für externe Tester](test-tracker/README.md). v1 bleibt historisch erhalten, bestehende Tracker-Ergebnisse vor Suiteimport exportieren. Noch keine Ausführung oder Browser-Importbestätigung, weitere Spezialfälle bleiben offen.
- **Webtool-Vorbereitung `DOC-10`:** [Aktuelle vollständige deutsche Core-Testsuite v3](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v3.json) mit **68 Fällen** und [externer Anleitung](test-tracker/README.md) ist für den Testabend bevorzugt. v1/v2 bleiben Historie; **vor Suiteimport alte Ergebnisse exportieren**. Sämtliche Ausführungen/Browserimport und Sonder-Testweltvorbereitungen bleiben unbestätigt.
- **Letzter Playtest / neue UX-Aufträge (`DOC-11`):** [Statischer Review vom 21.11.](LAST_PLAYTEST_REVIEW_AND_SEED_CONDITIONS_2026-11-21.md) trennt den zuletzt dokumentierten 18.11.-Export (27 Fälle: 25 pass, `GEN-05` fail, `HUD-03` blocked) von älteren 17.11.-Befunden. **Original-Ergebnis-JSON fehlt** im Repository; vollständiger 27-Fälle-Einzelreview benötigt erneute Bereitstellung. Neu offen: **`UX-01`/`UI-10`** konkrete serverseitige Pflanzablehnungs-Meldung und **`UX-02`/`UI-11`** serverkorrekte JEI-Pflanzenstandort-Bedingungen. **Damals noch nicht implementiert** (historischer Stand vor ST-29 und UX-02-Etappen A–C); v3-Tracker enthielt diese neuen IDs noch nicht, später separat versioniert.
- **UX-01/ST-29 (`DOC-12`):** Serverseitige, DE/EN-lokalisierte **Ablehnungsgründe beim Seed-Pflanzen** nun im Quellcode implementiert; JUnit-Lokalisierungsfall geschrieben, **nicht ausgeführt**. [Aktuelle Webtool-Suite v4 mit 69 offenen Fällen](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v4.json) enthält `UI-10`. Original v3 bleibt separat. **UX-02/UI-11 (dynamische JEI-Standortbedingungen) weiterhin offen**, eigener Folgeauftrag. Alte Original-Playtest-Datei weiterhin nicht vorhanden.
- **UX-02/ST-30 (`DOC-13`):** [Statischer Netzwerk-/JEI-Review](JEI_LIVE_PLANT_CONDITIONS_DESIGN_2026-11-21.md) bestätigt fehlenden allgemeinen Server-Snapshot auf Clientseite. **Keine bloß statische JEI-Tabelle veröffentlichen**, die beim Datapack-Reload falsch wird. Für die echte UI-11-Implementierung einen versionierten, datensparsamen Server-Sync mit Login/Reload/Logout und gesichert aktualisierbarer JEI-Anzeige als **eigenes zusammenhängendes Paket** vorsehen; zurzeit offen und ungetestet.
- **UX-01/ST-31:** Bodenfehlermeldung nennt jetzt tatsächliche `soil_block`- bzw. `#soil_tag`-Regel des Datapacks (DE/EN). Deterministischer Testquellfall hinzugefügt, **nicht ausgeführt**. `UI-10` der aktuellen v4-Suite bleibt offen; das übrige Gameplay und die späteren JEI-Regeln bleiben unverändert.
- **Sonntag-Vorbereitung `DOC-14`:** [F0–F5-Aufbauplan für Testwelten](SUNDAY_CORE_TEST_FIXTURES_2026-11-22.md) verknüpft alle 69 Tracker-v4-Fälle mit sicheren Feldern, getrennten 3/4/10/20er-Reihen, Fruit-/Paper-/Analyzer-Versuchen und **Weltkopie-only**-Szenarien. Kein Weltaufbau und keine Testausführung behauptet. Am Testabend zuerst explizite Freigabe und tatsächliche JAR-/Branch-SHA.
- **UX-02 – Etappe A:** `PlantConditionsView` projiziert jetzt die aktiven, serverseitigen Pflanzenbedingungen sortiert und unveränderlich, mit eindeutigen Seed-Links und Sonderregeln. Quelltests vorbereitet, **nicht ausgeführt**. [Details und verbleibender Netzwerk-/JEI-Auftrag](JEI_LIVE_PLANT_CONDITIONS_DESIGN_2026-11-21.md). `UI-11` ist **weiterhin offen**. Nächstes zusammenhängendes Codepaket: versionierter, begrenzter Login-/Reload-/Logout-Sync und darauf aufbauende tatsächlich aktualisierbare JEI-Darstellung; ohne Freigabe keine Testausführung.
- **UX-02 – Etappe B:** Der versionierte und auf 256 KiB begrenzte Server→Client-Regelsync über `OnDatapackSyncEvent` mit Logout-/Fehler-Bereinigung ist jetzt als Quellcode vorbereitet; `PlantConditionsWireTest` hinzugefügt, **nicht ausgeführt**. [Risiken/Lifecycle und verbleibende JEI-Anbindung](JEI_LIVE_PLANT_CONDITIONS_DESIGN_2026-11-21.md). Nächstes Paket: dynamische JEI-19.x-Darstellung mit aktueller Statusanzeige, DE/EN-Text und `UI-11`-Tracker-Versionierung. **Kein Test freigegeben.**
- **UX-02 – Etappe C:** Dynamische JEI-19.x-Informationsseiten pro aktiver Art, Serverstatus, Aktualisierung nach empfangenem Sync und DE/EN-Standorttexte als Quellcode ergänzt; Sprach-Quelltest nicht ausgeführt. [Statischer API-Review/Risiken](JEI_LIVE_PLANT_CONDITIONS_DESIGN_2026-11-21.md): `IJeiIngredientInfoRecipe` ist `@NonExtendable`, wiederholte Reloads/JEI-Rezeptcache und dedizierter Server erfordern gesonderten Laufzeittest. **UI-11 bleibt offen bis zur Freigabe/Abnahme.** Nächstes zusammenhängendes Paket: v5-Testtracker mit UI-11-Unterfällen und Review der bestehenden Core-Testabdeckung, ohne Lauf.
- **Sonntag-Testvorbereitung DOC-15:** [v5-Suite mit 79 offenen Fällen](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v5.json) ist nun bevorzugt; v4 mit 69 Fällen bleibt unverändert. `UI-11` plus neun JEI-/Sync-Unterfälle, [Abdeckungs-/Risikoreview](SUNDAY_CORE_V5_COVERAGE_AUDIT_2026-11-21.md), [Fixture-Anleitung](SUNDAY_CORE_TEST_FIXTURES_2026-11-22.md) und [externe Tester-Anleitung](test-tracker/README.md) aktualisiert. **Kein Browserimport/Test und keine Freigabe.** Nächster Schritt: kritische Review-Funde am Quellcode vor einem eventuellen Testgate priorisieren, insbesondere JEI-`@NonExtendable` und Reload-Lifecycle; keine automatische Ausführung.
- **ST-32, JEI-Nachreview:** Die `@NonExtendable`-Informationsrezept-Implementierung wurde durch eine eigene, öffentliche JEI-Rezeptkategorie ersetzt. [Statische Fundmatrix](JEI_LIVE_PLANT_CONDITIONS_DESIGN_2026-11-21.md). Mittlere Risiken verbleiben bei Cachewachstum durch unterschiedliche Reload-Signaturen, Reaktionszeit bis zum nächsten Snapshot und Dedicated-Server-Classloading. **Keine Build-/JUnit-/Minecraft-/CI-Ausführung.** Nächstes Paket: Cache-/Lifecycle-Sicherheit gezielt weiterentwickeln oder nach ausdrücklicher Testfreigabe das technische Gate priorisieren.
- **ST-33, Lifecycle-Härtung:** Der JEI-Runtime-Cache ist auf **4096** unterschiedliche Pflanzen-Seed-Rezepte begrenzt; darüber hinaus wird eine **DE/EN-Warnung** statt weiterer Registrierung ausgegeben. Seiten erklären nun „zuletzt empfangene Serverregeln“ statt Echtzeitgarantie während `/reload`. [Grenzen und offene Testfälle](JEI_LIVE_PLANT_CONDITIONS_DESIGN_2026-11-21.md). **Weder Cache-Grenzfall noch Client/Server-Betrieb getestet.** Nächster Schritt: restliche kritische Quellrisiken bzw. explizit freigegebenes Hauptmod-Testgate; Sonntag bleibt unfreigegeben.
- **ST-34, Pre-Gate-Review:** [Statischer Abschlussbericht](CORE_PRE_GATE_STATIC_REVIEW_2026-11-21.md) über JEI-/Netzwerk-Registrierung, Datenintegrität und offene technische Gates. Bereits geöffnete JEI-Seiten prüfen jetzt die exakte aktive Pflanzen-/Seed-Signatur; veraltete Links zeigen DE/EN-Hinweis. **Keine Build-/JUnit-/CI-/Minecraft-Tests oder Simulationen durchgeführt.** Nächste Aktion: Freigabe für einzelne technische Gates erfragen, bevor Tests stattfinden; kein automatischer Sonntagstest.
- **DOC-16, Codex-Vorlauf Sonntag:** [Codex-Automatikprüfungen vor dem persönlichen Spieltest](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md) und ein explizit gesperrter Core-only-Starter `neoforge-port/scripts/core-test-gate.sh` vorbereitet. **Keine Ausführung/Freigabe**; am Sonntag erst separaten Codex-Vorlauf freigeben, nach Bericht erst persönlichen Test. Ohne Gradle vor Ort stoppt Codex sauber (Repository enthält keinen Wrapper).
- **DOC-17, zusätzliche Codex-Regressionen:** `PlantConditionsWireTest` und `PlantConditionsViewTest` um defekte/abgeschnittene Pakete, Wire-Grenzen und neue Seed-Zuordnung nach Reload ergänzt; [Nachweise/Umfang](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md). **Nur geschrieben, nicht ausgeführt.** Codex soll vor dem persönlichen Spieltest nach Freigabe die gesamte Hauptmod-Suite laufen lassen.
- **DOC-18, kostensparende Testtriage:** [Verbindliche Codex-Regeln für Sonntags-Vorlauf](CODEX_TEST_TRIAGE_POLICY_2026-11-22.md): **nur eindeutig kritische P0/P1-Funde minimal selbst beheben**, P2/P3 mit kompakten Logs an gemeinsamen Chat zurückgeben; neue Builds/Korrekturen dort abstimmen. PC-Zugriff grundsätzlich erlaubt, technische Verbindung unbestätigt. Keine Tests oder Bot-Ausführung heute freigegeben.
- **DOC-19, kompakter Ergebnisbericht:** `neoforge-port/scripts/summarize-core-gate.py` erzeugt nach freigegebenem Gradle-Vorlauf aus **frischen** JUnit-XMLs und JAR-Artefakten `summary.md` für Codex. [Ablauf und Grenzen](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md). Reine Berichtsvorbereitung; keine Tests ausgeführt.
- **DOC-20, Berichtssicherheit:** Drei isolierte Python-Testquellfälle für frische/veraltete/defekte JUnit-XMLs vorbereitet. Fehlende XMLs werden im Bericht ausdrücklich als fehlender Nachweis statt „bestanden“ markiert. **Weder Python-Unittest noch Gradle/JUnit/Minecraft ausgeführt.**
- **ST-35, Artenbremsen-Regressionen:** `SpeciesGeneLimitsTest` um gemischte Vier-Eltern-Konstellation, Elternreihenfolge, schwache Kinder und ungültige Elternvorlagen ergänzt; [Codex-Vorlauf](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md). **Testquelle nur geschrieben, kein Test/Build ausgeführt.**
- **DOC-21, Windows-Vorlauf:** PowerShell-Pendant `neoforge-port/scripts/core-test-gate.ps1` für den Windows-PC vorbereitet: derselbe gesperrte Core-only-Aufruf, Java-/Branch-/Clean-Gates und Ergebnisberichte. [Betrieb/Freigabe](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md). **Nicht auf Windows oder anderweitig ausgeführt.**
- **ST-36, Ernte-/Papier-Regressionen:** Quelltests für einzelne Gourd-Frucht unabhängig von Gain, keine Phantomdrops bei unbekannten/0-%-Produkten und Komponenten-erhaltendes Papierremainder ergänzt. [Codex-Vorlauf](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md). **Nicht ausgeführt; Spielablauf weiter offen.**
- **ST-37, Gourd-Gain korrigiert:** Nach Nutzerentscheidung gilt [eine sichtbare Frucht, aber Gain-abhängige Erntemenge](GOURD_GAIN_YIELD_2026-11-21.md): Kürbis Gain 1 = 100 % ein Kürbis, Gain 2 = 90 % ein/10 % zwei bis Gain 10 = 10 % ein/90 % zwei; Melone 3–7 Scheiben plus Gain−1. Ein Stack bleibt Sicherheitsgrenze. Der ST-36-Test auf stur einen Drop wurde ersetzt. **Kein Test/Build ausgeführt.** Drop-Multiplikator-Config existiert noch nicht.
- **ST-38, Kürbis-Korrektur:** Auf Nutzerhinweis [Kürbis-Erntemenge bei hohen Gain-Werten auf 1–4 Items erweitert](GOURD_GAIN_YIELD_2026-11-21.md). Gain 2 bleibt 90 % 1 / 10 % 2; Gain 10 nun 10 % 1 / je 30 % 2, 3 und 4. Ein einzelner Fruchtblock und Ein-Stack-Grenze bleiben. JUnit-Quellgrenzen ergänzt, **nicht ausgeführt**.
- **ST-39, bestätigte Kürbis-Balance:** [Kürbis-Gain-Kurve](GOURD_GAIN_YIELD_2026-11-21.md) nach ausdrücklicher Zustimmung angepasst: Gain 2 jetzt 81 % ein / 19 % zwei; Gain 10 nun 10 % ein, 35 % zwei, 40 % drei, **15 % vier**. Zwischenstufen linear interpoliert, JUnit-Schwellen aktualisiert. **Keine Tests/Builds ausgeführt.**
- **ST-40, Drop-Multiplikator:** `harvest.dropMultiplier` für Hauptmod-Serverconfig ergänzt (0..64, Standard 1); gemeinsam für normale Produkte, Kürbis und Melonenscheiben nach Gain angewendet, auf **einen Item-Stack/maximal 64** begrenzt. [Entscheidung und Grenzen](GOURD_GAIN_YIELD_2026-11-21.md); `HarvestDropScalingTest`/`CropHarvestBoundTest` vorbereitet, **nicht ausgeführt**.
- **ST-41, temporärer Admin-Befehl/Test-v6:** `/cropgenetics harvestmultiplier [0..64]` mit Anzeige/`reset` nur für Operatoren und nur für den laufenden Server; keine Konfigurationsdatei geändert. [Neue v6-Sonntagssuite mit 83 offenen Fällen](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v6.json), ER-12–15 decken Gain, Kürbis-/Melonendrops, Befehl, Rechte und Neustart ab. v5 bleibt unangetastet. **Kein Test/Import/Build ausgeführt.**
- **ST-42, gezielte Test-Samen:** Für `ER-12`/`ER-13` kann ein Operator mit `/cropgenetics testseed <aktive-art> <gain:1..10>` ungeprüfte genetische Samen mit `1/Gain/1` ins eigene freie Inventar legen, z. B. `minecraft:pumpkin_plant` und `minecraft:melon_plant`. Zugriff, volle Inventare, unbekannte Arten und ungültige Gene werden in `ER-15` überprüft. [Tester-Anleitung](test-tracker/README.md). **Nur statisch vorbereitet, kein Test/Build/Import freigegeben.**
- **ST-43, alle drei Gene:** Derselbe Operator-Befehl unterstützt nun auch `/cropgenetics testseed <aktive-art> <growth> <gain> <strength>` (je 1–10). Die Ein-Zahl-Form bleibt Gain-only `1/Gain/1`, zwei Zahlen sind ungültig. `ER-13` und `ER-15` im v6-Tracker entsprechend aktualisiert; [Befehlshilfe](test-tracker/README.md). **Keine Tests, Builds oder Importe ausgeführt.**
- **ST-44, Testseed-Regressionen vorbereitet:** Beide Befehlsformen teilen nun explizite, pure Genom-Fabriken mit JUnit-Testquellen für Zahlreihenfolge und Grenzwerte. `ER-15` muss Rechte, Befehlsparser und Inventarverhalten später im Spiel prüfen; **Testquellen nicht ausgeführt**. Details in der [Prüfliste](MAIN_MOD_VERIFICATION_CHECKLIST_2026-11-20.md).
- **ST-45, Standard-Ernteskalierung korrigiert:** Ein statischer Fehler bei Faktoren unter 1 wurde behoben: Standardpflanzen sammeln die **ungekappte** Gain-Rohmenge pro Produkt, multiplizieren erst danach und begrenzen dann auf maximal einen Stack. Long-Überlaufschutz und Regressionstestquellen ergänzt, [Details](GOURD_GAIN_YIELD_2026-11-21.md). **Kein Build/JUnit/Minecraft-Lauf; ER-14 bleibt offen.**
- **ST-46, Dedicated-Server-Pre-Gate:** Kein weiterer belegter Netzwerk-/Classloader-Codefehler im statischen Review. `TG-04` der [v6-Suite](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v6.json) konkretisiert jetzt den dedizierten Core-Server **ohne JEI**, Clients ohne/mit optionalem JEI und separate Logs für beide Varianten. **Nur Testanleitung, keine Startfreigabe oder Ausführung.**
- **DOC-22, optionale HUD-Tests:** Auf Nutzerwunsch `UI-12` (Jade) und `UI-13` (Identify) in die aktuelle [v6-Suite](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v6.json) aufgenommen: **85 offene Fälle**. Separate Clientprofile, keine Add-on-Pflicht, Gen-Privatsphäre beachten; Identify-Integration weiterhin nicht als vorhanden behaupten. **Kein Test/Import ausgeführt.**
- **ST-47, HUD-Fix:** `CropInfoOverlay` verschwindet jetzt nicht mehr allein wegen installiertem Jade/WTHIT; ohne echte Integration muss die AgriCraft-Art-/Stufenzeile selbst erhalten bleiben. `UI-12`/`UI-13` berücksichtigen parallele Anzeigen und mögliche Überlappung. Keine fremden oder unanalysierten Genwerte in der Overlay-Zeile. **Ungetestet im Spiel.**
- **ST-48, HUD-Tastenschalter und Buchanleitung:** Umbelegbare Clienttaste (**aktuell F10**, siehe ST-49) schaltet die eigene Pflanzen-Art-/Stufenzeile um (nicht Jade/Identify); vierte DE/EN-Anleitungsseite im Saatgut-Journal ergänzt. `UI-14` in [v6 mit 86 Fällen](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v6.json) prüft Taste, Menüs, Umbelegung und Journal. **Nur Quell-/Sprachreview, kein Test freigegeben.**
- **ST-49, seltener belegte HUD-Taste:** Standard von **H auf F10** geändert; Spielsteuerung, vierte Journal-Seite und `UI-14` dokumentiert. Vorhandene eigene Belegungen bleiben Sache des Minecraft-Steuerungsprofils. **Keine Tests ausgeführt.**
- **ST-50, Journal als Tasteneditor:** Vierte Journal-Seite zeigt die aktuelle Client-Tastenbelegung und lässt sie per Klick + neuer Taste ändern; Esc bricht ab, Entf/Backspace hebt auf. Speicherung über Minecraft-Optionen (kein Journal-NBT), DE/EN-Text und `UI-14` angepasst. **Noch nicht gebaut oder getestet.**
- **DOC-23, JAR-Fingerabdruck im Sonntagsbericht:** Automatischer Codex-Kurzbericht nennt nun SHA-256 und Größe jedes frisch erzeugten Core-Gate-JARs; vierter Parser-Testquellfall vorbereitet. Das ersetzt weder Git-SHA noch Laufzeitbeleg. [Vorlauf-Anleitung](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md). **Kein Lauf freigegeben.**
- **DOC-24, externe Test-GUI v2.3 und Dateinamen:** [Aktualisierte Tester-Anleitung](test-tracker/README.md) dokumentiert ZIP inkl. Screenshots, Testlauf-Historie/Build-Vergleich, `suiteFingerprint` sowie verbindliche Namen für Suites, Lauf-ZIPs und Belege. Die bestehende v6-Testsuite bleibt unverändert kompatibel; kein Import, Test oder Build ausgeführt.
- **DOC-25, eingeklappte Testkarten:** [Neue v7-Sonntagssuite](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v7.json) hat weiterhin 86 Fälle mit identischen IDs/Schritten/Erwartungen/Commands, aber `schemaVersion: 2` und `summary` für alle Karten im Tracker v2.3. **v6 bleibt historisch unverändert**; v7 verwendet eine neue `suiteId`. Kein Import oder Testlauf durchgeführt.
- **DOC-26, Command-Blöcke für Tester:** [v8-Sonntagssuite](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v8.json) konvertiert alle **33** bisherigen Minecraft-Chat-Commands zu benannten Kopierblöcken mit `context` und Sicherheitsbeschreibung. **Befehlsinhalte und alle 86 Testfälle unverändert**; v7 bleibt für alte Ergebnisse erhalten, neue `suiteId`. Kein Import, kein Spiel- oder Techniktest ausgeführt.
- **ST-51, Journal-Scancode-Eingabe:** Tasten-Editor akzeptiert jetzt auch GLFW-Ereignisse mit unbekanntem Key-Symbol, aber gültigem physischem Scancode. Drei JUnit-Regressionen vorbereitet; [UI-14-Ergänzung und Grenzen](MAIN_MOD_VERIFICATION_CHECKLIST_2026-11-20.md). Kein Build, JUnit oder Spieltest ausgeführt.
- **ST-52, Ernte-Stackgrenzen:** Statischer Review bestätigt den bestehenden Ein-Stack-pro-Item-Pfad auch für Items mit Stackgröße 16; Regressionstestquellen für doppelte Enderperlen-Produkte und Null-Multiplikator ergänzt. [Prüfliste](MAIN_MOD_VERIFICATION_CHECKLIST_2026-11-20.md). **Keine Build-/Testausführung; ER-14 offen.**
- **ST-53, doppelte Pflanzen-IDs im JEI-Snapshot:** Öffentliche `PlantConditionsView`-Listen und damit dekodierte Netzwerkpakete verweigern jetzt doppelte Pflanzen-IDs vollständig. Zwei JUnit-Regressionen vorbereitet, [Prüfliste](MAIN_MOD_VERIFICATION_CHECKLIST_2026-11-20.md); `UI-11i` bleibt offen. Keine Tests ausgeführt.
- **ST-54, Admin-Befehl lokalisiert:** `/cropgenetics harvestmultiplier` gibt Status, Config-Ursprung und Setzen/Zurücksetzen jetzt in DE/EN aus; Berechtigungen und temporäre Wirkung unverändert. Sprach-Vertragstestquelle ergänzt, [Prüfliste](MAIN_MOD_VERIFICATION_CHECKLIST_2026-11-20.md). **Kein Testlauf.**
- **ST-55, Testseed-Rückmeldungen:** Der Operator-Befehl meldet Erfolg und Fehler nun in DE/EN; Ablehnungen verwenden `sendFailure`, ohne eine Saatgut-/Rechteänderung. Sprach-Vertragstest vorbereitet, [Prüfliste](MAIN_MOD_VERIFICATION_CHECKLIST_2026-11-20.md); `ER-15` offen. Kein Build/JUnit/Minecraft-Test.
- **DOC-27, klarere Gate-Beleglage:** Codex-Kurzbericht hebt fehlende JUnit-/JAR-Nachweise, übersprungene Tests und fehlerhafte Läufe als Warnungen hervor – auch bei Exitcode 0. Drei zusätzliche Parser-Testquellen vorbereitet, [Sonntags-Vorlauf](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md). **Keine Ausführung/Freigabe.**
- **DOC-28, Commit im Gate-Bericht:** Startmanifest wird nun mit Git-Commit, Branch, Java und Core-only-Umfang im Bericht ausgewiesen; fehlende/ungültige Provenienz erzeugt Warnungen. Zwei Parser-Testquellen vorbereitet, [Vorlauf](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md). Kein Test ausgeführt.
- **DOC-29, CodeQL-Workflow:** [Master-Fehler und vorbereitete Korrektur](CODEQL_WORKFLOW_DIAGNOSIS_2026-11-21.md): Alte CodeQL-v1-Action scheitert vor Analyse mit 403; auf Integrationsbranch v4, Permissions und build-freie Java-Analyse vorbereitet. **Kein Master-Merge, kein CI-Lauf; separate Freigabe bleibt erforderlich.**
- **ST-56, JEI-Protokollrahmen:** `PlantConditionsWire.encode` prüft das 256-KiB-Budget jetzt zusätzlich nach Fertigstellung des gesamten Frames; Testquelle für leeren Versionsrahmen ergänzt. Defensiver Quellcheck, **kein Lauf und keine bestätigte Fehlerbehebung**. Siehe [Hauptmod-Prüfliste](MAIN_MOD_VERIFICATION_CHECKLIST_2026-11-20.md).
- **DOC-30, vorbereitete F0/F1-Testfelder:** [Optionales Vanilla-1.21.1-Datapack](SUNDAY_CORE_FIELD_DATAPACK_2026-11-22.md) legt später auf ausdrücklichen Befehl bewässerte Bodenflächen für Basis-/Kreuzungstests an. **Destruktiv für das Zielterrain**, nur in neuer Wegwerf-Testwelt mit Backup; keine automatische Crop-/Genom-Erzeugung. **Nicht installiert oder ausgeführt; Sonntagstest weiter gesperrt.**
- **DOC-31, F2/F3 ergänzt:** Dasselbe [Testterrain-Datapack](SUNDAY_CORE_FIELD_DATAPACK_2026-11-22.md) bereitet jetzt auch ein getrenntes Erntefeld und farbige Analyzer-/Chest-Standortmarkierungen vor; F0/F1 bleiben an denselben relativen Koordinaten. Ausdehnung bis X+173, nur Wegwerf-Testwelt mit Backup; **keine Modgeräte/Seeds gesetzt, keine Ausführung.**
- **DOC-32, selektive Feldvorbereitung:** [Dieselbe Bauhilfe](SUNDAY_CORE_FIELD_DATAPACK_2026-11-22.md) bietet jetzt `build_f0_f1` und `build_f2_f3` separat; der alte Gesamtbefehl bleibt erhalten. Gleicher Anker zwingend, erneutes Bauen überschreibt Testpflanzen/-geräte im Zielgebiet. **Keine Minecraft-Ausführung/Freigabe.**
- **ST-57, normale Ernte ohne AIR-Phantomdrop:** `CropHarvest.products` ignoriert jetzt `minecraft:air` in Datapack-Produktlisten; JUnit-Quellfall für AIR plus echtes Produkt geschrieben. Keine Balanceänderung und **keine Testausführung**. Siehe [Hauptmod-Prüfliste](MAIN_MOD_VERIFICATION_CHECKLIST_2026-11-20.md).
- **ST-58, JEI-Regel-IDs validiert:** Die öffentliche `PlantConditionsView.Entry` weist ungültige Pflanzen-/Seed-IDs und doppelte Seed-Links bereits bei der Konstruktion zurück; das wirkt auch für dekodierte Netzwerk-Snapshots. JUnit-Quellen angepasst/ergänzt, **keine Ausführung**; `UI-11i` offen. Siehe [Hauptmod-Prüfliste](MAIN_MOD_VERIFICATION_CHECKLIST_2026-11-20.md).
- **DOC-33, Sonntag-Einstieg bereinigt:** [Runbook](SUNDAY_CORE_TEST_RUNBOOK_2026-11-22.md) und [F0–F5-Aufbauplan](SUNDAY_CORE_TEST_FIXTURES_2026-11-22.md) verweisen jetzt eindeutig auf die aktuelle [v8-Testsuite mit 86 Fällen](test-tracker/AgriCraft-Core-Sonntag-2026-11-22-v8.json), inklusive neuer ER-/UI-Fälle, ZIP-Backup und Versionsgrenzen. Alte v1–v7 bleiben Historie; **kein Import oder Testlauf**.
- **DOC-34, Codex-Handoff abgeglichen:** [Automatischer Vorlauf](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md), [Triage](CODEX_TEST_TRIAGE_POLICY_2026-11-22.md) und [historischer Tracker-Leitfaden](MANUAL_TEST_TRACKER.md) nennen ebenfalls v8/86 statt der früheren v5/79 oder 30er-Testdatei. **Codex-Vorlauf und manueller Test erfordern weiterhin getrennte ausdrückliche Freigaben.**
- **ST-59, Stufen-Sync-Rollback:** `CropSticksBlockEntity.syncState` stellt bei verweigertem oder nicht übernommenem Blockupdate auch `TotalGrowthStages` zurück; [GE-10/ER-09-Sonderfall](SUNDAY_CORE_TEST_FIXTURES_2026-11-22.md) für kontrollierte Weltkopie präzisiert. **Nur statischer Fix, kein Testlauf.**
- **DOC-35, v8-Befehlsaudit:** Die [33 Kopierbefehle und ihre OP-/Inventarvorbedingungen](SUNDAY_V8_COMMAND_STATIC_AUDIT_2026-11-21.md) sind statisch gegen den Hauptmod-Befehlsbaum abgeglichen; ungültige `ER-15`-Formen bleiben absichtliche Negativtests. **Keine Testausführung und keine Änderung an v8.**
- **DOC-36, Sonntags-Startblocker:** Die [Codex-Vorlauf-Anleitung](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md) enthält jetzt eine belegbasierte Start-/Blocker-Matrix (kein Wrapper in `neoforge-port/`; im Root nur der alte Forge-Gradle-7.4-Wrapper, PC-/Java-/Gradle-Verfügbarkeit offen, v8-Testwelt und Sonderprofile unbestätigt). **Keine Tests, Installationen oder automatische Freigabe.**
- **DOC-37, Abschlussaudit zum Sonntag-Vorlauf (21.11.):** [Statische Abschlussprüfung und Codex-Kurzstart](CODEX_SUNDAY_AUTOMATED_CORE_GATE_2026-11-22.md) zu GitHub-Stand `79615078`, Java-/Gradle-Voraussetzungen, beiden gesperrten Startern, P0/P1-Triage, Parser-Beleglage und **v8 mit 86 eindeutigen Fällen/33 Kopierbefehlen** ergänzt. Lokaler SHA-Abgleich mit GitHub, tatsächliche Umgebung, Abhängigkeiten und Testfreigabe bleiben **Sonntags-Blocker**. Keine Builds, Tests, Simulationen oder NBT-Strukturen verändert.

## Dokumentenwegweiser
- [Hauptmod-Testgate](MAIN_MOD_TEST_GATE_2026-11-19.md) – Testaufbau und Prüfverfahren.
- [Sonntags-Testabend](SUNDAY_CORE_TEST_RUNBOOK_2026-11-22.md) – Reihenfolge, Stoppsignale und Ergebnis-Nachweise für den gemeinsamen Core-only-Lauf.
- [Multiplayer-/Inventar-Testfälle](MULTIPLAYER_INVENTORY_TEST_CASES_2026-11-19.md) – MP-01 bis MP-23.
- [Integration/Kompatibilität – historische Übergabe](INTEGRATION_COMPATIBILITY_HANDOFF_2026-11-19.md) – technische Entscheidungsdetails, Pam/Farmer's und ältere Commits.
- [Projektstatus – historisches Entwicklungsjournal](PROJECT_STATUS.md) – ältere Änderungen und Testergebnisse.
- [Manueller Test-Tracker](MANUAL_TEST_TRACKER.md) – Bedienung des externen Testtools.

## Dokumentationsumstellung: Fehlerquellen-Hinweis
- **Änderungspaket 20.11.2026:** Einführung dieser Kurzdatei und `AGENTS.md`, zunächst **ohne** Löschen oder Umschreiben der alten Dokumentation.
- **Einführungskommit AGENTS.md:** `d4b0f4e5a0c18e49d4b2191fd891d5f6dbcee19e`. Den Commit dieser Kurzdatei in der Git-Historie über den Betreff `docs: add fast-start guide for new chats` finden.
- Bei abweichender Assistenzentscheidung, übersehener Aufgabe oder falschem Wiedereinstieg **auch diese beiden Commits als mögliche Ursache prüfen** und mit dem Stand davor vergleichen. Keine Behauptung, dass diese reinen Dokumentationsänderungen einen Minecraft-Laufzeitfehler verursachen.
- Ältere Dokumente und Git-Historie bleiben als Rückfalloption erhalten.
