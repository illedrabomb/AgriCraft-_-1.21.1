# Pam-Reis fehlt in der Saatliste – 0.2.22-alpha

**Ursache bestätigt:** Kreativregister und JEI-Extra-Zutaten verwendeten nur
die feste Liste der 42 Vanilla-Modellvarianten. Die 97 aktiven Pam-Arten waren
zwar analysierbar und pflanzbar, aber nicht als genetische Saat in diesen
Listen registriert. Zusätzlich enthält Pam Crops 1.0.9 nur englische Namen:
Reis hieß dort `Rice`.

## Korrektur

- Gemeinsamer `SeedBrowserCatalog` verwendet ausschließlich die aktuelle
  öffentliche Serverprojektion. Keine Pam-Spezialfälle oder Fremdmod-Abhängigkeit
  in der Hauptmod. Im Standard mit Pam: **139 Arten statt 42**.
- Jede Anzeige ist eine neue, unanalysierte 1/1/1-Vorlage mit genau einem Item.
  Bei genau einer öffentlichen Saatzuordnung wird ihre Herkunft übernommen;
  mehrdeutige/fehlende Zuordnung wird nicht geraten. Keine privaten Spielergene.
- JEI ergänzt und entfernt Art-Untertypen über die tatsächliche Runtime-API.
  Wiederholte identische Snapshots erzeugen keine erneuten Zutatenänderungen.
  Logout, fehlende/ungültige Regeln und Weltwechsel entfernen alte Varianten.
- Kreativregister und globale Kreativsuche werden nach Regeländerung neu
  aufgebaut. Ein bereits offenes Kreativmenü gegebenenfalls schließen/öffnen;
  es wird nicht automatisch geschlossen und kein Cursorstack angefasst.
- Pam-Add-on ergänzt deutsche Bezeichnungen für Reisprodukt, Saat und Pflanze.
  In englischer Sprache heißt es weiterhin Rice. Keine vollständige deutsche
  Übersetzung sämtlicher Pam-Items behauptet.

## Mutationen und Reis

Das vorhandene Rezept bleibt **Pam-Roggen + Vanilla-Zuckerrohr → Pam-Reis**.
33 Pam- und 38 Vanilla-Rezepte unverändert. Alle 42 + 97 Pflanzen aktiv ergeben
139 Arten und 71 Rezepte. Reis benötigt weiterhin mindestens `watery` und die
übrigen geladenen Standortbedingungen; eine gefundene Saat hebt diese nicht auf.

Genetischer Reis ist ein Untertyp von `cropgenetics:genetic_seed` mit Art
`pamhc2crops:rice_plant`. Der normale Eingangssamen ist
`pamhc2crops:riceseeditem`. Eine Item-ID `cropgenetics:rice_seed` existiert nicht.

## Nachweise und Grenzen

Hauptmod **259/259**, danach Pam **20/20** Tests mit tatsächlicher Crops-JAR 1.0.9;
beide Builds erfolgreich. Neue Tests prüfen Reissaat-Vorlage, Herkunft, Count,
unabhängige Kopien, entfernte Arten, fehlende Regeln, Wiederholung und
mehrdeutige Herkunft. Der reale kombinierte Pam-Katalogtest verlangt jetzt alle
139 Anzeigevarianten, die Reissaat-Herkunft und das tatsächliche Reisrezept.

Minecraft-/NeoForge-APIs gegen die lokalen 21.1.265-Quellen geprüft, JEI-
Runtime-Methoden gegen die tatsächlich verwendete 19.64.0.455-API. Statisches
Review nach `CODE_REVIEW_NBT_GUIDELINES.md`: nur öffentliche synthetische
Saatvorlagen; keine Änderung von Inventaren, Genetik, Journalentdeckungen,
Pflanzenregeln, RPCs oder Persistenz. JEI bleibt optional und isoliert geladen.

Kein neuer Spiel-PASS oder erfolgreiche Reiszüchtung aus dem Build abgeleitet.
Die [neue v1.15 mit 14 Nachtests](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-07-v1.15.json)
enthält die bisherigen offenen Fälle und einen zusätzlichen Reis-/Listenfall;
Original-TestGUI-Validator akzeptiert die Datei. Vorgängerversionen erhalten.

Beide JARs Version **0.2.22-alpha**; Pam erfordert exakt diese Hauptmodversion.
Kandidaten unter `D:\local-agent\minecraft\seed-browser-0.2.22-alpha-2026-12-07`.
[Buildlogs, JUnit und Hashes](test-results/seed-browser-0222-2026-12-07/verification.json).
Der letzte bestätigte Dateiaustausch vor diesem Fix war 0.2.21 auf Client und
Server, sechs Writes, mit Welt-/JAR-Sicherung. Aktueller Auslieferungs-/Startstatus
gehört ins Tester-Deploymentprotokoll; ein Start war vor der Nutzerunterbrechung
noch nicht erfolgt.
