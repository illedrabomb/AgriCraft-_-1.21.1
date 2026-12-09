# 1.1 – Konsolidierter Entwicklungsstand
Stand 09.12.2026; Basis 197988bb1fdbe6e41660cbff644e5b89ce228b36. Dokumentationsabgleich, kein neuer Build und kein Testlauf. Historische Fortschrittsnotizen sind keine aktuelle Statusliste.

| Roadmap | Stand | Vor gemeinsamer Validierung |
|---|---|---|
| R01 P2 | Native Patchouli-Ansicht und Fallback implementiert | Optionale Integration und Ressourcen prüfen, spätere Renderfehler isolieren |
| R02 P1 | Original bleibt parallel; neue Stack-Daten und Snapshots implementiert | Datenisolierung, Persistenz, Originalregression |
| R03 P1 | Beide neuen Buchansichten implementiert | Patchouli-Layout, vollständige Ernte-/Stufeninformation, Eingabeprüfung |
| R04 P2 | Gruppierte bekannte Kinder und Regelvarianten implementiert | Erklärung mehrerer Ergebnisse ergänzen; keine effektiven Chancen ohne Engine-Nachweis |
| R06 P2 | Bewässerung durch volle Pads implementiert | Randbedingungen, Altwelten und Vanilla-Acker prüfen |
| R07 P2 | Acht Nachbarn gleiche Höhe, sechs Vanilla-Böden, reversible Feuchte | Auswahl und Tickverhalten bestätigen; Wasser-/Strohtransaktionen statisch prüfen |
| R09 P1 | Renderer-Versatz für drei Beettypen implementiert | Fruchtmodelle, Licht, Kollision und Sichtprüfung |
| R10 P2 | Strohblock, Modell, Materialtausch und Loot implementiert | Interaktion durch Crop Sticks, Bodenwechsel und Rückabwicklung prüfen |
| R27 P2 | Release-Aufgaben dokumentiert | Standardconfig false erst zur Freigabe, Version/Artefakte und öffentliche Dokumentation |
| R28 unentschieden | Experimenteller Vier-Slot-Analyzer implementiert | Schnelltransfer, Persistenz, Config und parallele Nutzung prüfen |
| Neuer HUD-Auftrag | Native Anzeige, Jade-Text/Icon und WTHIT-Text implementiert laut Fortschrittsnotizen | WTHIT-Icon/API prüfen; Disclosure-Regression, Wiki und CurseForge zur Veröffentlichung |
| Questbuch unpriorisiert | Statisches zweisprachiges Lehrbuch mit Aufgaben und Bildern | Inhalt/Ressourcen prüfen; keine automatische Questprogression vereinbart |
| R16 unentschieden | Keine neue Migration freigegeben | Nutzerentscheidung erforderlich |

## Empfohlene Restreihenfolge (keine Änderung der Nutzerprioritäten)
1. Beet-Transaktionspfade und Testplan BED-16 gegen tatsächlichen Code abgleichen; keine stillschweigende Änderung der Wassermechanik.
2. WTHIT-Seed-Icon und optionalen API-Vertrag prüfen, HUD-Testfälle vervollständigen.
3. Netzwerk-Wire-v3 und Analyzer-Schnelltransfer statisch prüfen, gezielte fehlende Unit-Testquellen ergänzen.
4. Buch-Erklärungen, offene Darstellungsdetails und Ressourcen prüfen.
5. Zusammengeführten Testtracker erstellen (65 bereits dokumentierte manuelle Fälle, zusätzliche gezielte Fälle nach Review; keine PASS-Behauptung).
6. Erst nach Freigabe Build und Tests, anschließend Release-Check R27.

R08 und alle als RAUS markierten eigenständigen Arbeitspakete bleiben zurückgestellt. Mindestvalidierung neuer Funktionen ist davon getrennt. R16/R28 sowie Questbuch-Priorität bleiben offen. Keine neuen Add-ons, kein Merge nach master. Dieser Abgleich beruht auf vorhandenen Entwicklungsdokumenten und ersetzt keine vollständige Codeprüfung.

- BL: beide tatsächlichen Transferaufrufe und Rollback-Testquelle überprüft; BED-16 korrigiert (Stroh gesperrt unter Pflanzen, Wasserwechsel weiterhin nach deklariertem Boden). Explizites Shift-Leerhand-Routing über Crop Sticks ergänzt. Exakte Override-Rückabwicklung und mögliche Bewässerungsseiteneffekte bleiben offen; keine Builds/Tests.

- BM: WTHIT seed icon and species/stage text combined on one line via ItemComponent and ITooltipLine.with; same display-only seed and disclosure logic as Jade/native HUD. API source checked on WTHIT dev/1.21.1, exact 12.5.3 artifact still unverified. HUD test plan added, no builds/tests.

- BN: network registration now follows PlantConditionsWire.VERSION (3), old/future complete frames explicitly rejected in test sources, v3 harvest/stage roundtrip, bounds and truncation tests added. Static review confirms 256 KiB cap, defensive payload copies, consistent snapshot, empty-frame invalidation. No actual negotiation, Maven/build, packet or JUnit execution. Mixed 1.0/1.1 clients and servers not supported for changed channel; verify handshake and other registrar versions before release.

- BO: analyzer batch uses one captured mutation snapshot for all four books; input slot pickup now checks menu validity (owner, creative, enabled, distance/block identity), successful quick transfers reconcile immediately on server, including merge paths. Base inventory copies on set and clamps item-specific counts, persists via ContainerHelper; reviewed only. Canonicalization of externally supplied oversized legacy stacks and arbitrary automation/creative packet interactions require runtime checks; no changes to legacy analyzer, no builds/tests.

- BP: DE/EN guide and research basics explain multiple outcomes, conditional variants and unknown parents without invented probabilities; guide distinguishes experimental books from original journal. Reviewed resource tree for paired locales and parsed six edited entries. Full resource reference audit, actual rendering, complete harvest-mode data and final layout remain open; no builds/tests.

- BQ: consolidated schema-2 manual suite with 85 definitions (76 retained + 9 focused network/core regression cases), original IDs retained except redundant BOOK-39 mapped to HUD-01–03. JSON syntax and unique IDs checked in generation; browser import and actual tests not run. Test date/build unresolved; no release approval.

- F01: ordinary analyzer accepts both new research books in its existing journal slot, uses shared reconciliation for all three types and permits direct insertion. Original journal methods preserved through adapter; embedded original-journal reader remains restricted to original journal, new books read in hand. Experimental analyzer now reports creative/config denial rather than silently failing; exact cause of reported inability to open is not established (no runtime log/build evidence inspected here). Development default remains true, server config may override. No builds/tests.

- F01 follow-up: experimental block/entity/menu and client screen registration are present, config is SERVER scope and defaults true; no definite registration omission identified. Added DE/EN denial messages for creative/config, missing block entity and empty openMenu result. Keep access restriction unchanged. Reproduce using placed block, empty hands, Creative and actual server config; capture actionbar and latest.log if still failing. No confirmed runtime root cause or build/test.

- F02 first correction: Vanilla research screen gains layered page edges, spine, header separators, fitted heading and wrapped empty state with analyzer instructions. Patchouli empty messages wrapped, card statuses bounded, entry names shortened and normal analyzer documented in both languages. Original journal unchanged. Design choices provisional; no actual visual comparison or compilation yet. Populated dynamic views, precise card layout and per-opening UI state remain to validate.

- F03: farmland humidity derived from actual FarmBlock.MOISTURE (0 DRY, 1–6 DAMP, 7 WET), pad irrigation still raises effective humidity to WET, other soil types unchanged. Manual bucket treatment on farmland hydrates actual block rather than writing ineffective override. Normal wheat click through empty crop sticks routes to straw filling, planted crops retain harvest path. No build/test. Vanilla random-tick drying between pad refreshes remains a separate unresolved issue; shift removal requires runtime verification.

- F03 follow-up: verified NeoForge 1.21.1 FarmBlock patch calls FarmlandWaterManager.hasBlockWaterTicket. Added runtime-only AABB water tickets for filled pads (3×3 on same Y; center occupied by pad), explicit master and neighbor chunk registration including negative coordinates, cleanup on block removal/chunk/level unload, reconstruction using supplied chunk findBlocks on load without world queries. Existing scheduled hydration remains for immediate initial moisture. Intended to prevent vanilla random-tick drying between refreshes; not built/tested. Check cross-chunk reloads, overlaps, negative coordinates, piston/replacement and high randomTickSpeed; no forced chunk loads or persisted tickets.

- F04: internal melon/pumpkin render scale changed from 0.74 to 0.85 of a full vanilla block, centered at X/Z=0.075. This is an increase over the prior already-shrunken model, not an additional 15% reduction. Legacy physical fruits unchanged. Optional resource-pack height_scale (finite 0.25–2, default 1) added to PlantVisuals; only Pam HC2 strawberry sets 1.5. Scaling is anchored at the base, leaves width and gameplay unchanged. Exact visible strawberry height and stick visibility need in-game comparison; 1.5 is a provisional visual choice, no builds/tests.

- F04 correction per user: 85% relative to previously tested internal fruit scale 0.74, resulting in 0.629 for both melon and pumpkin, centered. Supersedes earlier 0.85 absolute scale. User reports fruit still fills tile; if legacy physical fruit path is responsible, this renderer change alone will not solve it. Verify actual fruit path and stick visibility in follow-up. No builds/tests.

- F05: [Korrektur-Nachtest v1.1](test-tracker/AgriGenesis-1.1-Nachtest-v1.1.json) with 68 selected cases, retaining IDs but new suiteId. Prior ZIP not reopened in this step; conservative selection based on known issues and changed areas, not exact fail/blocked-only list. HUD-04 removed, NET-04 deferred to technical fixture. JSON validated structurally, browser import/build/runtime not executed. Actual build/date and release config remain open.
