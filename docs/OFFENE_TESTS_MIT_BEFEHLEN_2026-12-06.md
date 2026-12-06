# Nur offene Tests – v1.9

[In der TestGUI laden](test-tracker/CropGenetics-Offene-Punkte-mit-Befehlen-2026-12-06-v1.9.json).
Vorher den alten Durchlauf als ZIP sichern. Testdatei-Version **1.9** ist nicht
die Modversion; benötigt wird **Crop Genetics 0.2.16-alpha** auf beiden Seiten.

Die Datei enthält 10 Einträge: **3 direkt prüfbar**, 3 noch offene Spezial- oder
Messfälle, 2 optionale Modfälle, 2 noch nicht implementierte Bedienwünsche.
Die 42 im Export bestandenen Einträge werden nicht nochmals aufgeführt.
Die gemeldete erfolgreiche Zucht mit Kind 4/4/4 muss nicht wiederholt werden.
Bei BAL-02 ist der vorhandene Kartoffel-/Karotten-Teilnachweis angerechnet;
nur fehlende Vergleiche bleiben offen. Multiplayer bleibt ausgelassen.
Alte Exporte werden nicht verändert und keine neuen PASS erfunden.

## Die zwei nicht stapelbaren Samen unterscheiden

Alle folgenden Befehle in **deinem Minecraft-Chat nach dem Beitritt**, mit
Operatorrechten. `@s` bedeutet hier dein Spieler, nicht die Serverkonsole.
Diese Befehle **lesen nur**.

Lege den ersten problematischen Samen in den **ersten Hotbarplatz**, den zweiten
in den **zweiten**. Das Spiel zählt diese Plätze intern ab null:

```mcfunction
/data get entity @s Inventory[{Slot:0b}]
/data get entity @s Inventory[{Slot:1b}]
```

Beide vollständigen Ausgaben speichern und dem Testkommentar anhängen. Alternativ
einen Samen in die rechte Hand nehmen, folgenden Befehl ausführen, dann den
anderen auswählen und wiederholen:

```mcfunction
/data get entity @s SelectedItem
```

Einzelne Merkmale des jeweils gehaltenen Samens:

```mcfunction
/data get entity @s SelectedItem.components."cropgenetics:genome"
/data get entity @s SelectedItem.components."cropgenetics:analyzed"
/data get entity @s SelectedItem.components."cropgenetics:original_seed"
```

- `id`: tatsächlicher Gegenstandstyp, etwa `minecraft:carrot` oder
  `cropgenetics:genetic_seed`. Gleiche angezeigte Namen allein reichen nicht.
- `genome`: Pflanzenart und Wachstum/Ertrag/Robustheit. Keine Koordinaten.
- `analyzed`: `1b` heißt analysiert; fehlend oder `0b` heißt nicht analysiert.
- `original_seed`: ursprünglich gespeicherte normale Saat.
- Andere Angaben unter `components` ebenfalls vergleichen. Eigener Name oder
  andere Zusatzmerkmale können das Zusammenlegen verhindern. Nicht extra zum
  Markieren umbenennen und keine Eigenschaften zum Erzwingen eines Stacks löschen.
- `count` und `Slot` dürfen sich unterscheiden; sie verhindern allein kein
  Zusammenlegen. Die Reihenfolge der Datenfelder ist nicht entscheidend.

Ist die Hand leer oder die betreffende Eigenschaft nicht vorhanden, kann der
Lesebefehl melden, dass kein passender Wert existiert. Das ist zunächst ein
Befund, kein Beweis für einen Defekt. Für die Diagnose immer auch die komplette
Itemausgabe sichern. `F3+H` zeigt zusätzlich die Item-ID im Tooltip, ersetzt aber
keinen vollständigen Vergleich.

## Frische Vergleichssamen

Diese optionalen Befehle **erzeugen Gegenstände**. Erst das vorhandene fehlerhafte
Samenpaar sichern; die frischen Samen ersetzen dessen Diagnose nicht.

```mcfunction
/give @s minecraft:carrot 2
/cropgenetics testseed minecraft:carrot_plant 1 1 1
```

Die beiden normalen Karotten und den genetischen Testsamen jeweils einzeln
analysieren. Gleiche vollständig analysierte Samen 1/1/1 sollten anschließend
in Inventar und Saatgutkiste zusammenpassen. Das Testsamenkommando gibt genau
einen unanalysierten Samen aus und braucht einen freien Inventarplatz.

Zum Lesen einer gepflanzten Pflanze enthält die GUI zusätzlich ausfüllbare
X/Y/Z-Befehle für `cropgenetics data genome` und `data get block`.
Die Koordinaten des anvisierten **Blocks** verwenden, nicht die Spielerposition.
Die Mod-Befehlssyntax ist gegen `CropDataCommand.register` geprüft. Die
Vanilla-Lesebefehle folgen der 1.21.1-Datenpfadsyntax; sie wurden beim Erstellen
dieser Datei nicht auf einer laufenden Spielwelt ausgeführt.

## Fehlende Sondervorbereitung

Lesebefehle und Testsamen stellen keine speziell gesperrte Pflanzenstelle,
keine besondere Standortregel und kein neues Artenrezept her. Für solche Fälle
steht ausdrücklich dabei, was die technische Testhilfe vorbereiten muss.
Ohne diese Vorbereitung Blockiert wählen. Analysator-Stapel und die Buchtaste
sind noch nicht implementierte Wünsche und sollen nicht nochmals erfolglos
ausprobiert werden.
