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

## Umsetzung 09.12.2026
- Nutzer-JAR Dateiname 1.0.2, internes TOML 1.0.6, modId watering_cans. javap bestätigt CropGrowthUtil.isBoostableCrop(BlockState): random ticking plus CropBlock/StemBlock/SweetBerryBushBlock. tryApplyCropBoost(ServerLevel,BlockPos,int) prüft vor jedem randomTick erneut. hydrateColumn ist unabhängig. Config tatsächlich unter Welt/serverconfig/watering-cans-server.json.
- Nutzerbeleg auf 1.0 im Multiplayer: Vanilla-Weizen wächst, bewässerte Crop-Stick-Pflanze und unbehandelte Kontrolle bleiben unverändert; Acker unter Sticks wird erfolgreich befeuchtet. Kein Laufzeittest des neuen Patches.
- Separates Modul :watering-cans mit eigener JAR und exakter Fremdmod-Abhängigkeit [1.0.6]. RETURN-Injection erweitert ausschließlich die bestehende Erkennung um gepflanzte, random-tickende CropSticksBlock. Leere Kreuze bleiben ausgeschlossen. Keine Fremdmod-Klassen zur Kompilierung erforderlich. Kein Fremdcode oder JAR eingebunden. Keine zusätzliche Wachstumsschleife, kein Wasserverbrauchseingriff. Native randomTick-Logik inklusive reifer Gourd-Fruchtbildung bleibt erhalten. Die Fremdmod nutzt die Erkennung auch für die Zentrierung; deren Verhalten auf Spezialbeeten prüfen. Die Fremdmod kann eine Position bereits mehrfach pro Bewässerung ansprechen; keine zusätzlichen Aufrufe durch den Patch, aber Anzahl und Balance im Spiel prüfen.
- Statisches Review: keine neuen NBT-, Netzwerk- oder Inventarwege. Fremdmod ruft serverseitig randomTick auf; Mixin-Prädikat wird auch bei Zielzentrierung benutzt und liest nur BlockState. Exakte Signatur per javap geprüft; Mixin-Registrierung/Gradle-Kompilation und Laufzeit noch nicht validiert. Pflicht-Injection innerhalb des optional installierten Add-ons verhindert stilles Scheitern. Core ohne Add-on unverändert. CAN-01–07 offen; zusätzlich CAN-08: leere Kreuze bleiben von Kanne unbeeinflusst, reife Gourds und Spezialbeete prüfen; CAN-09: Core ohne Add-on und Fremdmod, dann Add-on mit exakter Version laden. Kein Build/Test.

## Balance follow-up: beta.3
Playtest feedback: netherite instantly reached stage 7 and wood reached maturity in about two clicks for a 1/1/1 seed. Watering Cans may apply multiple random ticks per application; this add-on now allows each crop-stick watering tick with 10% probability. Crop genetics and environmental checks still run inside the normal crop tick. Vanilla targets are unaffected. This is a provisional balance value, not an in-game verified rate; CAN-01 through CAN-09 remain open. Build and throttle unit test passed. Dedicated server startup and live gameplay must be checked separately.

## Beta.3: Growth balance and experimental analyzer book access
Playtest: Growth 10 was difficult to distinguish from Growth 1. Growth now scales the configured plant chance by 0.6 + 0.4 * growth / 10; for the standard 0.75/0.025 example Growth 1 is 0.496 and Growth 10 is 1.0 per eligible tick before environment multipliers. This changes normal growth and watering alike, for all plants; balance needs in-game validation. Experimental analyzer adds one button above each of four book slots, embedding journal or research views without closing the container. In-game UI, slot interaction and multiplayer sync remain unverified. Gradle core and Pam tests and builds passed after an initial test executor process crash.

## Beta.4: experimental analyzer availability
The experimental analyzer is usable regardless of game mode or the legacy configuration flag. Its block item remains in the creative tab, has no crafting recipe or survival block loot, and is removed from the JEI ingredient browser at runtime. Inventories within the block still drop when it is broken. Operator commands and creative item transfers can still grant the item. Existing configuration key remains for compatibility and no longer controls behavior. Core and Pam build and test tasks passed. Live survival, creative inventory, JEI visibility, book buttons, and server/client interaction require playtesting.
