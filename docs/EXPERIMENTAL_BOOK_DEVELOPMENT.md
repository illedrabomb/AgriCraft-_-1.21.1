# 1.1 – parallele Buchentwicklung
Stand 09.12.2026; Ausgangscommit 55091c36423134e9239a766369cc6bfd6ddcf002.
Erstes Teilpaket: isolierte Slot-Traversierung ExperimentalBookBatch und drei JUnit-Fälle geschrieben, nicht ausgeführt. Noch keine registrierten Items, Menüs oder Config-Änderungen.
## Architektur
- Bestehendes Journal und Analyzer unverändert lassen. Neue Vanilla- und Patchouli-Bücher parallel.
- Vier Buchslots (1–4), Saatgutslot 0; feste Slotzahl als erster Entwicklungsentwurf, nicht als dynamische Config implementiert.
- Jeder Buchstack besitzt seinen eigenen Forschungsstand. Server aktualisiert jeden kompatiblen Stack unabhängig; keine Übertragung zwischen Büchern.
- Bestehende JournalMutationRules filtert serverseitig nach entdecktem Kind. Neue Adapter dürfen keine unentdeckten Rezepte an Clients übertragen.
- Nächster Schritt: Registry, Menü, Config und separate Speicherung/Entnahme untersuchen; serverseitige Adapter und Vanilla-Buch implementieren. Patchouli-API und optionales Laden separat verifizieren.
- Entwicklungsprofil aktiviert; Release-Standard false. Kein Survival-Rezept. Deaktivierung darf gespeicherte Items nicht vernichten.
## Prüfplan (nicht ausgeführt)
- Vier Bücher, unterschiedliche Forschungsstände, leere Slots, fremde Items, wiederholte Analyse, letzter Slot, Shift-Klick, Schließen/Entnahme, Multiplayer, Neustart, Config aus, ohne Patchouli.
- Altes Journal und Analyzer unverändert prüfen.
- Vor Build/Test Nutzerfreigabe einholen; vor JAR-Auslieferung Versionsregel beachten.

## Zweites Teilpaket
Portables Kreativ-Item, eigenes Menü und einfache GUI, vier Buchslots, serverseitige Config (Entwicklungsdefault true), vorhandene Journal-Stacks als erste Testadapter. Kein Rezept. Inventar nur für Menüsession, Rückgabe beim Schließen; Shift-Klick bewusst deaktiviert. Item bleibt registriert und im Kreativtab sichtbar, auch wenn Config aus; Benutzung serverseitig gesperrt. Neue Buchtypen und Patchouli noch nicht implementiert. Statische Prüfung, kein Build. Prüfen: Slot-Sync bei Normal-/Kreativklick, Rückgabe bei Disconnect/Tod, Config aus während Sitzung, JEI, dedizierter Server, Modell und Übersetzungen.

## Drittes Teilpaket – Korrektur nach Nutzerwunsch
Portables Item ersetzt durch platzierbaren Block mit eigenem BlockEntity-Typ und persistenter Speicherung über SeedInventoryBlockEntity. Kein Leeren beim Schließen; Drops beim Entfernen auch bei deaktivierter Config. Vorläufig bestehendes Blockmodell, keine eigene Inhaltsanimation, kein Direkt-Einlegen oder Chest-Anschluss. Kreativmodus und Config für GUI erforderlich. Testfälle: Neustart, Chunk-Unload, Abbau, zwei Spieler, Config aus, Distanz. Kein Build ausgeführt.

## Viertes Teilpaket
Gemeinsame ResearchBookData/ResearchBookItem und ExperimentalBookAccess als Adapter für Altjournal und neue Bücher. Neues Vanilla-Forschungsjournal registriert, Kreativtab, provisorische paginierte Artenliste; Mutationseinträge gespeichert, noch nicht dargestellt. Original unverändert. Patchouli-Anbindung noch offen; keine Abhängigkeit hinzugefügt. Kein Rezept, kein Build. Prüfen: getrennte Forschungsstände, vier gemischte Bücher, Fremditems, Öffnen und Seitenwechsel, dedizierter Server. Finales Layout soll bestehendes Journal als Designreferenz nutzen.

## Fünftes Teilpaket – Patchouli-Grundgerüst
Eigenes dauerhaft registriertes PatchouliResearchBookItem nutzt ResearchBookData und Analyzer-Adapter. Kreativtab nur bei geladenem Patchouli; ohne Patchouli bleibt vorhandener Stack erhalten, Öffnen meldet fehlende Mod. Vorläufig bei installiertem Patchouli gemeinsame Vanilla-Testansicht, KEINE native Patchouli-GUI-Anbindung behaupten. Patchouli book.json und lokalisierte statische Grundlagen-Kategorie/Entry nach https://vazkiimods.github.io/Patchouli/docs/reference/book-json/ und https://vazkiimods.github.io/Patchouli/docs/patchouli-basics/getting-started/. Keine harte Abhängigkeit. Offener Blocker: öffentliche API für native Öffnung und pro Stack gebundene dynamische Seiten prüfen; keine globalen Advancements als Ersatz für Buchfortschritt. Custom-book-Item Ladeordnung prüfen (Patchouli issue #790). Build/Spieltest nicht ausgeführt.

## Sechstes Teilpaket – visuelles Buchdesign
Nutzerwunsch: mehr Bilder in beiden Büchern. Vanilla-Doppelseite pro Art mit vergrößertem Ernte-Item, lokalisiertem Namen, grafischer Eltern-Kind-Kreuzung, Rezeptnavigation, unbekannte Eltern als Fragezeichen. Keine unbekannten Arten aus dem Katalog anzeigen. Patchouli statische Spotlight-Seiten für Analyzer und Buch. Native Bridge, Pflanzenmodelle/Wachstumsstadien, Saatgutbilder, Bedingungen, Mehrfachresultate, finales Original-Layout und kleine GUI-Auflösungen bleiben offen. Keine neuen Bilddateien; vorhandene Item-Modelle verwendet. Kein Build.

## Siebtes Teilpaket – bestätigtes Doppelseitenlayout
Vanilla-Ansicht (auch Patchouli-Fallback) nutzt ClientPlantConditions und PlantConditionsText ohne JEI-Pflicht, um aktuelle Serverbedingungen darzustellen. Beide Seiten per Mausrad unabhängig scrollbar; Kartenhöhe abhängig von umgebrochenen Bedingungen; unbekannte Arten nicht auflösen. Erntebild nur Display-Mapping, ausdrücklich Vorschau: öffentlicher Snapshot enthält keine vollständigen Drops oder Wachstumsstadien. Native Patchouli-GUI, vollständige Drop-/Stufendaten, klick-/ziehbare Scrollleiste, gruppierte Mehrfachresultate und Nachweis von 2–3 vollständigen Karten bleiben offen. Testfälle: lange Bedingungen, kleine GUI, Reload, unbekannte Eltern, viele Karten, fehlender Snapshot, ohne JEI/Patchouli. Kein Build/JUnit/Spieltest.

## Achtes Teilpaket – Ernte- und Stufendaten
Public PlantConditionsView/Wire v3 überträgt Stufen und deklarierte HarvestProducts aus derselben Registry-Generation. Alte Entry-Konstruktoren bleiben für Fixtures. Bounds 64 je Liste, IDs 128, Frame 256 KiB unverändert. GUI zeigt tatsächliche deklarierte Produkticons, Basis-Min/Max/Chance und Stufenzahl; keine Aussage über Gain, Multiplikator, Stacklimit, Sonderernte oder zusätzliche Saatdrops. Alte Wire-Version inkompatibel; Client/Server gemeinsam aktualisieren, vorhandene Protokolltests prüfen. Testquellen ergänzt, nicht ausgeführt. Vollständige Roundtrip-/Grenztests und NBT-/Netzwerkreview vor Freigabe offen. Keine neuen Wachstumsbilder oder native Patchouli-GUI.

## Neuntes Teilpaket – botanische Bilder
ResearchPlantPictures verwendet die erste Atlas-Texturlage der bestehenden PlantVisuals, mit identischer Stufenzuordnung wie Crop Sticks. Reife Vorschau und alle serverseitigen Stufen als nummerierte, umbrechende Bildreihe. Fehlende Visuals/Sprites fallen auf Produkticon zurück, nicht auf falsches Eichenlaub. Flache Texturillustration, kein 3D-Mesh; Stem-Tint, Fruchtblock und zusätzliche Lagen noch offen. GUI-API und Darstellung nicht gebaut/geprüft. Nachtests: Vanilla, Pam, Resource-Reload, fehlende Sprite, >8 Stufen, kleine GUI und Scroll-Clipping.

## Zehntes Teilpaket – gruppierte Kreuzungen
Kanonisches Elternpaar, deduplizierte freigeschaltete Kinder, Auswahl über Eltern oder Kind. Nur buchbekannte Ergebnisse, unbekannte Eltern bleiben Fragezeichen; keine neuen Kinder aus öffentlichem Snapshot. Pro Kind eigener Bedingungsbereich. Mehrere Regelvarianten desselben Kindes werden noch nicht getrennt dargestellt. Statisch zusätzlich doppelte lokale Variable total aus vorigem Paket beseitigt. Zwei Gruppierungstestquellen, nicht ausgeführt. Kompakte Karten, Tooltips und visuelle Prüfung offen.

## Elftes Teilpaket – Bedienung
Beide Scrollleisten per Klick und Ziehen bedienbar, Mausrad bleibt erhalten. Tooltips für Hauptpflanze, Ernteprodukt und Rezeptbeteiligte, unbekannte Eltern nur Fragezeichen. Tooltip erst nach Scissor und Widgets. Offene manuelle Prüfungen: Scrollgrenzen, Drag außerhalb der Seite, Loslassen, Seitenwechsel, GUI-Skalierung, abgeschnittene Karten und unbekannte Arten. Kein Build oder Test. Regelvarianten und Kartenverdichtung bleiben offen.

## Zwölftes Teilpaket – kompakte Karten
Standardansicht zeigt Boden, Licht und Feuchtigkeit (nicht festgelegt falls keine explizite Regel), Zuckerrohr-Wasserregel zusätzlich. Pro Ergebnis anklickbarer Detailbereich mit vollständigen Pflanzen- und bisher sichtbaren Mutationsbedingungen. Zustand beim Pflanzenwechsel zurückgesetzt. Keine Schriftverkleinerung. Mutationsspezifische Feuchtigkeit/Sonderregeln erst im Detailbereich; getrennte Regelvarianten und klare Kennzeichnung der Herkunft bleiben offen. Ziel 2–3 Karten bei üblicher GUI-Größe nicht visuell bestätigt. Nachtests: Öffnen/Schließen, Scrollgrenzen, lange Übersetzungen, fehlender Snapshot, unbekannte Eltern. Kein Build/Test.

## Dreizehntes Teilpaket – getrennte Regelvarianten
Pro freigeschaltetem Ergebnis werden passende öffentliche Mutationsdefinitionen anhand des ungeordneten Elternpaars separat nummeriert. Kompaktansicht zeigt Anzahl sowie explizite mutationsspezifische Feuchte/Fluid-Regeln je betroffener Variante; Detailansicht alle Bedingungen je Variante. Unbekannte Eltern oder fehlende Regeln: keine Detailauflösung. Keine effektive Mutationswahrscheinlichkeit behauptet; keine Änderung an der Breeding-Engine. Karten können bei vielen Varianten länger werden. Registry muss mehrere Varianten tatsächlich liefern; keine Änderung an Registry-Schlüsseln in diesem Paket. Kein Build/Test.

## Vierzehntes Teilpaket – Detailtooltips
Wachstumsbilder zeigen Pflanzenname und Stufennummer/Gesamtzahl; Ernteprodukte Name, deklarierte Basismenge, Chance und Hinweis auf abweichende tatsächliche Ernte. Mehrzeilige Tooltips nach Scissor, pro Frame zurückgesetzt. Keine Genetikberechnung oder zusätzliche Drops behauptet. GUI-API, lange Übersetzungen und Hover-Grenzen noch zu testen. Kein Build/Test.

## Native Patchouli-Anbindung – Integrationsvertrag
- Optionaler Client-Adapter, keine Patchouli-Klassen in gemeinsam geladenen Item-/Registry-Klassen.
- Native Buch-ID agrigenesis:research_journal; API-Version für NeoForge 1.21.1 vor Dependency-Änderung verifizieren.
- Öffnung aus konkretem ItemStack; Forschungssnapshot ausschließlich aus diesem Stack, keine globalen Advancements als Ersatz.
- Kontext beim Schließen, Weltwechsel und Öffnen eines anderen Buchs verwerfen; kein Übertrag zwischen zwei Büchern.
- Statische Patchouli-Einträge dürfen keine unbekannten Mutationen verraten. Dynamische Seiten müssen dieselbe Disclosure-Logik wie das Vanilla-Buch nutzen.
- Ohne Patchouli weiterhin bestehendes Vanilla-Buch nutzbar; kein Pflichtdependency.
- Abnahmetests: zwei unterschiedlich erforschte Bücher, beide Hände, erneutes Öffnen, Logout, dedizierter Server ohne Patchouli, paralleler Analyzer.
- Status: Integrationsvertrag dokumentiert, native API und dynamische Seitendarstellung noch nicht implementiert. Kein Build/Test.

## Optional native adapter
Client bridge isolates Patchouli API calls; compileOnly API coordinate added (artifact resolution not verified). Native open method is staged but deliberately not called by item use until dynamic pages and per-opening context lifecycle are implemented. Existing research fallback remains accessible. No builds or tests executed.

- Native bridge now captures immutable per-stack snapshot on native opening, clears on new opening and failed API call, and rejects reads outside the research book. Native path remains disabled. Client tick/screen-close/logout hooks still required: current() alone cannot guarantee cleanup when no page reads occur. No builds/tests executed.

- Client-only lifecycle subscriber checks the active research book each post tick and clears on logout, guarded by Patchouli presence. Tick polling cannot detect close/reopen within a single tick; exact screen transition handling and native page initialization ordering remain to verify before enabling native opening. No build/test execution.

- Native plant component prototype: discovered-only selection, botanical illustration, server conditions, harvest ID and range, paged text. Not registered in a template yet. Harvest accessor names, stage indexing, component coordinates and compile compatibility require review; icons, localized names, stage gallery and empty state still open. Native opening remains disabled.

- Plant component: corrected HarvestProduct minimum()/maximum() against actual record, localized species/product labels, base chance and paged stage illustrations. Harvest icons and template binding still pending. Native opening disabled; no compile or runtime validation.

- Native prototypes: harvest item icon cycles independently; crossing component reuses canonical parent grouping and shows up to three outcome rows, masks unknown parents. Current crossing view is global rather than linked to selected plant, flattens grouped outcomes, and lacks conditions; shared selection, grouped cards and template binding remain open. No build/test execution.

- Shared per-opening species selection now drives both native components; crossing rows filter by selected parent or child and reset offset when species changes. Selection clears with snapshot. Grouped visual cards and additional conditions remain pending; native template and runtime validation still open.

- Native crossing prototype now displays two parent groups with up to three child icons each, cycles children, recipe variants and wrapped condition lines; conditions only for discovered parents and child. Shared paging counters affect both cards; per-card controls, clear labels and full simultaneous conditions remain open. Template not bound, native opening disabled, no tests/builds.

- Native crossing cards now keep independent navigation keyed by canonical parents, selectable child icons, selected child name and highlight, bounded visible card hit targets. Full condition detail view and hover tooltips remain pending; native template not bound. No builds/tests.

- Native crossing details: Patchouli IComponentRenderContext tooltip API verified against release-1.21.1-93, localized known species hover labels and full variant conditions tooltip, localized empty/locked/missing states. Long tooltip fit and mouse coordinates need in-game verification. Native template remains unbound; no builds/tests.

- Native resource-pack templates plant_view/crossing_view and research/discoveries entry added for de_de/en_us, following Patchouli release-1.21.1-93 comprehensive_test_book custom component example. Two consecutive pages, x/y=0 provisional. Native bridge still disabled pending API lifecycle and layout review. No build or runtime tests.

- Native opening enabled for the experimental Patchouli research item: direct entry agrigenesis:research/discoveries page 0, pending opening flag preserves snapshot during synchronous construction, checks current book ID after opening, falls back to VanillaResearchBookScreen on stub/no screen/runtime or linkage error. API implementation and ClientBookRegistry checked at release-1.21.1-93. Book ID alone cannot confirm correct entry or catch subsequent render errors; same-tick lifecycle and actual layout remain unverified. No builds/tests.

- Static review against Patchouli release-1.21.1-93 NeoForge/build.gradle, ComponentCustom and BookContents: API classifier publication and callback delegation confirmed in source, not Maven resolution or compilation. Plant component fixes: localized empty states, reset harvest index on build, non-overlapping stage pagination (last partial page), bounded navigation targets and harvest tooltip. Remaining risks: same-tick context lifetime, later render failures, actual page dimensions, asset loading, dedicated server and no-Patchouli tests. No builds/tests.

- Optional lifecycle hardening: verified NeoForge 1.21.1 Minecraft.setScreen patch fires Opening before replacement, Closing for removed screen before assignment, and uses client ScreenEvent. Track replacement vs close, clear on direct close except during native opening, revalidate after Init.Post and client tick, clear on logout. API validation exceptions discard snapshot and log rather than propagate from tick. Same-book navigation should retain context; cancelled/replaced events and other mods altering screen initialization still need runtime tests. No guarantee against arbitrary third-party rendering exceptions. No builds/tests.

- Consolidated manual book test plan: [TEST_PLAN_V1_1_BOOKS.md](TEST_PLAN_V1_1_BOOKS.md), 40 cases, all NOT RUN; JSON tracker deferred to consolidated 1.1 suite.
