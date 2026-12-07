# Bodenprüfer und Saatgrafiken – 0.2.23-alpha

## Bedienung

Neues herstellbares Item **Bodenprüfer / Soil Probe**, ID `cropgenetics:soil_probe`.
Am Werktisch senkrecht **Glasscheibe → Eisenbarren → Stock** anordnen.
Ein Rechtsklick auf Boden oder Crop Sticks zeigt im Chat die Koordinaten des
wirklichen Bodenblocks und seine Feuchtigkeit, Säure und Nährstoffe.
Unbekannte Werte werden ausdrücklich als unbekannt angezeigt.

Auf bepflanzten Sticks erscheinen zusätzlich die Bodenanforderungen der Art.
Für ein leeres Beet: **Prüfer in Haupthand, Saat in Nebenhand**. Dann werden
Istwerte und Sollwerte getrennt gezeigt. Es werden nur Art und Umweltbedingungen,
keine individuellen Gene ausgegeben. Robustheit kann die Toleranzen erweitern;
der Prüfer erteilt keine pauschale Pflanzfreigabe.

Der Prüfer verändert nichts: keine Bodenbehandlung, kein Itemverbrauch,
keine Haltbarkeit, keine Ernte. Auf Crop Sticks liegt der reine Lesepfad vor
der normalen Item-Ernte. Die bestehende Klassifikation lässt den Prüfer auch
in der Nebenhand nicht versehentlich als passives Ernteitem wirken.
Das Item verwendet eine referenzierte Vanilla-Fernglas-Grafik.

Optionaler Operatorbefehl zum Erzeugen eines Exemplars:
`/give @s cropgenetics:soil_probe 1`. Dieser Befehl erzeugt ein Item; die normale
Benutzung des Prüfers benötigt keine Operatorrechte.

## Genetische Pam-Saatgrafiken

Die Weizensamen-Ersatzgrafik bei Pam-Arten war bestätigt: Das bisherige
Modell-Predicate kannte nur die 42 festen Vanilla-Untertypen. Ein allgemeiner
clientseitiger Modellwrapper verwendet für weitere aktive Arten jetzt das
Itemmodell der tatsächlichen, eindeutig zugeordneten normalen Saat.
Damit gelten Pams eigene Samenbilder in Hand und Inventar/JEI.

Keine Pam-Abhängigkeit, Pam-Klassen oder speziellen Artkennungen im
Hauptmod-Produktionscode. Bekannte Vanilla-Modelle bleiben unverändert.
Aktive Serverliste, eindeutige Saatzuordnung und passende gespeicherte
Herkunft bestimmen den Verweis. Bei fehlender alter Herkunft darf die
eindeutige aktive Zuordnung helfen; bei widersprüchlicher Herkunft,
entfernter oder mehrdeutiger Art bleibt die sichere bisherige Ersatzgrafik.
Keine Komponenten, Namen, Gene oder Counts werden dabei geändert.
Pflanzenbilder im Beet bleiben unverändert.

## Reismeldung und Bodenpflege

Der gehaltene Reissamen wurde live nur lesend geprüft: gültiger genetischer
Pam-Reis, 1/1/1, richtige Herkunft. Anvisierte Sticks bei `(-48,63,-21)` leer;
Boden darunter `wet / slightly_acidic / high`. Das Reisprofil verlangt
mindestens `watery`. Daher korrekte Crop-Sticks-Ablehnung, kein verlorener
Saattyp. Der Nutzer stellte klar: Normale Pam-Saat wurde auf **normalen Acker**
gepflanzt, nicht in dieselben Sticks. Das ist Pams eigener Pflanzpfad.
[Unveränderte reine Lesebelege](test-results/soil-probe-0223-2026-12-07/rice-soil-readonly.json).

Ein erfolgreicher Wassereimer-Klick auf die Sticks hebt den bekannten Wert um
eine Stufe, hier wet → watery. Eine normale Trocknungsaktion fehlt noch.
`/cropgenetics soil clear X Y Z` entfernt nur den gespeicherten Override und
stellt das geladene Standardprofil wieder her (Acker: wet). Ein gezielter
Operator-Setter kann trocken setzen, verändert dabei aber alle drei benannten
Kategorien. X/Y/Z sind die **Bodenkoordinaten**, keine Spielerposition/Gene.

## Historisches Wasserbeet

Für AgriCraft **1.7.10** ist ein Water Pad belegt: Schaufel-Rechtsklick auf
Ackerboden. Der Entwickler bestätigt die Mechanik im
[Originalforum](https://forum.feed-the-beast.com/threads/1-7-10-agricraft.50964/page-74);
der [offizielle 1.5.0-Changelog](https://www.curseforge.com/minecraft/mc-mods/agricraft/files/2284130)
nennt außerdem die Rückwandlung per Schaufel zu Erde. Das ist keine Behauptung
über alle historischen Versionen. Dieser sichtbare Wasserboden ist im
aktuellen Port **nicht implementiert**; Eimer-Pflege ändert bislang den
gespeicherten Bodenwert. Kein stiller Austausch der Boden-/Reisregeln.

## Verifikation und Review

Hauptmod **264/264**, danach Pam **20/20** mit realer Pam-Crops-JAR 1.0.9;
beide Builds grün. Neue Modellquellen-Tests: aktive eindeutige Herkunft,
fehlende alte Herkunft, widersprüchliche Herkunft, unveränderte Vanilla-Modelle,
Reload/Logout und mehrdeutige Regeln. Reale Pam-Prüfung deckt alle 97
Saatmodell-Zuordnungen und Rice-WET/WATERY-Verhalten bei Strength 1 ab.
Neue Bodenprüfer-Tests prüfen tatsächliche vs. erforderliche Werte,
unbekannte Werte und lesbare Legacy-Kategorie-Aliase. Probe in bestehendem
Ernte-Interaktionstest für beide Hände enthalten.

Statisches Review nach `CODE_REVIEW_NBT_GUIDELINES.md`: keine Pflanzenregeln,
Genetik, Spielerkomponenten oder gespeicherten Bodenwerte durch Anzeige/Prüfer
verändert. Derselbe serverseitige Soil-Provider wie beim Wachstum; keine
erfundenen Standardproben oder erzwungenen Chunkloads. Der Model-Wrapper nutzt
die tatsächliche NeoForge-21.1.265-API, nur im physischen Client geladen; keine
Kopie fremder Texturen oder rekursive Modellwahl des genetischen Items selbst.

Beide JARs Version 0.2.23-alpha; Pam benötigt exakt Hauptmod 0.2.23-alpha.
[Nachweis/Hashes](test-results/soil-probe-0223-2026-12-07/verification.json).
Neue [TestGUI-Datei v1.16](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-07-v1.16.json)
mit 16 eindeutigen offenen Fällen vom Originalvalidator akzeptiert. Ältere
Dateien und Ergebnisse bleiben erhalten. GUI-/Handdarstellung und Prüfer-
Interaktion noch nicht als neuer Spiel-PASS gewertet. Aktueller Datei-/
Startnachweis gehört in die Deploymentberichte des Tester-Repositories.
