# AgriGenesis 1.1 – Beet-Testplan
Status: vorbereitet, nicht ausgeführt. Entwicklungsbranch. Testwelt mit Creative zur Vorbereitung, Survival für Materialtests. Bodenprüfer, Weizen, Eimer, Crop Sticks und Acker bereitstellen. Für jeden Fall Build-Version, Ergebnis, Screenshot und Abweichung festhalten.

| ID | Vorbereitung und Aktion | Erwartung |
|---|---|---|
| BED-01 | Leeres Beet mit Bodenprüfer untersuchen | DRY |
| BED-02 | Im Survival einen Weizen direkt auf leeres Beet anwenden | DAMP, genau ein Weizen weniger |
| BED-03 | Shift-Rechtsklick mit leerer Hand auf Strohbeet | DRY, genau ein Weizen zurück |
| BED-04 | BED-03 mit vollem Inventar wiederholen | Ein Weizen als Drop, kein Verlust |
| BED-05 | Wassereimer auf Strohbeet anwenden | Keine Änderung, Eimer unverändert |
| BED-06 | Leeres Beet füllen, dann mit Eimer entleeren | WATERY, dann DRY; korrekter Eimertausch |
| BED-07 | Je acht Ackerblöcke auf gleicher Höhe um gefülltes Beet platzieren | Alle erreichen Feuchtigkeit 7 |
| BED-08 | Acker zwei Blöcke entfernt und eine Ebene höher platzieren, keine andere Wasserquelle | Keine Bewässerung durch Beet |
| BED-09 | Beet entleeren und normale Randomticks abwarten | Acker trocknet normal; keine erzwungene sofortige Trocknung |
| BED-10 | BED-09 mit unabhängiger Vanilla-Wasserquelle wiederholen | Acker bleibt bewässert |
| BED-11 | Bodenprüfer auf Erde neben gefülltem Beet, danach entleeren | Mindestens WET während Bewässerung; danach ursprüngliche Feuchtigkeit |
| BED-12 | Säure und Nährstoffe vor/nach Stroh- und Wasserwechsel vergleichen | Unverändert |
| BED-13 | Welt speichern und neu laden | Beettyp und Bodenwerte erhalten |
| BED-14 | Weizen ohne Shift auf reife Pflanze über Beet anwenden | Normale Ernte, kein Strohwechsel |
| BED-15 | Normaler Rechtsklick mit Weizen auf leere Crop Sticks über trockenem Beet | Strohfüllung, genau ein Weizen verbraucht |
| BED-16 | Stroh einlegen/entfernen unter belegten Crop Sticks versuchen; Wasserwechsel separat mit passendem und unpassendem deklariertem Pflanzboden prüfen | Strohwechsel gesperrt; Wasserwechsel nur bei passendem deklariertem Boden erlaubt. Kein Materialtausch bei Ablehnung |
| BED-17 | Strohbeet abbauen, Drops zählen | Eine Erde, ein Weizen |
| BED-18 | Creative befüllen und entfernen | Kein Materialverbrauch oder Rückgabe |
| BED-19 | Zwei Spieler gleichzeitig dasselbe Beet befüllen/entleeren lassen | Nur ein erfolgreicher Wechsel pro Zustand, keine Duplikation |
| BED-20 | Pflanzen auf allen drei Beettypen betrachten, mehrere Wachstumsstadien | Basis auf jeweiliger Füllhöhe; keine schwebenden Pflanzen |
| BED-21 | Auf Strohfüllung laufen und springen | Kollision auf 12/16, Rand unverändert |
| BED-22 | Gefülltes Beet an Chunkgrenze, Nachbarchunk entladen und wieder laden | Keine erzwungenen Chunkloads, Bewässerung nach Laden |
| BED-23 | Älteren Spielstand mit gefülltem Beet laden | Bewässerung startet bei normalen Randomticks |
| BED-24 | Viele gefüllte Beete und erhöhte randomTickSpeed prüfen | Ticklast und zwischenzeitliche Austrocknung protokollieren |
| BED-25 | Pam HC2 Erdbeere auf Strohbeet bei erfüllten übrigen Bedingungen testen | Wachstum möglich; ohne Add-on keine Pflichtabhängigkeit |

BED-24 ist explorativ; keine Performancegrenze vereinbart. BED-25 optional mit bestehendem Add-on. Fehlerpfade der Persistenz zusätzlich per Unit-Test prüfen; keine künstliche Beschädigung produktiver Welten. Creative/Survival-Wechsel, Schutzmods und Rückabwicklung bleiben separate Reviewpunkte.

- BED-03/15 zusätzlich über leere einfache und gekreuzte Crop Sticks prüfen: Shift + beide Hände leer entfernt Stroh, ohne obere Stäbe zu entfernen; normaler Klick behält bestehende Stabinteraktion. Tatsächliches Vanilla-Secondary-Use-Routing mit Shift muss im Spiel bestätigt werden.

F03: Normalen Vanilla-Acker mit MOISTURE=0, 1–6 und 7 jeweils mit und ohne Sticks messen; erwartet DRY, DAMP, WET. Neben vollem Pad effektiv WET. Säure/Nährstoffe unverändert. Direkte Eimerbehandlung auf trockenem Acker über Sticks hydratisiert den Block. Noch nicht ausgeführt.

F03 follow-up: BED-07/22/23/24 additionally test diagonals at positive and negative chunk boundaries, two overlapping filled pads (remove one, then both), reload of an existing pad without waiting for random ticks, and sustained MOISTURE=7 with elevated randomTickSpeed. Restore original gamerule afterward. No test execution.

F04: BED-25 optional Pam HC2: compare mature strawberry on straw bed and ordinary mature field crops from the same camera height; check early stages and texture/mesh clipping. Record screenshot and installed add-on version. Confirm no change to growth/harvest behavior.
