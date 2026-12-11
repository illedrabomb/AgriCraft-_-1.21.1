# AgriGenesis – zentrale Roadmap
Stand: 2026-12-09. Ziel: Minecraft 1.21.1 / NeoForge. Nutzer meldet 1.0 veröffentlicht; exakten Release-Commit und Artefakte noch abgleichen. Diese Liste bündelt offene Wünsche, Prüfaufträge und zurückgestellte Ideen; keine automatische Build-/Testfreigabe.

## Verbindliche Nutzerpriorisierung für 1.1 (09.12.2026)
- P1 (Pflicht): R02, R03, R09.
- P2 (soll): R01, R04, R06, R07, R10, R27.
- P3: keine.
- Unentschieden: R16, R28.
- Raus (nicht für 1.1, im Backlog behalten): R05, R08, R11–R15, R17–R26.
- R08 ist als separates Arbeitspaket zurückgestellt. Die für R06/R07 erforderliche Mindestvalidierung bleibt eine offene Freigabefrage; keine Tests ohne Nutzerfreigabe und keine ungetestete Funktion als geprüft kennzeichnen.
- Keine neue Add-on-Entwicklung für 1.1 eingeplant. R16 ist nicht freigegeben, bis entschieden.
- Bestehendes Journal bleibt unverändert; zwei neue Bücher parallel (Patchouli und eigenes Vanilla-Buch), insgesamt drei Buchvarianten. Diese Nutzerpräzisierung hat Vorrang vor älteren Migrationsideen im Buch-TODO.
- Die folgenden fachlichen Abschnitte bleiben als Quellen- und Aufgabenstruktur erhalten; die expliziten Prioritätsmarkierungen haben Vorrang.

## Buch, Wasserbeete, Genetik und neue Add-ons
### Buch und Tutorials
- [ ] R01 [P2] Zusätzliches Patchouli-Buch parallel zum neuen eigenen Vanilla-Buch entwickeln: Kompatibilität, Gestaltung, Übersetzungen, Abhängigkeit und Paketgröße prüfen.
- [ ] R02 [P1] Bestehendes Journal unverändert parallel erhalten; neues Buch separat entwickeln, Entdeckungen und verdeckte Rezepte ohne Informationsleck oder Datenverlust behandeln.
- [ ] R03 [P1] Zwei neue Bücher gleichzeitig entwickeln: Patchouli-Buch und eigenes Vanilla-Buch auf Grundlage des aktuellen Designs. Bedienung/Bilder vergleichen; keine Ablösung oder Migration des bestehenden Journals für 1.1.
- [ ] R04 [P2] Mehrere mögliche Kinder pro Elternpaar erklären; Chancen nur korrekt unter Bedingungsfiltern und sequentieller Prüfung darstellen.
- [ ] R05 [RAUS – später] Ponder-Unterstützung prüfen (Nutzer nennt „Pownder“; genaue Bezeichnung und Umfang bestätigen).
- [ ] R28 [UNENTSCHIEDEN] Experimenteller Analyzer als per Config freischaltbares Kreativ-Item mit drei oder vier Buch-Slots für parallele Buchtests. Während der Entwicklung dauerhaft verfügbar (Entwicklungsprofil aktiviert); regulären Analyzer unverändert lassen. Slotzahl, Config-Typ, genaue Analyse-/Synchronisationslogik und Priorität noch festlegen.
Quelle: Nutzerpräzisierung 09.12.; [Buch-TODO](TODO_V1_1_BOOK.md), Nutzerauftrag 09.12.

### Wasserbeete
- [ ] R06 [P2] Gefüllte Beete bewässern Boden im Radius 1; leere nicht.
- [ ] R07 [P2] Betroffene Bodenarten/Höhen, Vanilla-Acker und Bodenchemie definieren.
- [ ] R08 [RAUS – später] Randbereich, Entleeren und unabhängige Wasserquellen testen.
- [ ] R09 [P1] Pflanzen in Beetvertiefung rendern; Crop-Stick-Gameplay unverändert; verschiedene Formen und Füllstände prüfen.
- [ ] R10 [P2] Leeres feuchtes Beet für Erdbeeren u.a. gestalten; Stroh als Idee, Material/Bedienung/Wirkung offen, nicht automatisch bewässernd.
Quelle: [Wasserbeet-TODO](TODO_V1_1_WATER_BED.md).

### Genetik
- [ ] R11 [RAUS – später] Drei Mehrfach-Elternpaare prüfen; bewusste Mehrfachregel vs. eindeutige Paare vs. gewichtete Auswahl entscheiden; Rezeptgraph und Erreichbarkeit vor Änderung prüfen.
Quelle: [Mutations-Audit](MULTI_OUTCOME_MUTATIONS_AUDIT_2026-12-08.md).

### Neue Add-ons
- [ ] R12 [RAUS – später] Create: Umfang und APIs klären, separate JAR; Ernte/Automation als Prüfidee, nicht beschlossene Mechanik.
- [ ] R13 [RAUS – später] Mystical Agriculture: Umfang, Pflanzen, Wachstumsregeln und Balancing klären, separate JAR.
Quelle: Nutzerauftrag 09.12. Keine Fremdmod-Pflichtabhängigkeit im Core.

## Historische Wünsche – Status gegen 1.0 prüfen
- [ ] R14 [RAUS – später] MineColonies-Add-on (historisch hohe Priorität nach Pam).
- [ ] R15 [RAUS – später] Pam HC2-Kompatibilität und bestehendes Add-on weiter prüfen; keine Baum-/Setzlingsgenetik.
- [ ] R16 [UNENTSCHIEDEN] HC1-HC2-ID-Migration: historische Kandidaten, keine automatische Item-Ersetzung ohne Nachweis.
- [ ] R17 [RAUS – später] Saatgutmodelle/Texturen, insbesondere Beeren und Originalitem-Identität.
- [ ] R18 [RAUS – später] Crop-Stick-Geometrie (vier erkennbare Stäbe, normal/doppelt).
- [ ] R19 [RAUS – später] JEI-Pflanzbedingungen, Pflanzablehnungsgründe, Command-Autovervollständigung und genetisches Stacking (gleiche Art/Gene auch bei anderen Eltern): frühere Nutzeranforderungen, keine bestätigten offenen Bugs.
- [ ] R20 [RAUS – später] Multiplayer- und Mod-Kompatibilitätsregression, historische offene Testfälle gegen neuere PASS-Belege abgleichen.
Quellen: [Projektstatus](PROJECT_STATUS.md), [Add-on-Plan](ADDON_EXTRACTION_PLAN_2026-11-19.md), [Schnelleinstieg](AI_START_HERE.md), verfügbare Projektchat-Zusammenfassungen vom 17.–22.11.

## Später / nicht fest für 1.1 zugesagt
- [ ] R21 [RAUS – später] Optionale Jahreszeiten (z.B. Serene Seasons).
- [ ] R22 [RAUS – später] Weitere Bewässerungssysteme.
- [ ] R23 [RAUS – später] Gewächshäuser.
- [ ] R24 [RAUS – später] Farmer's Delight: weitere Funktionen, insbesondere nativer Reis, historisch sehr niedrige Priorität.
Quellen: [Projektstatus](PROJECT_STATUS.md), [Add-on-Plan](ADDON_EXTRACTION_PLAN_2026-11-19.md).

## Infrastruktur und Release-Nachweise (separat)
- [ ] R25 [RAUS – später] Ponytail: Lizenz prüfen, projektspezifisch installieren, AGENTS ergänzen, Codex-Erkennung testen/dokumentieren; keine globale Installation.
- [ ] R26 [RAUS – später] Automatische Agenten-/Tracker-Anbindung (historischer README-Stand; aktuellen Stand prüfen).
- [ ] R27 [P2] Release-Check: experimentellen Analyzer in ausgelieferter Standard-Config auf false setzen und deaktivierten Zustand prüfen. Asset-Herkunft, Release-Commit/Hashes und Spielprüfung nach Namespace-Wechsel abgleichen; keine bereits bestandenen Tests ohne Grund wiederholen.
Quellen: TODO.md und README.md auf master, [Schnelleinstieg](AI_START_HERE.md).

## Pflege
Diese Roadmap ist die zentrale Aufgabenübersicht. Codex und ChatGPT sollen neue Nutzerwünsche hier mit ID, Quelle, Zielversion und Status ergänzen; Fachdokumente behalten Details. Erledigt nur mit Nachweis markieren, historische Wünsche nicht ungeprüft als Bugs behandeln. Keine Builds/Tests ohne Freigabe. Unterversionen und Reihenfolge innerhalb 1.1.x noch nicht festgelegt; Prioritäten gemäß Nutzerentscheidung oben. Weitere frühere Chats waren nur als begrenzte Zusammenfassungen verfügbar; Vollständigkeit nicht garantiert. Vorschläge ohne Nutzerfreigabe ausdrücklich kennzeichnen.

## Entwicklungsfortschritt
- R28 begonnen: isolierte Vier-Buch-Slot-Traversierung und drei nicht ausgeführte JUnit-Fälle. Noch keine Spielintegration. [Technischer Plan](EXPERIMENTAL_BOOK_DEVELOPMENT.md).

- R28: portables Kreativ-Item, separates Menü/GUI und Entwicklungsconfig ergänzt; bisher nur bestehende Journale akzeptiert. Build und Spielprüfung offen.

- R28: auf Nutzerwunsch portables Werkzeug durch platzierbaren Block mit persistentem Inventar ersetzt; Build/Spielprüfung offen.

- R02/R03/R28: gemeinsame Forschungsdaten und Adapter sowie erstes neues Vanilla-Forschungsjournal implementiert; provisorische Artenliste, Patchouli und finales Layout offen.

- R01: Patchouli-Item und zweisprachige Buchressourcen angelegt; native GUI und dynamischer Stack-Kontext noch offen. Keine Pflichtabhängigkeit.

- R03/R04: Nutzerwunsch bildlastige Bücher; Vanilla-Prototyp als Doppelseite mit großen Item-Illustrationen und grafischen Kreuzungen, Patchouli-Grundlagen mit Spotlight-Seiten. Weitere Pflanzenbilder, Wachstumsstadien, Anbausymbole und Multi-Outcome-Grafik offen.

- R03/R04: bestätigtes Ziel-Layout: klassische Doppelseite, links Pflanzenbild/Wachstumsstadien/alle Eigenschaften/alle Ernteprodukte mit Itembildern, rechts alle freigeschalteten Kreuzungen mit Bedingungen, mindestens 2–3 vollständige Karten bei üblicher GUI-Größe, Scrollen statt Verkleinern. Für beide neuen Bücher; Original unverändert. Erste responsive Scrollansicht und Server-Bedingungen umgesetzt, Ziel noch nicht vollständig erreicht.

- R03: deklarierte Ernteprodukte und Stufen aus Server-Snapshot (Wire v3), GUI mit Produktbildern und Basiswerten. Effektive Ernte inkl. Sonderpfade, Wachstumsbilder und Netzwerkprüfung offen.

- R03: reife Pflanzenillustration und nummerierte Wachstumsbilder aus Crop-Sticks-Atlastexturen im Vanilla-Buch/Fallback. 3D-Geometrie, Tints und Frucht-Sonderdarstellung noch offen.

- R04: Elternpaar-Gruppierung mit separaten freigeschalteten Ergebnissen und Bedingungen umgesetzt; getrennte Regelvarianten desselben Kindes und Sichttest offen.

- R03/R04: klick-/ziehbare Scrollleisten und Namens-Tooltips im neuen Vanilla-Buch/Fallback implementiert; Sicht- und Eingabetests offen.

- R04: kompakte Ergebnisbedingungen mit anklickbarer Vollansicht; getrennte Mutationsregelvarianten und Sichtprüfung der Kartendichte offen.

- R04: getrennte Darstellung der vom Server gelieferten Mutationsregelvarianten, mutationsspezifische Feuchte/Fluid-Regeln auch kompakt. Registry-/Sichtprüfung offen.

- R03: mehrzeilige Wachstums- und Erntetooltips mit Basiswerten implementiert; Sichtprüfung offen.

- Neuer 1.1-Auftrag: Jade, WTHIT und natives Crop-Stick-HUD zeigen Pflanzenname/Wachstum und nur bei analysiertem Seed Growth/Gain/Strength, sonst Nicht analysiert. Gemeinsame Präsentationslogik implementiert. Tests: leer, unanalysiert, analysiert, Handanalyzer, neu gekreuzt, Multiplayer, optionale Mods einzeln und zusammen. Kein Build/Test.

- Crop-Stick-HUD: Saatgut-Icon aus serverseitig synchronisiertem Artenkatalog, generischer Genetic Seed als Fallback. Kein OriginalSeed-NBT übertragen; Icon repräsentiert Art, nicht historische Herkunft. Jade/WTHIT Item-Elemente noch API-seitig zu prüfen. Kein Build/Test.

- Release-Dokumentation 1.1: Jade und WTHIT (WAILA) ausdrücklich im öffentlichen Wiki und in der CurseForge-Modbeschreibung als optionale Integrationen aufführen. Pflanzenname, Wachstumsstadium, Analysestatus und Growth/Gain/Strength nur bei analysierten Pflanzen dokumentieren. Saatgut-Icons erst nach Implementierung und Prüfung der jeweiligen Integration bewerben. Vor Veröffentlichung Spieltests abschließen; öffentliche Texte erst mit bestätigtem Funktionsumfang aktualisieren.

## Neues Vorhaben – Patchouli-Einstiegsbuch (1.1.x)
- Eigenständiges optionales Lehr-/Questbuch neben beiden neuen Forschungsbüchern und dem unveränderten Originaljournal. Priorität noch festzulegen.
- Kapitel: Crop Sticks und Saatgut, Standortbedingungen, Analyzer und Genetik, Kreuzungen, gezielte Züchtung, Forschungsbücher, besondere Beete und Pflanzenbedingungen.
- Bebilderte Anleitungen, echte Rezeptseiten und kleine praktische Aufgaben; DE/EN. Inhalte anhand tatsächlicher Mechaniken prüfen.
- Zunächst statischer Leitfaden; optionale automatische Fortschrittserkennung über Advancements separat prüfen. Keine Questbelohnungen oder Pflichtprogression ohne Freigabe.
- Kein Forschungsdatenträger, kein Analyzer-Buchslot erforderlich; keine unbekannten Mutationsrezepte offenlegen. Patchouli bleibt optional.
- Status: Konzept; native Patchouli-API und Implementierung offen. Kein Build/Test.

- Farmer's Guide: erste eigenständige Patchouli-Ressourcen DE/EN angelegt, ohne Java-Abhängigkeit oder eigene Itemregistrierung. Bucherzeugung, Übersetzungen und Ressourcenladen mit/ohne Patchouli prüfen; kein Build/Test. Weitere Kapitel offen.

- Farmer's Guide: sechs weitere DE/EN-Einträge zu Crop Sticks, Standort, Analyse, Kreuzung, Journal und HUD; drei Rezeptseiten mit im Repository vorhandenen Rezept-IDs. Keine Fortschrittsautomatik. Ressourcenformat, Item-IDs und Inhalte im Spiel prüfen; kein Build/Test.

- Farmer's Guide: DE/EN Kapitel gezielte Züchtung und Fehlerbehebung (Wachstum, Kreuzung, fehlende Genwerte) ergänzt. Praktische Vergleichsaufgabe ohne garantierten Zuchterfolg. Spezielle Beete erst nach Mechanikprüfung dokumentieren. Kein Build/Test.

- Farmer's Guide: sechs zusätzliche praktische Aufgaben DE/EN für die vorhandenen Einführungskapitel; manuelle Selbstkontrolle, keine automatischen Questtrigger. Aufgaben und Ressourcen im Spiel prüfen. Kein Build/Test.

- Farmer's Guide: DE/EN schematische A–X–B-Anordnung als Textseite ergänzt. Eigene Bilddatei und Prüfung der tatsächlichen Kreuzungsregeln weiterhin offen; kein Build/Test.

- Farmer's Guide: eigene PNG-Skizze des Kreuzungsbeets und zweisprachige Patchouli-Bildseite hinzugefügt. Darstellung und Bildskalierung im Spiel offen.

- Farmer's Guide: PNG-Skizzen für einfache/doppelte Crop Sticks und exemplarisches Pflanzenwachstum, DE/EN Bildseiten. Keine tatsächlichen Modellrenders; Skalierung im Spiel offen.

- Farmer's Guide: einzelne bebilderte Genwert-Einträge und Analyse-Vorher/Nachher-Seite DE/EN ergänzt. Eigene Analyzer-Grafik weiterhin offen; keine festen Vererbungswahrscheinlichkeiten. Kein Build/Test.

- Forschungsbücher: unveränderlicher ResearchBookSnapshot pro Öffnung eingeführt und Vanilla-GUI angebunden. Test für unabhängige Snapshots und unbekannte Mutationsergebnisse ergänzt, nicht ausgeführt. Native Patchouli-Anbindung offen.

- Experimenteller Analyzer: explizit leeres BlockEntity-UpdateTag für Chunk-Watcher; persistente Inventardaten bleiben unverändert. Serverseitiger Analyse-Aufruf beim Einlegen analog zum normalen Analyzer. Multiplayer-Sichtbarkeit und Menü-Synchronisation prüfen; kein Build/Test.

- Experimenteller Analyzer: Shift-Klick-Routing für Seeds, Bücher und Rücktransfer ins Spielerinventar ergänzt. Volle Slots, Teiltransfer, Analyse beim Merge und Client/Server-Synchronisation prüfen; kein Build/Test.

- Experimenteller Analyzer: farblich getrennte Analysefläche, nummerierte Buchplätze und Genwertanzeige für analysierte Seeds ergänzt. Layout/Übersetzungen und Skalierung im Spiel prüfen; kein Build/Test.

- R09: Pflanzenrenderer auf leeren und gefüllten Water Pads um 8/16 Block abgesenkt, einschließlich internem Kürbis/Melonenfruchtmodell. Blockposition, Crop-Stick-Modell und Gameplay unverändert. Sichtbarkeit unter Wasser, Licht und Frustum-Culling im Spiel prüfen; kein Build/Test.

- R06/R07 Teil 1: reversible AgriGenesis-Feuchtigkeitswirkung mindestens WET für sechs explizite Vanilla-Bodentypen, acht Nachbarn auf gleicher Höhe, nur gefüllte Pads, keine Chunkloads oder gespeicherten Overrides. Vanilla-Farmland-MOISTURE-Anbindung noch offen. Radius/Diagonalen und Bodenauswahl vor Release bestätigen; kein Build/Test.

- R06/R07 Teil 2: gefüllte Water Pads setzen benachbarten Vanilla-Acker bei Platzierung und alle 20 Ticks auf MOISTURE=7; RandomTick startet ältere Pads ohne geplanten Tick. Keine Flüssigkeit, keine Erdumwandlung, keine Chunkloads. Nach Entleerung normale Vanilla-Trocknung. Zwischenzeitliche Vanilla-Trocknung, hohe randomTickSpeed, Altwelten und Performance prüfen. Kein Build/Test.

- R10 Vorbereitung: separates Strohfüllungsmodell (8–12/16 Höhe, Vanilla-Heutexturen) hinzugefügt, noch nicht an Blockstate gebunden. Vorschlag: DAMP wie leeres Beet, keine Bewässerung, Pflanzenbasis auf 12/16. Materialverbrauch, Rückgewinnung und Bedienung noch festlegen. Keine Add-on-Änderung, kein Build/Test.

- Nutzerkorrektur: leeres Beet DRY statt DAMP; Strohbeet DAMP, gefülltes Beet WATERY. Leeres Beet in Bodenprofil und Normalisierung korrigiert. Strohbeet weiterhin in Vorbereitung; bestehende Tests und Dokumentation auf alte DAMP-Annahmen prüfen.

- R10: Strohbeet als Block straw_pad registriert, Modell, DAMP-Profil, farmland_soils und Pflanzenversatz -0.25 ergänzt; Eimerinteraktion blockiert. Noch keine Survival-Bedienung, Loot, Kollisionsanpassung oder Übersetzung; kein Build/Test.

- R10 Bedienung: 1 Weizen auf leeres Beet, Shift-Rechtsklick mit leerer Hand auf Strohbeet zur Rückgewinnung; Creative ohne Materialtausch. Vorhandene Bodenchemie und deklarierter Pflanzboden geprüft. Keine Prüfung sämtlicher Feuchtigkeitsanforderungen beim Wechsel; Loot, Crop-Stick-Interaktionspriorität, Kollisionsform und Tests offen.

- R10: Strohfüllung erhält Kollisionshöhe 12/16, Abbau gibt Erde und einen Weizen zurück (Explosionen mit Vanilla-survives_explosion), DE/EN Blockname ergänzt. Creative-Abbau und Interaktionspriorität noch prüfen; kein Build/Test.

- Statische Review: Weizen durch Crop Sticks nur mit Shift als Füllmaterial behandeln. Beetwechsel bei belegten Crop Sticks vorläufig gesperrt, bis prospektive Feuchtigkeitsprüfung vorhanden ist. Kein Build/Test.

- Review Materialtransaktion: bestehende Tests auf DRY und vier Bodentypen angepasst, neuer Stroh-Zyklus-Test für unveränderte Säure/Nährstoffe. commitTransfer zahlt erst nach Speicherung; Fehler nach Blockwechsel wirft weiterhin Exception, keine atomare Rollback-Garantie. Creative→Survival und reale Interaktionen offen. Tests nicht ausgeführt.

- Transaktionsreview: Wasser- und Strohwechsel verwenden Rollback bei abgelehnter Bodenpersistenz nach verifiziertem Blockwechsel. Kein Materialtausch bei Fehler. Rollback stellt Block und effektive Chemie wieder her, nicht zwingend ursprüngliche Override-Abwesenheit; keine Garantie gegen Exceptions, Seiteneffekte oder fehlgeschlagenen Rollback. Regressionstest ergänzt, nicht ausgeführt.

- Beet-Testplan: docs/TEST_PLAN_V1_1_BEDS.md (25 manuelle Fälle, nicht ausgeführt).

- Farmer's Guide: DE/EN Kapitel zu drei Beettypen mit Item-Spotlights und praktischer Aufgabe. Eigene Beetgrafik und Ingame-Layoutprüfung offen.

- Farmer's Guide: zwei eigene schematische PNG-Grafiken für Beetvarianten und Bewässerungsradius in DE/EN eingebunden. Darstellung im Spiel offen.

- R01–R04/R28: gemeinsamer [Buch-Testkatalog](TEST_PLAN_V1_1_BOOKS.md) mit 40 Fällen vorbereitet; alle NOT RUN, keine Freigabe. Native Integration implementiert, Laufzeitvalidierung offen.

## Aktueller konsolidierter Stand
Siehe [1.1-Entwicklungsstand und Restarbeiten](V1_1_READINESS.md). Historische Einträge oben sind chronologische Nachweise, nicht aktuelle offene Aufgaben. 65 manuelle Testfälle vorbereitet, keine ausgeführt. Nutzerpriorisierung unverändert.

- WTHIT: Saatgut-Icon neben Pflanzenname/Stufe implementiert; gemeinsame Disclosure-Regeln unverändert. [HUD-Testplan](TEST_PLAN_V1_1_HUD.md), keine Laufzeitprüfung. Wiki/CurseForge erst nach Bestätigung aktualisieren.

## Gießkannen-Kompatibilität (P2, 1.1.x)
- Nutzerauftrag 09.12.2026: NotTyzo Watering Cans beschleunigt Crop-Stick-Wachstum nicht. Allgemeinen Kompatibilitätspfad untersuchen; Singleplayer und Multiplayer prüfen. [Analyse und Testplan](TODO_V1_1_WATERING_CANS.md). Status: offen, genaue Fremdmod-Version und Aufruf nicht verifiziert; keine Implementierung oder Tests.

- Gießkannen P2: Nutzer-JAR statisch bestätigt; optionales separates Add-on für intern 1.0.6 implementiert. Allgemeine Kompatibilität mit anderen Mods offen. [Details und CAN-Nachtests](TODO_V1_1_WATERING_CANS.md).

## Version 1.1.1: Forschungsbücher

- Die zwei neuen Forschungsbücher (Vanilla und Patchouli) sind für 1.1 aus Creative-Inventar und JEI ausgeblendet und nach Nutzerentscheidung nun für 1.1.1 vorgesehen. Bestehende Items und Daten bleiben registriert. Vor 1.1.1 Buchanzeige, Kreuzungsrezepte, unabhängige Entdeckungen und Verwendung im normalen Analyzer erneut prüfen. Das bisherige Saatgutjournal bleibt für 1.1 verfügbar. Während der 1.1.1-Tests bleiben die neuen Bücher nur über Creative und Befehle zugänglich; Herstellungsrezepte erst später ergänzen.

## Version 1.1.1: Beet erklären – Buch und JEI

- Für das Forschungsbuch und die JEI-Infoseite dieselbe leicht verständliche Anleitung ergänzen, inklusive deutscher und englischer Texte. Die Anleitung soll im Spiel über das Beet erreichbar sein und weder ein erfundenes Rezept noch das Forschungsbuch für 1.1 voraussetzen.
- Auf Acker mit einer Schaufel ein leeres Beet erzeugen. Das leere Beet ist trocken; mit einem Wassereimer wird es zum Wasserbeet, mit einem leeren Eimer wird es entleert. Ein volles Wasserbeet bewässert die acht direkt angrenzenden Ackerblöcke auf gleicher Höhe.
- Alternativ Weizen in ein leeres Beet legen, um es mit Stroh zu füllen; mit leeren Händen und Shift wieder entfernen. Bei belegten Crop Sticks bleibt Stroh gesperrt. Ein Wasserwechsel unter einer Pflanze wird gesperrt, wenn die Pflanze auf dem neuen Boden nicht zulässig wäre.
- Crop Sticks auf dem Beet platzieren und eine geeignete Pflanze einsetzen: trockenes, strohgefülltes und wassergefülltes Beet haben unterschiedliche Feuchtigkeit. Pflanzen mit eigenen Anforderungen prüfen diese; bei fehlender Feuchtigkeitsregel gelten auf Beeten feuchte Bedingungen als Standard. Standort, Licht und andere Regeln können ebenfalls wichtig sein.
- Für 1.1.1 die tatsächlichen Interaktionen und Texte an der dann aktuellen Implementierung sowie im Spiel gegenprüfen; insbesondere Spezialpflanzen und die Platzierung von Crop Sticks auf allen drei Füllungen. Keine im Spiel bereits vorhandene Anleitung behaupten.

## 1.1.1: Gießkanne und Kreuzungen

- Nutzerwunsch: Gießen soll auch zusätzliche Kreuzungsversuche auf leeren doppelten Crop Sticks auslösen. Es gelten weiterhin vorhandene Wachstumsbedingungen, Wahrscheinlichkeiten und Wasserkosten. Der bestehende Drosselfaktor bleibt zunächst aktiv. Ein-Eltern-Ausbreitung ist Teil desselben normalen Ticks und kann ebenfalls beschleunigt werden. Praktisch mit/ohne Gießkanne, leeren einfachen Sticks, gültigen/ungültigen Eltern und reifen Pflanzen prüfen. Keine Erfolgswahrscheinlichkeit oder Dauer behaupten, bevor diese im Spiel gemessen wurde.

## 1.1.1: Samenharke und Create

- Harke in der Hauptmod zum Entnehmen des genetischen Samens bei erhaltenen Crop Sticks; Rezept und Haltbarkeit vorhanden. Spieltest und eigenes Harken-Icon offen.
- Separates Create-Add-on für automatische Ernte vorbereitet; Create 6.0.10 und ein isolierter Serverstart überprüft. Echter Ernteversuch und Schutz vor Verlust/Duplikaten bei vollem Lager, unreifen Pflanzen, Saatdaten und Kürbissen noch offen. Keine Pflanzautomation behaupten.
