# V1: kultivierter Kaktus ohne Eigenschaden und Nachbarpflicht

Auslöser: manueller GUI-Export `test-results-2026-12-06 (1).zip`, UI-11b.
Der Nutzer meldete verschwundene Erntedrops, Spielerschaden und unerwünschte
Vanilla-Nachbarbeschränkung für Kaktus in Crop Sticks. Ausgangscommit
`36663f48a17f139739eece444a30e4a36f2620f0`.

## Ursache und Korrektur

- `CropSticksBlock.entityInside` beschädigte jede Entity bei aktivierten Dornen,
  einschließlich gedroppter Produkte. Der Callback berücksichtigt jetzt nur
  lebende Entities; Item-Entities sind auch bei extern aktivierten Dornen sicher
  vor diesem Schadenspfad.
- Die gebündelte `cactus.json` aktiviert keine Dornen mehr. Spieler und Tiere
  bekommen vom gebündelten Crop keinen Kontaktschaden. Externe Datapacks können
  Schaden an lebenden Entities weiterhin ausdrücklich aktivieren.
- `CropConditions.matchesPlantingSite` erzwingt für kultivierten Kaktus keine
  freien Seiten mehr. Konfigurierter Stützboden, Licht und sonstige Datapackregeln
  gelten weiterhin; Vanilla-Kaktusblöcke sind nicht betroffen.
- Die Serverprojektion für JEI liefert für diese Art `SiteRule.NONE`, keine
  Clear-Sides-Aussage. Das alte Enum bleibt für das vorhandene Wireformat erhalten;
  kein Verschieben von Enumwerten oder Ändern der Netzwerkcodierung.
- Der unerreichbare spezielle Ablehnungstext wurde aus der Feedbackauswahl
  entfernt. Lokalisierungsschlüssel bleiben für alte Clients/Packtexte vorhanden.

## Review

Gezielter statischer Review gemäß `CODE_REVIEW_NBT_GUIDELINES.md`: kein Eingriff
in Inventarmengen, Genetik, Seedkomponenten, Savefelder oder Codec. Die
Weltzustandsprüfungen für Boden bleiben vor der gelockerten Standortprüfung.
Zuckerrohrwasser und Pilzlichtausnahme bleiben eigene Regeln. Unbekannte oder
entfernte Arten bekommen weiterhin keinen Dornenschaden. Testbedingungen und
manuelle Wünsche wurden nicht als bereits bestandene Laufzeitabnahme ausgegeben.

## Verifikation und noch nötiger Spielnachweis

Gezielte JUnit-/Kompilierungsprüfung: **16/16 bestanden**, keine Fehler oder
übersprungenen Tests, 06.12.2026, Java 21 / Gradle 9.2.1 / NeoForge 21.1.265.
[Klassen, Testnamen und Reporthashes](test-results/v1-cactus-2026-12-06/targeted-results.json).
Der erste unqualifizierte `test`-Aufruf führte die Coretests aus, scheiterte danach
aber an fehlender `ResourceLocation` im optionalen Farmer's-Delight-Testclasspath.
Der ausdrücklich auf `:test` begrenzte Folgeaufruf war BUILD SUCCESSFUL und
verwendete die erfolgreich abgeschlossenen Core-Ergebnisse (UP-TO-DATE).
Dies ist kein erfolgreiches Add-on-Gate und kein vollständiger Mod-Testlauf.
Die neue Regression liest die echte gebündelte Kaktusregel,
prüft Dornenschaden aus, erhaltene Boden-/Produktzuordnung und korrekte
Serverprojektion; benutzerdefiniertes Opt-in bleibt parsbar. Wiretests prüfen
weiterhin das bestehende Transportformat.

Nach Installation derselben neuen JAR auf Client und Server nur diese kurze
Regression durchführen, keinen vollständigen Smoke wiederholen:

1. In Testwelt auf gültigem Sand-/Kaktusboden einfache Crop Sticks setzen;
   seitlich einen festen Block platzieren. Kaktus pflanzen, Bestand/Block prüfen.
2. Kaktus reifen lassen, einmal ernten und gedropptes Produkt mindestens einige
   Sekunden am Crop liegen lassen: es darf durch diesen Crop nicht verschwinden.
3. In Survival ohne Unverwundbarkeit in den Crop gehen: kein Kontaktschaden.
4. JEI-Regelseite prüfen: Boden-/Lichtregeln erhalten, keine freien Seiten als
   Kaktuspflicht. Nachbarblock entfernen/erneut setzen darf keine falsche Regel
   in die Anzeige bringen.
5. Vergleich außerhalb der Crop Sticks: normaler Vanilla-Kaktus muss weiterhin
   Schaden verursachen, Items zerstören und seine Vanilla-Nachbarregeln behalten.

Keine laufende Server-/Client-JAR installiert, kein Minecraftprozess neu gestartet
und kein Live-PASS durch diese Quellkorrektur behauptet.
