# V1: einheitlicher Seedtyp nach Karottenanalyse

Auslöser: GE-13-Kommentar und zwei Bilder im manuellen GUI-Export vom
06.12.2026. Die analysierte normale Karotte blieb `minecraft:carrot` und damit
essbar; ein aus Abbau/Testseed stammender genetischer Seed war dagegen
`cropgenetics:genetic_seed`. Gleiche angezeigte Gene ändern diese unterschiedliche
Itemidentität nicht und erlauben deshalb kein gemeinsames Stapeln.

## Korrektur und Datenintegrität

Der Analyzer speichert auf dem logischen Server nach Analyse eine Kopie mit
kanonischer genetischer Seedidentität. `CropItems.analyzedSeedCopy` verwendet
die bestehenden verlustfreien Herkunfts-/Genomprüfungen, erhält die Anzahl und
verändert den übergebenen Inputstack nicht. Der normale Containerpfad kopiert
und begrenzt den gespeicherten Stack weiterhin wie bisher.

- Unveränderte registrierte normale Saat erhält 1/1/1 und die echte Original-ID;
  nach Analyse liegt ein genetischer Seed ohne Karotten-Food-Defaults vor.
- Alte bereits analysierte normale Karotten werden beim erneuten Einlegen
  normalisiert, behalten aber ihre tatsächlichen Gene und ihre Herkunft.
- Bestehende genetische Seeds werden kopiert/analysiert, nicht neu erzeugt;
  zusätzliche Komponenten und individuelle Gene bleiben erhalten.
- Fremde Komponentenpatches auf normalen/alten Seeds verhindern eine verlustige
  Itemkonversion. Solche Altfälle können weiterhin absichtlich nicht mit
  komponentenanderen Seeds stapeln. Kein automatisches Löschen unbekannter Daten.
- Keine globale Migration von Spielerinventaren/Saves. Ein im Analyzer gespeicherter
  Altstack wird beim erneuten Einlegen behandelt, nicht beim bloßen Weltladen.
- Clientvorhersage/Displaypaket übernimmt keine autoritativen Gene. Nur der
  reguläre Menüabgleich erhält den tatsächlichen konvertierten Stack.

Die Analyzer-Saatgutkapazität bleibt bei einem Item. Mehrere gleichzeitig
analysieren ist ein separater Bedienwunsch; diese Korrektur ändert nicht
nebenbei die Slot-/Shift-Klick-Mengenverträge.

## Verifikation

**22/22 gezielte Core-JUnit-Tests bestanden**, 06.12.2026, Java 21 / Gradle 9.2.1 / NeoForge 21.1.265. BUILD SUCCESSFUL, :test tatsächlich ausgeführt. [Testklassen und Reporthashes](test-results/v1-analyzed-seed-2026-12-06/targeted-results.json). Neue Tests prüfen normale
Karotte samt Input-Unveränderlichkeit und Stapelgleichheit, alte Gene/Herkunft,
fremde Komponenten, unangetastete unbekannte Items und idempotente Behandlung
bereits genetischer Seeds. Vorhandene Mengen-/Slot-/Papierrezepttests laufen
gezielt mit. Statischer NBT-/Component-Review: keine neue Codec-/Saveversion,
keine ungeprüfte Übernahme fremder Komponenten, keine Zähländerung im Helfer.

## Kurzer Nachtest nach gemeinsamer JAR-Installation

1. Einen normalen Karottengegenstand in Survival in den Analyzer legen und
   entnehmen: genetischer Karottenseed, 1/1/1, analysiert, kein Food-Tooltip.
2. Einen genetischen 1/1/1-Karottenseed mit derselben Original-ID analysieren:
   beide müssen im Inventar/Seed Chest stapeln, Summe exakt erhalten.
3. Eine alte analysierte Karotte mit bekanntem abweichendem Genom erneut einlegen:
   neuer Seedtyp, exakt die alten Gene, keine Neuwürfelung.
4. Unterschiedliche Gene/Analyseflags/Original-IDs oder echte fremde Komponenten
   bleiben getrennt; Rückwandlung mit Papier erhält die reguläre Originalkarotte.

Kein Live-PASS und keine Installation durch diese Quellkorrektur.
