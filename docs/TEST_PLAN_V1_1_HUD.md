# 1.1 – Crop-Stick-HUD und optionale Integrationen

Status NOT RUN. Testmatrix: keine Overlay-Mod, Jade allein, WTHIT allein, beide soweit gemeinsam lauffähig; Singleplayer und Dedicated Server mit passender Modliste. Native HUD bei aktiver Overlay-Mod gemäß bestehender Konfiguration prüfen. Build-ID, Modversionen, Screenshots und Logs dokumentieren.

| ID | Aktion | Erwartung |
|---|---|---|
| HUD-01 | Leere einfache und doppelte Crop Sticks ansehen | Kein Seed-Icon und keine Genwerte |
| HUD-02 | Unanalysierten gewöhnlichen Seed pflanzen | Art-Icon, Name, Stufe und Nicht analysiert; keine Genwerte |
| HUD-03 | Analysierten Seed pflanzen | Art-Icon, Name, Stufe, korrekte Growth/Gain/Strength |
| HUD-04 | Gepflanzten Seed mit Handanalyzer untersuchen | Anzeige aktualisiert sich ohne Neupflanzung |
| HUD-05 | Neu entstandene Kreuzung ansehen | Keine Genwerte vor Analyse |
| HUD-06 | Art mit keinem verfügbaren Seed-Mapping ansehen | Generisches Seed-Icon, richtige Art, keine zusätzlichen Daten |
| HUD-07 | Pflanze wachsen lassen und ernten | Stufe aktuell, Icon unverändert |
| HUD-08 | Pflanze entfernen und andere Art pflanzen | Keine alte Anzeige oder Genwerte |
| HUD-09 | Zweiter Client beobachtet Analyse/Ernte | Synchronisierte Anzeige; keine vorzeitige Offenlegung |
| HUD-10 | Server ohne Jade/WTHIT, Client mit jeweils optionaler Mod testen soweit kompatibel | Kein Pflichtdependency oder Classloading-Fehler |
| HUD-11 | DE/EN, verschiedene GUI-Skalierungen | Lesbare Zeilen, keine Überlappungen |
| HUD-12 | Serverkatalog neu laden/erneut verbinden | Seed-Mapping aktualisiert, keine falsche alte Art |

Keine öffentliche Support-Zusage bis zur Validierung. HUD-02/03 überlappen BOOK-39; bei konsolidierter Suite deduplizieren.
