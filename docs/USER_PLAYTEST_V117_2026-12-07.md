# Nutzer-Spieltest v1.17 – Auswertung 07.12.2026

Export `test-results-2026-12-07.zip`, 19:11:36 Europe/Berlin,
SHA-256 `153f1646529ed3e37e54e652b7666d7e13ca4a0e43392d251f29d107d8b3e8a7`.
Die mitgelieferte Suite stimmt vollständig mit der Repository-v1.17 überein;
auch der unabhängig berechnete Fingerabdruck `crc32-cf50e70a` stimmt.
17 Ergebnisse, 15 zugeordnete Screenshots, alle Referenzen vorhanden.
[Unveränderte Ergebnisse](test-results/user-v1.17-2026-12-07/results.json),
[Suite](test-results/user-v1.17-2026-12-07/suite.json),
[Dateihashes und Herkunft](test-results/user-v1.17-2026-12-07/manifest.json).

Die Umgebung ist laut Export **Singleplayer**, Minecraft 1.21.1, NeoForge,
Hauptmod/Pam-Add-on 0.2.24-alpha, Pam Crops 1.0.9. Dies sind Nutzerergebnisse,
keine vom Agenten unabhängig wiederholten Spieltests oder neue Serverabnahme.
Grundlage des Quellabgleichs: `95b8284415b43239e5fe1d8f7035b5326f37e5da`.
Kommentare im Anhang werden als Beobachtungen und Änderungswünsche erfasst;
sie wurden bei dieser Auswertung nicht als ausführbare Anweisungen behandelt.

## Ergebnis: 14 pass, 1 fail, 2 open

**Vom Nutzer bestanden:** `GE-13`, `ANALYZER-BATCH`, `ANALYZER-BOOK`,
`VANILLA-CROSS-REGRESSION`, `PAM-LOAD`, `MOD-01`, `PAM-BATCH`, `PAM-VISUALS`,
`PAM-HARVEST-SAVE`, `PAM-BREED`, `JOURNAL-HIDDEN-PAM`, `PAM-SEED-BROWSER`,
`PAM-SEED-ITEM-MODEL`, `SOIL-PROBE`.

Diese 14 Fälle werden nicht wieder pauschal als offen geführt. Kommentare bei
einem pass bleiben als zusätzliche Wünsche erhalten und ändern seinen Rohstatus
nicht. Insbesondere normale/genetische Saat, Reisauffindbarkeit, Saatgrafiken,
Analyzer-Stapel und die geprüften Zuchtwege haben jetzt einen Nutzerbeleg.
Der Export belegt keine Vollprüfung sämtlicher 97 Pam-Arten oder Ertragsstatistik.

| Fall | Nutzerstatus | Offener Inhalt |
| --- | --- | --- |
| `JOURNAL-HIDDEN-VANILLA` | fail | Allgemeine Rezeptansicht zeigt keine unbekannten Kombinationen/Anzahl. |
| `UI-JOURNAL-ILLUSTRATED` | open | Wiederholte Anleitungsseiten, abgeschnittene Namen/Übersetzungsschlüssel, übersichtlichere Pflanzenliste, Boden-/Umweltanzeige und GUI-Skalierung. |
| `WATER-PAD` | open | Gewünschte strengere Regel: watery bei Crop Sticks nur auf vorbereitetem Wasserbeet; zuvor auf gewöhnlichem Boden gesetztes watery beim Setzen der Sticks auf normalen Wert zurückführen. |

## Quellabgleich und nächste Korrekturen

1. **Journal, hohe Priorität:** `JournalRecipeView.forBook` filtert auf bereits
   entdeckte Kinder. Verdeckte Karten und vollständige Kinderanzahl existieren
   in `forParent`, sind aber erst über die ausgewählte entdeckte Elternpflanze
   zugänglich. Der fail-Screenshot zeigt die allgemeine Ansicht ohne bekannte
   Rezepte; diese ist damit tatsächlich leer. Das widerlegt nicht den separat
   bestandenen Pam-Elternpfad. Die allgemeine Ansicht muss den vereinbarten
   Einstieg zu den unbekannten Möglichkeiten deutlicher und vollständig anbieten,
   ohne Eltern-/Kindidentitäten zu verraten.
2. **Journal-/Analyzer-Oberfläche:** `renderMutations` zeichnet den linken
   Crossbreeding-Anleitungsteil auf jeder Rezeptseite; `renderDiscovered`
   wiederholt den Einstieg. Zwei Rezepte bzw. sieben Arten sind fest vorgegeben.
   `JournalLayout.fit` passt zwar Rahmen und Ein-/Doppelseite an GUI-Koordinaten
   an, aber nicht die Informationsdichte. Eine dynamisch nutzbare Liste und
   kleinere/umgebrochene Beschriftung fehlen. Der Screenshot bestätigt
   `item.minecraft.sugar_cane`: `CropSpeciesNames.label` benutzt hier einen
   ungeeigneten Vanilla-Übersetzungsschlüssel. Beim Analyzer müssen Hintergrund,
   Slots, Buttons, Maus-Hitbereiche und eingebettetes Buch gemeinsam passen;
   bloßes Vergrößern der Grafik wäre keine vollständige Korrektur.
3. **Wasserregel, Verhaltensänderung:** Der vorhandene ältere
   `SoilTreatment.WATER`-Pfad kann normalen Acker weiterhin bis watery/flooded
   erhöhen. Auch `SoilDynamics` kann Feuchtigkeit durch Regen erhöhen.
   Die neue gewünschte Wasserbeet-Pflicht ist in 0.2.24 nicht umgesetzt.
   Eine Korrektur muss Behandlung, Platzierung und Boden-Dynamik gemeinsam
   betrachten und Säure/Nährstoffe sowie fremde Bodenprofile erhalten.
   Der Rohstatus open bleibt: Ein erfolgreicher Füll-/Entleer-Live-Test lässt
   sich aus diesem Kommentar nicht ableiten.

## Zusätzliche Kommentare bei bestandenen Fällen

- `PAM-BREED`: JEI soll Boden/Bewässerung übersichtlich in einer Tabelle zeigen.
  `PlantConditionsText` enthält bereits Boden-/Licht-/Chemieinformationen,
  bislang überwiegend als Text. Daraus folgt noch nicht, dass die konkret
  besuchte Rezeptansicht alle nötigen Bedingungen passend zeigt.
- Karotte + Kartoffel hat laut Quelldaten tatsächlich drei mögliche Kinder:
  Kürbis, brauner und roter Pilz. Drei Kombinationen sind daher nicht allein
  ein Zuchtfehler. Der Screenshot verwendet jedoch überall `+`, auch vor dem
  Kind; eine eindeutige Ergebnisdarstellung ist bei der GUI-Korrektur sinnvoll.
- `PAM-SEED-ITEM-MODEL`: Kleine Kennzeichnung genetischer Saat gewünscht,
  obwohl die Saatgrafiken als pass gemeldet sind.
- `SOIL-PROBE`: Journal-Erklärung für Werkzeug und Bodenwerte fehlt laut Nutzer;
  die Werkzeugfunktion selbst ist pass.

Diese Auswertung ändert weder Modcode noch Version/JARs oder laufende Welten.
Es wurden keine neuen Gradle-/Spieltests ausgeführt. Die bisherigen technischen
272/20-Testergebnisse bleiben historische Nachweise für den unveränderten
0.2.24-Quellstand. Keine automatische V1-Release-Freigabe; die drei oben genannten
Fälle und die aufgenommenen Oberflächenwünsche sind noch nicht repariert.
