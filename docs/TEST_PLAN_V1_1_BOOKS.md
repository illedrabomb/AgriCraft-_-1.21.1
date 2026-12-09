# AgriGenesis 1.1 – Buch-Testkatalog

Status: vorbereitet, nicht ausgeführt. Keine Build-/Testfreigabe. P0 = Release-Blocker, P1 = wesentliche Funktion, P2 = Darstellung/Komfort (vorgeschlagene Testpriorität, nicht Roadmap-Priorität).

## Vorbereitung

- Separate Testwelt bzw. Sicherung einer 1.0-Welt; nie produktive Daten für Fehlerpfade verändern.
- Build-ID, Commit, Minecraft/NeoForge/Patchouli-Versionen, Config und Modliste dokumentieren. Testmatrix: Client ohne Patchouli, Client mit Patchouli 1.21.1-93, Dedicated Server ohne/mit Patchouli soweit vorgesehen; zwei Clients für Multiplayer.
- Creative zur Vorbereitung: Originaljournal, beide neuen Forschungsbücher, Standard- und experimenteller Analyzer, mehrere unterstützte Saatgutarten, Crop Sticks. Experimentelle Config für Analyzer-Tests aktivieren; separate Prüfung deaktiviert. Für Mehrfachrezepte eine tatsächlich im geladenen Katalog vorhandene Elternkombination bzw. isoliertes Test-Datapack verwenden, keine erfundenen Standardrezepte voraussetzen.
- Pro Fall PASS/FAIL/BLOCKED/NOT RUN, genaue Schritte, Screenshots und relevante Logauszüge erfassen. Bei P0-Fehler betroffene Folgefälle blockieren, unabhängige Fälle fortsetzen. Keine automatischen Builds oder Tests durch diese Datei.

## Testfälle

| ID | Priorität | Vorbereitung/Aktion | Erwartetes Ergebnis |
|---|---|---|---|
| BOOK-01 | P0 | Start Client ohne Patchouli, neues und altes Vanilla-Buch öffnen. | Kein Crash; beide Vanilla-Bücher nutzbar. |
| BOOK-02 | P0 | Dedicated Server ohne Patchouli starten, Client verbinden. | Keine fehlenden Client-/Patchouli-Klassen; Login erfolgreich. |
| BOOK-03 | P0 | Patchouli 1.21.1-93 installieren, Client und Server mit kompatiblen Mods starten. | Keine Ladefehler; Forschungs- und Tutorialbuch verfügbar. |
| BOOK-04 | P0 | Experimentelle Config deaktivieren, Spiel neu starten. | Experimentelle Inhalte nicht im vorgesehenen Creative-Zugang; Standard-Analyzer bleibt nutzbar. |
| BOOK-05 | P0 | Originaljournal mit Standard-Analyzer wie in 1.0 verwenden; alte Weltkopie laden. | Entdeckungen und gewohnte Bedienung bleiben erhalten. |
| BOOK-06 | P0 | Neues Vanilla-Buch A und B anlegen; nur A mit Weizen erforschen; beide öffnen. | Weizen nur in A sichtbar; B bleibt leer. |
| BOOK-07 | P0 | Patchouli-Bücher A/B mit unterschiedlichen Pflanzen erforschen, abwechselnd öffnen. | Nur jeweilige Entdeckungen, keine Vermischung. |
| BOOK-08 | P0 | A schließen, B sofort öffnen; mehrfach wiederholen. | Kein alter Kontext oder alte Auswahl. |
| BOOK-09 | P0 | A schließen; Forschungsbuch über Patchouli-Navigation ohne Itemkontext öffnen. | Keine Daten von A sichtbar. |
| BOOK-10 | P0 | Server wechseln, danach neues Buch öffnen. | Kein Kontext des vorherigen Servers. |
| BOOK-11 | P0 | Bekannte Eltern und unbekanntes Kind als Rezept im Serverkatalog bereitstellen. | Unbekanntes Kind erscheint weder in Liste noch Tooltip. |
| BOOK-12 | P0 | Bekanntes Kind mit unbekanntem Elternteil erforschen. | Unbekannter Elternteil bleibt Fragezeichen; keine identifizierenden Zusatzbedingungen. |
| BOOK-13 | P0 | Experimentellen Analyzer mit vier unterschiedlichen Büchern bestücken, Saatgut einsetzen. | Alle unterstützten Buchplätze erhalten dieselbe neue Entdeckung ohne fremde Buchdaten zu übernehmen. |
| BOOK-14 | P0 | Analyzer mit Büchern schließen, Chunk entladen, Welt neu laden. | Inventar und jeweilige Forschungsdaten bleiben erhalten. |
| BOOK-15 | P0 | Analyzer mit vier Büchern und Saatgut abbauen; Drops zählen. | Jeder gespeicherte Stack genau einmal, kein Verlust oder Duplikat. |
| BOOK-16 | P0 | Zwei Spieler an demselben Analyzer, gleichzeitig entnehmen/umstecken. | Keine Duplikation, kein Verlust; beide Menüs synchron. |
| BOOK-17 | P1 | Analyzer mit gültigem Saatgut, ohne Buch bzw. ohne Saatgut betreiben. | Keine unzulässige Entdeckung oder unerwartete Änderung. |
| BOOK-18 | P1 | Fremdes Buch, Questbuch und beliebiges Item in Buchslots einsetzen. | Nicht unterstützte Items abgewiesen. |
| BOOK-19 | P1 | Shift-Klick aller unterstützten Bücher und Saatgut in Analyzer und zurück. | Richtige Slotzuordnung, keine Duplikation, Analyse erfolgt auch bei Schnelltransfer. |
| BOOK-20 | P1 | Vier bereits unterschiedlich erforschte Bücher einsetzen und eine neue Art analysieren. | Nur neue Art ergänzt; alte Entdeckungen bleiben pro Buch erhalten. |
| BOOK-21 | P1 | Patchouli-Forschungsbuch öffnen, zur Kategorie und zurück navigieren. | Kontext bleibt innerhalb des Buches erhalten. |
| BOOK-22 | P1 | Patchouli-Forschungsbuch schließen, Questbuch öffnen, dann Forschungsbuch erneut öffnen. | Keine alten temporären Daten im Questbuch; korrekter neuer Kontext. |
| BOOK-23 | P1 | Leeres neues Vanilla- und Patchouli-Forschungsbuch öffnen. | Verständlicher Leerzustand, keine Crashs. |
| BOOK-24 | P1 | Pflanze mit mehr als vier Wachstumsstadien auswählen und alle Bilder durchblättern. | Jede Stufe erreichbar, keine abgeschnittenen oder übersprungenen Stufen. |
| BOOK-25 | P1 | Pflanze mit mehreren Ernteprodukten und unterschiedlichen Chancen auswählen. | Korrekte Item-Icons, Namen, Basismengen und Basiswahrscheinlichkeiten gemäß Katalog. |
| BOOK-26 | P1 | Pflanze mit Licht-, Boden-, Feuchte- und Sonderbedingungen auswählen. | Alle Bedingungen erreichbar und entsprechen Serverkatalog. |
| BOOK-27 | P1 | Bekannte Pflanzen wechseln, links und rechts vergleichen. | Rechts ausschließlich Kreuzungen mit gewählter Art als Elternteil oder Ergebnis. |
| BOOK-28 | P1 | Bekanntes Elternpaar mit mehreren bekannten Kindern auswählen. | Gemeinsame Gruppe, alle bekannten Kinder auswählbar. |
| BOOK-29 | P1 | Dasselbe Kind mit mehreren Regelvarianten testen. | Varianten separat, vollständige Bedingungen erreichbar. |
| BOOK-30 | P1 | Zwei Kreuzungskarten mit mehreren Kindern bedienen. | Kartenzustände unabhängig; unbekannte Namen nicht in Tooltips. |
| BOOK-31 | P1 | Server-Datapack mit geänderten Pflanzbedingungen laden, Client neu verbinden bzw. Reload prüfen. | Buch zeigt synchronisierte aktuelle Regeln, keine veralteten Standardwerte. |
| BOOK-32 | P1 | Patchouli-Ressourcen neu laden (F3+T) und Forschungsbuch erneut öffnen. | Keine Lade-/Templatefehler; Kontext korrekt neu aufgebaut. |
| BOOK-33 | P1 | In isolierter Testkopie fehlenden dynamischen Eintrag simulieren. | Öffnungsfehler führt zum Vanilla-Fallback und Logeintrag; gespeicherte Daten unverändert. |
| BOOK-34 | P1 | Questbuch öffnen, alle Kategorien und Seiten lesen. | Bilder, Rezepte und Texte geladen; keine Forschungspflicht oder Belohnung. |
| BOOK-35 | P2 | Deutsch und Englisch wechseln; beide neuen Bücher und Questbuch prüfen. | Keine fehlenden Übersetzungsschlüssel, Text lesbar. |
| BOOK-36 | P2 | GUI-Skalierung klein, mittel, groß und Fenstergröße ändern. | Keine Überlappungen; alle Bedienelemente erreichbar. |
| BOOK-37 | P2 | Vanilla-Forschungsbuch mit langer Pflanzen-/Kreuzungsliste scrollen und Scrollleisten ziehen. | Listen unabhängig, keine abgeschnittenen Einträge. |
| BOOK-38 | P2 | Patchouli-Kreuzungsansicht mit mindestens drei bekannten Gruppen bedienen. | Mindestens zwei vollständige Gruppen bei passender Skalierung angestrebt; alle Details erreichbar. |
| BOOK-39 | P2 | Jade/WTHIT und natives HUD mit leerem Stick, unanalysiertem und analysiertem Seed vergleichen. | Pflanzenidentität korrekt; Gene ausschließlich nach Analyse sichtbar. |
| BOOK-40 | P2 | Pflanze mit fehlender optionaler Textur bzw. Mod-Art in Testkatalog prüfen. | Sinnvolles Ersatzbild oder eindeutiger fehlender Datensatz; kein Crash. |

## Auswertung

Alle Fälle zunächst NOT RUN. Abweichungen dokumentieren; insbesondere P0 vor Release beheben und erneut prüfen. BOOK-33 prüft nur Öffnungsfehler, nicht beliebige spätere Renderfehler. BOOK-38 ist ein Layoutziel, kein bestätigtes Ergebnis. Testtracker-JSON erst bei Zusammenführung der gesamten 1.1-Suite erzeugen. Bestehende Unit-Tests zusätzlich nach Freigabe ausführen. Release-Config des experimentellen Analyzers auf false prüfen; endgültige Priorität R28 bleibt Nutzerentscheidung.

### Additional BO checks within existing cases
- BOOK-19: shift-click identical analyzed seeds into a partially filled seed slot, then shift-click a different genome; verify limits, exact item counts and immediate reconciliation. Try full player inventory on extraction. Compare ordinary food seeds converted to canonical genetic seeds, including their count and components.
- BOOK-04/16: lose Creative permission, disable config where supported, move beyond interaction range, or remove analyzer while menu open; no further input pickup/insertion through stale menu. On legitimate block removal count drops. Do not modify production worlds.
- BOOK-20/31: all four books use a consistent mutation snapshot during a reconciliation; compare their own independently earned discoveries after reload.
