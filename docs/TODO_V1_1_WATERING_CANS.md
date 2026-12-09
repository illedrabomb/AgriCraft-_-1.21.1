# Gießkannen-Kompatibilität (1.1.x, P2)

Nutzerbericht 09.12.2026: Watering Cans by NotTyzo verbraucht Wasser, beschleunigt aber Crop-Stick-Pflanzen nicht; Knochenmehl funktioniert. Ziel: allgemeine optionale Gießkannen-Kompatibilität, keine Pflichtabhängigkeit.

## Quellbefund
CropSticksBlock extends BaseEntityBlock implements BonemealableBlock. randomTick verarbeitet natürliche Entwicklung, Genom, Standort und Wachstumschance sowie Kreuzung/Fruchtlogik. performBonemeal prüft Standort und Reife, ruft advanceGrowth auf und belastet Boden einmal pro erfolgreicher Stufe. Direkte Knochenmehlinteraktion hat einen separaten Pfad. CropGrowth.chance berücksichtigt Growth. CropSticksBlockEntity.advanceGrowth ist serverseitig und synchronisiert Blockzustand. Ein Fremdmod, der ausschließlich CropBlock erkennt, übersieht daher möglicherweise Crop Sticks. Ein Fremdmod, der randomTick oder BonemealableBlock korrekt nutzt, könnte bereits kompatibel sein; tatsächliche Zielerkennung und Aufruf bei NotTyzo sind nicht belegt.
Öffentliche Beschreibung: https://www.curseforge.com/minecraft/mc-mods/watering-cans nennt Wachstumsbeschleunigung, konfigurierbare Reichweite, Intervalle, Wasserverbrauch und Knochenmehleffekte. Exakter installierter NeoForge-1.21.1-JAR/Quellstand und Wachstumsaufruf noch nicht geprüft. Keine Annahme über fremden Code als Tatsache behandeln.

## Implementierungsplan
1. Exakte Fremdmod-Version und Wachstumsmethode ermitteln; öffentliche Quellen bzw. rechtmäßig bereitgestellten Test-JAR prüfen.
2. Prüfen, ob gemeinsamer Vanilla/NeoForge-Hook genügt. Sonst kleine optionale Integration über eindeutig nachgewiesenen Aufruf; keine pauschale Abfrage aller rechten Mausklicks, keine doppelte Wasserabbuchung, keine zweite Wachstumschance ohne Absicht.
3. Serverseitige Wachstumsgrenze, Genom, Standort, einmalige Nährstoffwirkung, keine ungewollte Ernte/Kreuzung, Synchronisation sichern. Keine erzwungenen Chunkloads. Keine harte Abhängigkeit.
4. Prüfen, ob weitere Gießkannen denselben Hook verwenden. Dokumentieren, welche Mods tatsächlich getestet wurden.

## Nachtests (alle offen)
- CAN-01: Vanilla-Kontrollpflanze und Crop Sticks mit identischer Gießkanne; Stufen über mehrere gültige Anwendungen und unbehandelte Kontrollgruppe vergleichen.
- CAN-02: unterschiedliche Growth-Werte, ungültiger Standort, reife Pflanze und leere/doppelte Sticks; kein Umgehen von Anforderungen oder unerwartete Ernte.
- CAN-03: Wasserverbrauch, leere Kanne, Reichweite/Intervall nach Fremdmod-Config; kein doppelter Verbrauch oder doppelte Wachstumsanwendung.
- CAN-04: Knochenmehl und natürlicher Wachstumspfad unverändert; ohne Fremdmod starten.
- CAN-05: Singleplayer.
- CAN-06: dedizierter Server, zwei Clients, gleichzeitige Anwendungen, Stage-Sync nach Reconnect; keine Duplikation.
- CAN-07: weitere Gießkannenmod mit nachgewiesenem kompatiblem Hook, separat prüfen.
Keine Build-/Testfreigabe aus diesem Eintrag ableiten. Kein Patch implementiert.
