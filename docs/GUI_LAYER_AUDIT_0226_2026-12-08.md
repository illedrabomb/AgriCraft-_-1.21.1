# GUI-Ebenenprüfung – 08.12.2026, Kandidat 0.2.26-alpha

Geprüfter Ausgangscommit: `dabcd90a2f8d39a13c94c4dce254fef8c893dacd`.
Umfang: Journal separat/eingebettet, Analyzer mit/ohne Kiste, Bedingungstabellen,
JEI-Widget und genetische Saatdekoration. Kein ungefragtes Oberflächen-Redesign.

## Gefundene und korrigierte Fehler

| Priorität | Befund | Korrektur |
| --- | --- | --- |
| Hoch | JEI zeichnet seine Tabelle mit verschobener Pose. `GuiGraphics.enableScissor` erwartet aber Fenster-GUI-Koordinaten und wendet diese Pose nicht selbst an. Der alte Aufruf konnte die Tabelle am falschen Bildschirmbereich abschneiden. | `GuiClip` transformiert die vier Ecken mit der aktuellen Pose, rundet die Grenzen nach außen und übergibt Fensterkoordinaten. Journal und JEI verwenden denselben Pfad. Scissor wird auch bei Fehlern per finally zurückgenommen. |
| Mittel | Journal zeichnete Tooltips direkt beim Zeichnen einer Listenzeile oder Rezeptkarte. Danach kamen weitere Karten, Items, Tabellen und Buttons. Ein hoher Tooltip-Z-Wert allein verhindert keine Überzeichnung: Minecraft schaltet beim Flush den Tiefentest aus. | Tooltip-Anfragen werden pro Frame gesammelt und erst nach vollständigem `Screen.render` gezeichnet. Der konkrete Boden-Tooltip hat Vorrang vor der umgebenden Pflanzenkarte. Nächster Frame verwirft den alten Hovertext. |

Referenz: lokale Minecraft-1.21.1-/NeoForge-21.1.265-Originalquellen,
`GuiGraphics.enableScissor`, `applyScissor`, `flush`, `renderItem`,
`renderTooltipInternal`, `Screen.render`/`renderWithTooltip` und
`AbstractContainerScreen.render`; JEI 19.64.0.455 zeichnet Widgets relativ zu
ihrer Widget-/Rezeptposition. Die Korrektur setzt keine erfundenen globalen
Z-Ebenen voraus und deaktiviert den Tiefentest nicht dauerhaft.

## Tatsächliche Zeichenfolge nach der Korrektur

- **Journal:** Bildschirmhintergrund → Buchrahmen → Seitenflächen/Inhalt mit
  Items/Text → Scrollbalken → native Widgets/Buttons → manuelle Hover-Tooltips.
  Native Widget-Tooltips bleiben im abschließenden Minecraft-Pass.
- **Buch im Analyzer:** Der Analyzer zeichnet seinen verdeckten Unterbau und
  Slots nicht zusätzlich. `journal.render` enthält nun selbst den abschließenden
  manuellen Tooltip-Pass; er hängt nicht davon ab, dass das eingebettete Buch
  selbst der aktive Minecraft-Screen ist.
- **Analyzer:** native Hintergrund-/Widget-/Slot-/Beschriftungs-/Cursorfolge
  unverändert. Die Skalierungspose wird vor den normalen Item-Tooltips beendet;
  diese verwenden Fensterkoordinaten. Kein eigener Z-Offset über dem Cursor.
- **Tabellen:** Zeilenflächen vor Text/Bodenicons, Scissor in Fensterkoordinaten,
  anschließend Scissor-Rücknahme und Scrollbalken. Keine Abschneidefläche bleibt
  für spätere Tooltips oder andere Widgets aktiv.
- **JEI:** dessen eigene Positions-/Poseverwaltung bleibt erhalten; geändert
  wird ausschließlich die Umrechnung für Scissor. Native Slots/Pfeile werden
  nicht in eine neue globale Ebene verschoben.
- **G-Marker:** unverändert als native Itemdekoration links oben. Er erzeugt
  keine zusätzlichen Item-/Genkomponenten und liegt nicht auf der Mengenanzeige
  rechts unten. Diese Prüfung betrifft GUI-Items, keine Welt-/Pflanzenebenen.

## Nachweise und Grenzen

Vier neue Geometrietests prüfen unveränderte Journal-Koordinaten, die tatsächliche
JEI-Verschiebung plus Skalierung, negative/gespiegelte/fractionale Grenzen und
leere Flächen ohne Mutation der Elternmatrix. Drei Tooltip-Tests prüfen die
Priorität überlappender Hoverbereiche, das Entfernen alter Frames und unabhängige
Snapshots der später gezeichneten Texte.

Finale Counts, Logs und JAR-Hashes:
[Verifikation](test-results/gui-layers-0226-2026-12-08/verification.json).
Hauptmod-Gate vor separatem Pam-Gate; beide JARs erhalten die neue eingebettete
Version 0.2.26-alpha, Pam verlangt genau diese Hauptmodversion.

**Kein visueller Spiel-PASS:** Mathematik, Queue-Verhalten und statische
Renderpfadprüfung ersetzen keinen echten Client-Screenshot. Die sechs gezielten
[Nachtests v1.19](test-tracker/CropGenetics-Gesamtpaket-Nachtest-2026-12-08-v1.19.json)
enthalten zusätzliche Schritte für Vordergrund-Tooltips und JEI-Clipping bei
verschiedenen GUI-Skalen. Alte Nutzerergebnisse bleiben unverändert.
Keine Welt-/Inventar-/NBT-/Netzwerkänderung; keine neue Installation in diesem
Arbeitspaket. Kandidaten werden separat bereitgestellt, nicht unter 0.2.25
ausgeliefert. Der letzte Deploymentnachweis im Tester bleibt davon getrennt.
