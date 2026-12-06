# Neue Testdatei in Alltagssprache

Für die TestGUI: `test-tracker/AgriCraft-Spieltest-einfach-2026-12-06-v1.7.json`.
Ziel: Crop Genetics 0.2.15-alpha. Keine Änderung der Mod oder ihrer Version.

Vor dem Import bisherigen Durchlauf als ZIP sichern. In der GUI **Tests laden**
wählen und die neue JSON öffnen. Frühere Dateien und Resultate bleiben erhalten.

Die Datei enthält jetzt **alle 48 Fälle der Resttests v1.3 plus den neuen
Erntetest mit Gegenständen in der Hand: 49 Einträge**. Die vorherige Fassung
hatte irrtümlich nur fünf Nachtests erklärt. Jeder Eintrag hat einen verständlichen
Namen, eine kurze Erklärung, konkrete Handgriffe und ein sichtbares **ERWARTET**.
Zucht, Erntemengen, Anzeigen, Neustarts, alte Spielstände und freiwillige
Zusatzmods sind abgedeckt. Multiplayer bleibt wie gewünscht ausgelassen.

Besondere Vorbereitungen heißen ausdrücklich **VORBEREITUNG NÖTIG**. Dort muss
die technische Testhilfe die Testkopie, markierte Stellen und Bedienanleitung
bereitstellen. Der Spieler muss keine Dateien bearbeiten oder Befehle erfinden.
Notwendige technische Kontrollen bleiben als solche benannt; eine Sichtprüfung
ersetzt sie nicht. Die letzten zwei Einträge sind nur Ergebnisübersichten.

Vermuteten Fehler kurz beschreiben und möglichst fotografieren. Fehlt etwas
für einen Teil der Prüfung, Blockiert wählen und im Kommentar festhalten, was
schon funktioniert hat und welcher Teil fehlt. Bereits bestandene unveränderte
Teilprüfungen müssen nicht nochmals durchgespielt werden.

Alle 48 Rest-IDs und die fünf aktuellen Fix-Nachtest-IDs sind enthalten; vier
Fixfälle teilen ihre ID mit dem Restkatalog. Deren Umfänge wurden zusammengeführt,
nicht durch die kurzen Nachtests ersetzt. Eine eigene neue Suite-ID mit
`vollstaendig` trennt diese Fassung von der vorherigen Fünf-Fälle-Datei.
Bereits exportierte Ergebnisse werden nicht verändert oder automatisch neu
bewertet. v1.3 und v1.6 bleiben unverändert. Die technischen Originalschritte
sind zusätzlich als nicht angezeigte Referenz pro Fall enthalten. Bei UI-11b
gilt die aktuelle Kaktuskorrektur statt der historischen Pflicht freier Nachbarn.

Dateiprüfung: JSON, eindeutige IDs, Abdeckung aller 48 Restfälle und aller fünf
Fix-Nachtests, Erwartung je Fall und Originalvalidator der lokalen TestGUI.
Keine neuen Minecrafttests oder Testergebnisse durch Erstellen dieser Datei.
