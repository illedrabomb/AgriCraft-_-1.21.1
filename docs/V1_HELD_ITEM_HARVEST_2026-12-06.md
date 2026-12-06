# V1: Ernten mit gewöhnlichem Gegenstand in der Hand

Auslöser: Bedienwunsch im manuellen GUI-Export UI-11b, anschließend vom Nutzer
zur nächsten Umsetzung freigegeben. Ausgangscommit
`6f7c1ca246a3e9d8f31338ae91939153642dfb6c`.

## Verhalten

Ein gewöhnlicher Haupt-Hand-Rechtsklick auf bepflanzte Crop Sticks darf ernten,
ohne den gehaltenen Gegenstand zu verbrauchen, zu platzieren, zu essen oder zu
beschädigen. Dazu zählen Materialien, normale Blockitems, konventionelle
Werkzeuge, genetische Seeds und Essen. Unreife Pflanzen bzw. Gourd-Stängel ohne
bereite Frucht ergeben einen No-op; bei einem unzulässigen Seedversuch bleibt
die bisherige konkrete Pflanzmeldung erhalten.

Knochenmehl und Eimer durchlaufen weiterhin zuerst ihre Wachstums-/Bodenpflege-
Behandlung. Bögen, Schilde, Tridente, Tränke, Angel, Fernrohr, Pinsel, Bücher
und andere aktive Items werden nicht durch eine Ernte abgefangen. Ein aktives
Item in der Nebenhand verhindert ebenfalls diese neue Ernteabkürzung, damit
seine Bedienung nicht verschluckt wird. Eine passive Fackel/gewöhnliches Item
in der Nebenhand darf dagegen bleiben. Die vorhandene Leere-Hand-Interaktion
zum Entfernen einer oberen Kreuzlage erfordert weiterhin leere Hände.

Mit Sneak bleibt Minecrafts vorhandener Item-Benutzungs-Bypass verfügbar;
zum Essen oder absichtlichen Platzieren also woanders zielen bzw. diesen
normalen Bypass verwenden. Keine globale Änderung von Itemverhalten.

## Ablauf und Datenreview

`CropHarvestInteractionRules` klassifiziert die Hände. Nicht erkannte
spezialisierte Item-Unterklassen ohne gewöhnlichen Block-/Werkzeug-/Essenspfad
bleiben vorsorglich im ursprünglichen Itempfad. Integrationen können zusätzlich
`#cropgenetics:harvest_interaction_passthrough` ergänzen, etwa für einen
Block-/Werkzeuggegenstand mit eigener Crop-Pflege. Der Tag ist standardmäßig leer.
Es gibt keine universelle Aussage über sämtliche fremden Moditems.

Der gewöhnliche Haupt-Hand-Pfad konsumiert die Blockinteraktion bereits auf
Client und Server. Dadurch wird auf unreifen Pflanzen nicht versehentlich ein
Block daneben platziert oder Essen verbraucht. Nur der Server ruft den
gemeinsamen bisherigen Erntepfad auf. Erfolgreicher Klick fällt nicht noch einmal
in `useWithoutItem` und zahlt deshalb nicht doppelt aus.

`harvestCrop` enthält die bisherigen Reife-, Fruchtbesitz-, Stage-Remap- und
Commitprüfungen. Produkte werden wie zuvor erst nach bestätigtem Stage-/Frucht-
Übergang erzeugt. Abgelehnte Knochenmehl-/Eimeraktionen gelangen weiterhin nicht
als Ersatzhandlung zur Ernte. Pflanzen, Genetik, Boden, Produkte und Counts
werden nicht vom gehaltenen Itemtyp abhängig neu berechnet.

Statischer Review gemäß `CODE_REVIEW_NBT_GUIDELINES.md`: kein neuer Save-/Codec-
oder Inventartransferpfad, keine Mutation der gehaltenen Stackkomponenten.
Verifizierte Minecraft-1.21.1-Dispatchfolge: `useItemOn` vor `useWithoutItem`
(nur Haupt-Hand-Fallback) und vor gewöhnlichem `ItemStack.useOn`.

## Tests und Nachtest

Ersten gezielten Lauf nicht als grün ausgeben: 13/14 bestanden, ein Testsetup
versuchte eine neue Item-Unterklasse in bereits eingefrorener Registry zu
erzeugen und scheiterte vor der eigentlichen Prüfung. Dieser Test benutzt jetzt
registrierte Spezialitems ohne lange Benutzungsanimation. Kein Produktivfix
zum Umgehen des Testfehlers. Abschließend **230/230 Core-JUnit-Tests und :build erfolgreich**, 0 übersprungen (Java 21 / Gradle 9.2.1 / NeoForge 21.1.265). [Klassen, Reporthashes und Kandidat](test-results/v1-held-item-harvest-2026-12-06/results.json).

Nach Installation derselben neuen JAR auf Client/Server nur diesen neuen
Umfang prüfen, vorhandene vollständige Wachstumstests nicht wiederholen:

1. Reife Karotte/Weizen mit bekannter Genetik und leerem Dropbereich vorbereiten.
   Stein in Haupt-, Fackel in Nebenhand. Einmal rechtsklicken: normale Ernte,
   unveränderte gehaltene Stacks; Standardpflanze geht auf Erntestufe zurück.
2. Sofort noch einmal auf unreife Pflanze klicken: kein neuer Ertrag, kein
   Stein platziert. Mit Karotte in Haupt-Hand ebenfalls kein Essenverbrauch.
3. Erneut reifen lassen und mit Hacke ernten: kein Haltbarkeitsverbrauch.
4. Bereite Kürbis-/Melonenfrucht mit gewöhnlichem Item einmal ernten: Stage 7
   bleibt, fruit true→false, genau eine reguläre Produktauszahlung.
5. Mit Bogen/Shield/Spezialitem eigene Aktion prüfen. Knochenmehl auf reife
   Pflanze kann regulär Boden behandeln, darf dabei aber keine Ernte auslösen;
   auch am Nährstoff-Cap ohne Behandlung keine automatische Ersatzernte.
6. Leere doppelte Sticks mit Stein rechtsklicken: obere Lage nicht entfernen.
   Hände leeren, erneut klicken: genau bisheriger Lagenwechsel/Stickrückgabe.

Noch kein Spielnachweis und keine laufenden Instanzen durch diese Quelländerung
aktualisiert. Der ältere bereitgelegte Vier-Fix-Kandidat bleibt unverändert;
der neue Kandidat wird gesondert abgelegt und gehasht.
