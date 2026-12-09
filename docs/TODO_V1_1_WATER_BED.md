# Version 1.1 – Bewässerung durch Wasserbeete

- [ ] Ein **gefülltes Wasserbeet** soll Erde beziehungsweise Acker im Umkreis
  von einem Block bewässern. Ein leeres Wasserbeet bewässert nicht.
- [ ] Vor der Umsetzung festlegen, welche benachbarten Bodenblöcke und Höhen
  betroffen sind und wie sich die Bewässerung mit Vanilla-Acker und den
  AgriGenesis-Bodenwerten verhält.
- [ ] Im Spiel prüfen: Boden direkt neben dem vollen Beet wird bewässert;
  Boden außerhalb des vereinbarten Bereichs nicht. Nach dem Entleeren endet die
  Bewässerungswirkung; vorhandene Wasserquellen wirken weiterhin unabhängig.
- [ ] Pflanzen auf Wasserbeeten innerhalb der Vertiefung darstellen, statt sie
  über dem Beet schweben zu lassen. Crop Sticks und die zugehörige Pflanze
  bleiben spielerisch unverändert; dies ist eine Darstellungsänderung. Gefüllte
  und leere Beete sowie unterschiedliche Pflanzenformen im Spiel prüfen.
- [ ] Eine passende Darstellung für Erdbeeren und andere Pflanzen auf dem
  leeren, feuchten Beet entwerfen. Mögliche Idee: die Vertiefung optisch mit
  Stroh füllen. Material, Bedienung und eventuelle Auswirkungen sind noch nicht
  festgelegt; vor der Umsetzung entscheiden. Ein Strohbeet darf nicht automatisch
  als wassergefülltes, bewässerndes Beet gelten.

Status: Nutzerwunsch für 1.1, noch nicht implementiert oder getestet. Das
Wasserbeet in 1.0 bewässert benachbarten Acker nicht automatisch.

- R09: Pflanzenrenderer auf leeren und gefüllten Water Pads um 8/16 Block abgesenkt, einschließlich internem Kürbis/Melonenfruchtmodell. Blockposition, Crop-Stick-Modell und Gameplay unverändert. Sichtbarkeit unter Wasser, Licht und Frustum-Culling im Spiel prüfen; kein Build/Test.

- R06/R07 Teil 1: reversible AgriGenesis-Feuchtigkeitswirkung mindestens WET für sechs explizite Vanilla-Bodentypen, acht Nachbarn auf gleicher Höhe, nur gefüllte Pads, keine Chunkloads oder gespeicherten Overrides. Vanilla-Farmland-MOISTURE-Anbindung noch offen. Radius/Diagonalen und Bodenauswahl vor Release bestätigen; kein Build/Test.

- R06/R07 Teil 2: gefüllte Water Pads setzen benachbarten Vanilla-Acker bei Platzierung und alle 20 Ticks auf MOISTURE=7; RandomTick startet ältere Pads ohne geplanten Tick. Keine Flüssigkeit, keine Erdumwandlung, keine Chunkloads. Nach Entleerung normale Vanilla-Trocknung. Zwischenzeitliche Vanilla-Trocknung, hohe randomTickSpeed, Altwelten und Performance prüfen. Kein Build/Test.

- R10 Vorbereitung: separates Strohfüllungsmodell (8–12/16 Höhe, Vanilla-Heutexturen) hinzugefügt, noch nicht an Blockstate gebunden. Vorschlag: DAMP wie leeres Beet, keine Bewässerung, Pflanzenbasis auf 12/16. Materialverbrauch, Rückgewinnung und Bedienung noch festlegen. Keine Add-on-Änderung, kein Build/Test.

- Nutzerkorrektur: leeres Beet DRY statt DAMP; Strohbeet DAMP, gefülltes Beet WATERY. Leeres Beet in Bodenprofil und Normalisierung korrigiert. Strohbeet weiterhin in Vorbereitung; bestehende Tests und Dokumentation auf alte DAMP-Annahmen prüfen.

- Leeres Beet verwendet trockene Vanilla-Ackertextur; gefülltes Beet behält separates feuchtes Basismodell. Strohbeet kann das feuchte Basismodell wiederverwenden. Kein Build/Test.

- R10: Strohbeet als Block straw_pad registriert, Modell, DAMP-Profil, farmland_soils und Pflanzenversatz -0.25 ergänzt; Eimerinteraktion blockiert. Noch keine Survival-Bedienung, Loot, Kollisionsanpassung oder Übersetzung; kein Build/Test.

- R10 Bedienung: 1 Weizen auf leeres Beet, Shift-Rechtsklick mit leerer Hand auf Strohbeet zur Rückgewinnung; Creative ohne Materialtausch. Vorhandene Bodenchemie und deklarierter Pflanzboden geprüft. Keine Prüfung sämtlicher Feuchtigkeitsanforderungen beim Wechsel; Loot, Crop-Stick-Interaktionspriorität, Kollisionsform und Tests offen.

- R10: Strohfüllung erhält Kollisionshöhe 12/16, Abbau gibt Erde und einen Weizen zurück (Explosionen mit Vanilla-survives_explosion), DE/EN Blockname ergänzt. Creative-Abbau und Interaktionspriorität noch prüfen; kein Build/Test.

- Statische Review: Weizen durch Crop Sticks nur mit Shift als Füllmaterial behandeln. Beetwechsel bei belegten Crop Sticks vorläufig gesperrt, bis prospektive Feuchtigkeitsprüfung vorhanden ist. Kein Build/Test.

- Review Materialtransaktion: bestehende Tests auf DRY und vier Bodentypen angepasst, neuer Stroh-Zyklus-Test für unveränderte Säure/Nährstoffe. commitTransfer zahlt erst nach Speicherung; Fehler nach Blockwechsel wirft weiterhin Exception, keine atomare Rollback-Garantie. Creative→Survival und reale Interaktionen offen. Tests nicht ausgeführt.

- Transaktionsreview: Wasser- und Strohwechsel verwenden Rollback bei abgelehnter Bodenpersistenz nach verifiziertem Blockwechsel. Kein Materialtausch bei Fehler. Rollback stellt Block und effektive Chemie wieder her, nicht zwingend ursprüngliche Override-Abwesenheit; keine Garantie gegen Exceptions, Seiteneffekte oder fehlgeschlagenen Rollback. Regressionstest ergänzt, nicht ausgeführt.

- Korrektur des aktuellen Stands: Nur Strohwechsel sind unter bepflanzten Sticks grundsätzlich gesperrt. Wasserwechsel behalten die bisherige Prüfung des deklarierten Bodens. Beide Transferpfade verwenden die 5-Argument-Rollback-Methode. Shift-Leerhand-Interaktion durch Crop Sticks ergänzt; Ingame-Routing noch nicht geprüft.
