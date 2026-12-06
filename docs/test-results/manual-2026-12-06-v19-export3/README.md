# Manueller v1.9-Export – 06.12.2026, 20:34 Europe/Berlin

**Nachträgliche Umgebungskorrektur:** Nutzer bestätigt Singleplayer. Deshalb
betrifft der Screenshot den integrierten Server der Clientinstanz. Der unten
zusätzlich geprüfte dedizierte Serverordner ist dafür kein Ursachennachweis.
In der Clientinstanz wurde die fehlende Mod-ID `cropgenetics_pam` inzwischen
an allen aktiven JAR-Metadaten überprüft. [Aktueller Audit](../../CORE_PAM_CONFIG_AUDIT_2026-12-06.md).
Originalresultate und Bilder bleiben unverändert.

Quelle: `test-results-2026-12-06 (3).zip`. Die Suite stimmt inhaltlich mit der
v1.9 im Repository überein und nennt Modversion 0.2.16-alpha.
[Originalresultate](results-original.json), sechs Originalbilder und
[Prüfsummen/Herkunft](provenance.json) sind unverändert gesichert.
Quellstand für diese Einordnung: `a6e72ad9e`.
Keine Spieländerungen, neuen Builds oder automatisierten Tests bei der Auswertung.

## Bewertungen und ihre Bedeutung

Rohstand: **6 pass, 1 fail, 3 blocked**.

- **GE-13 pass:** Nutzer bewertet die Samenprüfung als bestanden. Das Bild
  belegt dabei einen konkreten Unterschied zwischen den zwei Samen, siehe unten.
  Das ist keine neue Codekorrektur und kein Nachweis identischer Itemdaten.
- **UI-08-CHILD pass:** Freischaltung funktioniert laut Bewertung. Zusätzlich
  Kritik am einfachen Textlayout, fehlenden Bildern und nur einer Kombination.
- **UI-11-BREED pass:** Anzeige funktioniert laut Bewertung, Kommentar nur für
  Karotte. Der tatsächlich vorhandene Katalog erklärt diese Einschränkung.
- **GE-12c und BAL-02 pass:** Als neue manuelle Bewertungen übernommen.
  Keine beigefügten Ausgangswerte oder technischen Einzelbelege, daher kein
  zusätzlich hier reproduzierter technischer Nachweis.
- **BAL-01 pass im Rohdatensatz**, Kommentar aber: für Version 1 nicht relevant,
  später beim aktiven Spielen prüfen. Das ist eine laut Kommentar zurückgestellte
  Statistikaufgabe, keine tatsächlich belegte bestandene Langzeitmessung.
- **MOD-01 fail:** HarvestCraft lässt sich laut Kommentar nicht in Stäbe pflanzen,
  ausdrücklich Bean genannt. Dieser Integrationsbefund bleibt offen.
- **MOD-02, ANALYZER-BATCH, ANALYZER-BOOK blocked:** weiterhin offen.

## Samen: Der konkrete Unterschied ist jetzt sichtbar

Im [Bild der beiden Itemausgaben](screenshots/GE-13/shot-1796584700748-abr0swkyo6s.png):

| Merkmal | Erster Hotbarplatz | Zweiter Hotbarplatz |
| --- | --- | --- |
| Item-ID | cropgenetics:genetic_seed | cropgenetics:genetic_seed |
| Art | minecraft:carrot_plant | minecraft:carrot_plant |
| Wachstum / Ertrag / Robustheit | 1/1/1 | 1/1/1 |
| Analysiert | 1b | 1b |
| original_seed | minecraft:carrot | fehlt |
| Anzahl | 3 | 1 |

Die Herkunftskomponente unterscheidet sich; Anzahl und Slotnummer sind dagegen
kein Hindernis. Damit sind die sichtbaren Stacks **nicht vollständig identisch**.
Dass sie getrennt bleiben, passt zur vollständigen Minecraft-Itemgleichheit.
Die Felderreihenfolge ist unerheblich. Vollständige rohe SNBT-Textdateien wurden
nicht mitgeliefert; die obige Auswertung beruht auf dem gut lesbaren Bild.

Der aktuelle `CropItems.analyzedSeedCopy` übernimmt bereits genetische Samen
nach dem Analysieren unverändert als Kopie. Eine fehlende Herkunft wird dort
nicht ergänzt. `seedWithGenome` kann Herkunft nur dann automatisch eintragen,
wenn der aktive serverseitige Katalog eine eindeutige normale Saat kennt.
Ein älterer oder ohne diesen Katalog erzeugter Samen kann deshalb anders aussehen.
Die tatsächliche Entstehung dieses konkreten zweiten Samens ist nicht belegt.

Mögliches späteres Korrekturpaket: Beim Analysieren eine **fehlende** Herkunft
nur anhand einer eindeutigen aktiven Saatzuordnung ergänzen. Vorhandene Herkunft,
Gene, Analyse, Mengen und fremde Zusatzeigenschaften erhalten; bei mehrdeutiger
oder fehlender Zuordnung nichts raten. Hier noch nicht implementiert.

## Warum nur ein Zuchtrezept angezeigt wird

Das [Serverbild](screenshots/MOD-01/shot-1796585570870-o4qldvrxm.png) meldet
**16 Pflanzen, 1 Mutation, 17 Ressourcendateien und 0 automatisch erkannte
Zusatzpflanzen**. Der aktuelle Hauptmod-Quellkatalog enthält ebenfalls genau
`mutations/carrot.json`: **Weizen + Kartoffel → Karotte**.

14 entdeckte Pflanzen bedeuten nicht 14 vorhandene Zuchtrezepte. Journal und JEI
zeigen hier den vorhandenen Katalog; das Bild belegt kein Verstecken weiterer
13 aktiver Rezepte. Weitere gewünschte Kombinationen müssen als eigene gültige
Rezepte ergänzt werden und dürfen nicht aus einem Vergleichsbild erfunden werden.

Das [Referenzbild](screenshots/UI-08-CHILD/shot-1796584787640-dntnzv8mmla.png)
zeigt die gewünschte bebilderte Buchdarstellung; die
[tatsächliche Seite](screenshots/UI-08-CHILD/shot-1796584857245-30km4u1o93c.png)
zeigt die aktuelle reine Textkombination. Bebildertes Journal als eigener
Verbesserungswunsch festgehalten; funktionaler PASS bleibt unverändert.

## HarvestCraft: Integration fehlt im gezeigten Pflanzenkatalog

Das [Gegenstandsbild](screenshots/MOD-01/shot-1796585498993-m7eic8wku1g.png)
zeigt **Bean** aus Pam's HarvestCraft 2 – Crops. Es belegt nicht, dass der
eigentliche **Bean Seed** gewählt wurde. Die Integrationsdefinition des Repos
nennt `pamhc2crops:beanseeditem` als Saat und `pamhc2crops:beanitem` als Ernteprodukt.
Beide Punkte getrennt prüfen: richtiger Saatgegenstand und geladener Adapter.

Pam-Unterstützung ist bewusst ein separates Add-on unter `neoforge-port/addons/pam-hc2`,
keine automatisch mit der Haupt-JAR gelieferte Pflanzenintegration. Das Add-on
benötigt `pamhc2crops` und die Hauptmod auf beiden Seiten. Die Quellen enthalten
Bean und weitere Pam-Pflanzendefinitionen sowie die eigene Erkennungskonfiguration.

Bei der rein lesenden lokalen Dateiprüfung wurden im Client `pamhc2crops` 1.0.9
und `pamhc2foodcore` 1.0.4 gefunden, im geprüften dedizierten Server-Modordner
dagegen keine Pam- oder Crop-Genetics-Pam-Add-on-JAR. Auch im geprüften
`neoforge-port/test-mods` fanden sich keine entsprechenden JARs. Das allein
beweist nicht jede denkbare externe Laufzeitquelle; der Server-Screenshot
bestätigt aber, dass dort keine Zusatzpflanzen aktiv erkannt sind.
Das [Bild ohne Ladefehler](screenshots/MOD-01/shot-1796585619972-59c7sx6hcwn.png)
ändert daran nichts: Ein nicht geladener Adapter muss keinen fehlerhaften
Pflanzen-Datensatz erzeugen.

Nächster gezielter Integrationsschritt: tatsächlich geladene Servermods prüfen,
passende Pam-Crops- und Adapterversion in getrenntem Profil bereitstellen und
prüfen, dann beidseitig konsistent installieren und **Bean Seed** erneut testen.
Hier keine JAR installiert, kein Item vergeben und keine Welt verändert.

## Verbleibende Themen

1. Einheitliche fehlende Samenherkunft vorsichtig normalisieren, falls gewünscht.
2. Pam-Integration und richtigen Saatgegenstand nachprüfen.
3. Journal mit Pflanzenbildern; weitere Zuchtrezepte nur anhand festgelegter Regeln.
4. Analysator-Stapel und Buch direkt öffnen bleiben unimplementiert.
5. Farmer's-Delight-Profil weiterhin blockiert. BAL-01 laut Nutzerkommentar später.

Die Rohbewertungen bleiben unverändert. Kein vollständiger Release-PASS oder
pauschaler Zusatzmod-Kompatibilitätsnachweis durch diese Auswertung.
