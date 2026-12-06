# V1: scharfes Journal und zugängliche Zuchtkombinationen

Auslöser: UI-08-Bild im manuellen Export vom 06.12.2026: Buchtext unscharf,
gemeldete fehlende artübergreifende Zuchtlinks. Ausgangscommit `0888f7d76`.

## Konkreter Renderfehler

Der bisherige `SeedJournalScreen.render` zeichnete Hintergrund und Buchinhalt
und rief anschließend `super.render` auf. Die verwendete Minecraft-1.21.1-
Implementierung von `Screen.render` ruft selbst `renderBackground` auf; darin
laufen Hintergrund-Unschärfe und Menühintergrund. Dadurch wurde nach dem
Buchtext nochmals Unschärfe angewendet. Anschließend gezeichnete Buttons
blieben scharf, passend zum eingesandten Bild.

Die Buchzeichnung liegt jetzt in `renderBackground` nach genau einem Aufruf
des Vanilla-Hintergrunds. Die geerbte `Screen.render` zeichnet danach die
Bedienelemente. Keine globale Änderung der Unschärfeeinstellung; andere
Minecraft-Bildschirme bleiben unverändert. Methodenfolge anhand der lokalen
NeoForge/Minecraft-1.21.1-Quellen geprüft, Kompilierung zusätzlich ausgeführt.

## Zuchtlinks und tatsächliches Standardrezept

Auf der Artseite führt der Zuchtlink-Zähler jetzt als Schaltfläche zur Seite
mit vollständigen Eltern + Eltern → Kind-Kombinationen. Bei mehreren Links kann
weitergeblättert werden. Der frühere reine Kindname war keine vollständige
Rezeptdarstellung. Bei null bekannten Links ist die Schaltfläche deaktiviert.
Die leere Rezeptseite erklärt DE/EN, dass ein aktives Rezept und alle drei
beteiligten Arten in genau diesem Buch erforscht sein müssen; Text wird umbrochen.

Unveränderte Datenschutz-/Entdeckungsregel: Der Client benutzt nur bereits
serverseitig freigegebene Journal-Mutationsdaten. Keine Anzeige unbekannter
Arten, keine lokale Erfindung von Datapackrezepten und keine neuen Netzwerkdaten.
Die Liste ist weiterhin der Snapshot des geöffneten Buchs; nach Analyse/Reload
das Buch neu öffnen.

Mitgeliefert ist unter `data/cropgenetics/cropgenetics/mutations/carrot.json`
die Kombination **Weizen + Kartoffel → Karotte**, Artenchance 0,75.
Für roten Pilz gibt es dort keinen Mutationslink. Das eingesandte Bild mit
„Red Mushroom / Known breeding links: 0“ beweist deshalb keinen Filterfehler.
Das bedeutet nicht, dass die gemeldete allgemeine Rezeptlücke ohne Nachprüfung
als behoben oder unbegründet abgehakt wird.

## Präziser kurzer Nachtest

1. Journal in den Analyzer legen. Nacheinander einen Weizensamen, eine Kartoffel
   und eine Karotte analysieren, jeweils entnehmen. Dasselbe Journal belassen.
2. Buch entnehmen, öffnen: Text muss scharf sein, während der Welt-Hintergrund
   weiterhin unscharf sein darf. Vor/Zurück und Artwahl in DE/EN prüfen.
3. Die drei Arten müssen im Buch stehen. Auf Weizen/Kartoffel/Karotte klicken,
   dann Zuchtlink-Schaltfläche: vollständige Kombination Weizen + Kartoffel →
   Karotte muss erscheinen. Ein tatsächlicher Zuchtversuch ist dafür nicht nötig.
4. Roter Pilz darf ohne zusätzliches aktives Rezept weiterhin null Links haben.
   Buch ohne alle drei Entdeckungen darf das noch unbekannte Rezept nicht zeigen.
5. Falls trotz aller drei Arten kein Link erscheint: aktive Datapacks prüfen,
   Buch im Analyzer mindestens fünf Sekunden belassen, neu entnehmen/öffnen;
   vorher/nachher dokumentieren statt eine Rezeptdefinition zu raten.

## Review und Verifikation

Statischer Review nach `CODE_REVIEW_NBT_GUIDELINES.md`: Renderreihenfolge,
Schaltflächensichtbarkeit und Seitenindex begrenzt; keine Änderung an Journal-
Komponenten, Entdeckungsfilter, Codec, Saveformat oder Serverautorität.
**Vollständiger Corelauf :test :build erfolgreich: 226/226 JUnit, 0 übersprungen**, 06.12.2026, Java 21 / Gradle 9.2.1 / NeoForge 21.1.265. [Ergebnis, Reporthashes und finale JAR](test-results/v1-fixes-core-2026-12-06/results.json).
Noch keine neue JAR installiert, kein GUI-Live-PASS behauptet.
