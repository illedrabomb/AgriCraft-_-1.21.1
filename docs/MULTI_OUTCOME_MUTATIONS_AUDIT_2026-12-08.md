# Mehrere Kinder pro Elternpaar – Quellkatalog-Audit (08.12.2026)

**Lesende Prüfung, keine Modänderung.** Die 71 Mutationsdefinitionen aus Hauptmod und Pam-Add-on ergeben 67 ungeordnete Elternpaare. Drei Paare haben mehrere **verschiedene** Kinder; es gibt keine doppelte Definition desselben Elternpaars mit demselben Kind.

| Elternpaar | Unterschiedliche Kinder | Standorttrennung |
| --- | --- | --- |
| Karotte + Kartoffel | brauner Pilz, Kürbis, roter Pilz | Pilze benötigen Dunkelheit unter Lichtstufe 13 oder Myzel/Podsol/Nylium; Kürbis benötigt hellen geeigneten Acker. Bei Lichtstufe 9–12 auf Acker können alle drei geeignet sein. Rot und Braun haben dieselben Standortregeln. |
| Kartoffel + Zuckerrohr | Kaktus, Pam-Süßkartoffel | Kaktus verlangt Sand/roten Sand, Süßkartoffel Acker plus weitere Bedingungen; die Standard-Bodentags überlappen hier nicht. |
| Margerite + Löwenzahn | Sonnenblume, weiße Tulpe | Beide Kinder verlangen denselben Acker und Lichtbereich. Dies ist eine echte Mehrfachauswahl am gleichen Standort. |

`CrossBreeding.chooseChildSpecies` filtert zuerst Standort, Boden, Licht und weitere Regeln, sortiert verbleibende Mutationen nach Datapack-ID und prüft ihre `chance` nacheinander bis zum ersten Erfolg. Gleiche deklarierte Chancen bedeuten deshalb **keine gleiche tatsächliche Ergebniswahrscheinlichkeit** bei überlappenden Kandidaten. Der Screenshot aus v1.20 belegt die Anzeige verschiedener Kinder, nicht einen Spieltest der Häufigkeiten.

**Empfehlung für 1.1:** Die drei Mehrfachpaare als bewusste Spielregel prüfen. Falls „ein Elternpaar → ein Kind“ gewünscht ist, insbesondere die Blumenrezepte und die überlappenden Karotte/Kartoffel-Ergebnisse auf neue, weiterhin erreichbare Elternpaare verteilen. Alternativ eine ausdrücklich gewichtete Auswahl definieren und im Buch erklären. Vor Gameplay-Änderung den vollständigen Rezeptgraphen und die Erreichbarkeit aller Vanilla-Arten prüfen; bestehende Nutzer-PASS nicht rückwirkend umdeuten. Die Version-1-JAR 0.2.27-alpha bleibt unverändert.
