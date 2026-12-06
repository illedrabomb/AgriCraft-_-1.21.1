# Zuchtrezepte in Journal und JEI – 0.2.16-alpha

## Gemeldeter Spielstand

Nach dem v1.7-Export bestätigte der Nutzer im Chat: Züchtung hat funktioniert;
zwei Eltern 10/10/10 ergaben ein Kind 4/4/4. Das ist ein neuer manueller
Beobachtungsnachweis zusätzlich zum unveränderten Export. Eltern-/Kindarten und
das technische Sonderpaket von GE-12a wurden dabei nicht benannt. Daher kein
erfundener vollständiger GE-12a-PASS; die erfolgreiche Zucht und die beobachteten
Werte sind festgehalten. Der Wunsch nach verständlichen Rezeptanzeigen bleibt
von der erfolgreichen Zucht getrennt.

## Neue Bedienung

- Das Journal zeigt die aktiven Zuchtkombinationen einer analysierten Kindart,
  auch wenn beide Eltern noch nicht entdeckt wurden. Eltern werden dadurch
  nicht automatisch als entdeckt eingetragen. Andere unbekannte Kinder bleiben
  im Journal verborgen. Vorhandene Bücher im Analysator werden beim vorgesehenen
  Lade-/Regelabgleich aktualisiert.
- JEI besitzt die eigene Kategorie **Pflanzen züchten** mit zwei Eltern und
  dem Kind, erreichbar über normale und genetische Samen. Alle aktiven
  Serverrezepte sind unabhängig vom Journal zugänglich. Eine scrollbare
  DE/EN-Anleitung erklärt reife Eltern, einfache Elternstäbe, leere doppelte
  Zielstäbe, Standortbedingungen, Zufall und die Höchstwerte neuer dritter Arten.
- Für den Standardfall gilt weiterhin **Weizen + Kartoffel → Karotte**. Die
  eigentliche Zuchtlogik und Genvererbung werden nicht geändert.

## Technischer Umfang und Review

`PlantConditionsView` enthält zusätzlich öffentliche, immutable
`MutationDefinition`-Einträge einschließlich Standort-, Saison- und Chemiebedingungen.
Kein Spielerinventar, individuelles Genom oder persönliche Entdeckung wird
über diese neue Anzeige veröffentlicht. Anzeige-Samen sind nur generische
Artensymbole mit Basiswerten, keine Angaben über reale Spielersamen.

Der begrenzte Wire-Codec wechselt auf Version 2 und der Netzwerk-Registrar auf
Protokoll 2. Client und Server müssen gemeinsam aktualisiert werden. Der bisherige
Payload-Bezeichner bleibt bestehen; Protokoll- und Dokumentversion verhindern
das Auswerten eines alten Formats. Maximal 512 Arten, 1024 Rezepte und weiterhin
256 KiB pro vollständiger Nachricht. Doppelte Rezepte, nicht vorhandene
Eltern-/Kindarten, ungültige Werte, Übergrößen und abgeschnittene Daten werden
abgewiesen. Die Projektion übernimmt nur Rezepte mit aktiven Arten.

JEI erhält ausschließlich den synchronisierten aktuellen Serverstand. Reload,
Logout und Serverwechsel blenden alte Rezeptobjekte aus. Noch geöffnete Seiten
zeigen nach Standverlust einen Ungültigkeits-/Wartehinweis. Rezepte werden nach
vollständiger Regel und Saatzuordnung zwischengespeichert, bei Wiederkehr erneut
eingeblendet; die Zahl registrierter Cacheobjekte ist begrenzt. Bei erschöpftem
Cache weist die Statusseite darauf hin. Kein Raten aus Client-Datapacks.

Statisches Review nach `CODE_REVIEW_NBT_GUIDELINES.md`: keine Inventarmutation,
kein veränderter Itemcount und keine neue Speicherung fremder Komponenten.
Journal-Entdeckungen bleiben erhalten; nur die Sichtbarkeitsregel für zugehörige
öffentliche Zuchthinweise ist geändert. JEI-Klassen werden weiterhin nur über
die optionale Integration geladen. API-Abgleich für Components:
[NeoForge 1.21.1](https://docs.neoforged.net/docs/1.21.1/items/datacomponents/).

## Noch getrennt offen

Der gemeldete Karotten-Stapelfehler ist hier **nicht** als behoben ausgegeben.
Die genaue Ursache erfordert den Vergleich des konkreten Samenpaars einschließlich
aller Eigenschaften. Verschiedene Gene, Analysezustände oder Zusatzdaten dürfen
nicht zur Erzeugung eines scheinbaren Fixes entfernt werden. Die bestehende
Normalisierung wird von diesem Paket nicht geändert.

Mehrere Samen gleichzeitig im Analysator und das direkte Öffnen des eingelegten
Buchs sind weiterhin separate Erweiterungswünsche; das aktuelle Paket ändert
weder Menüslots noch Übertragungs- oder Entnahmepfade.

## Nachprüfung

**Ausgeführt:** Hauptmod `:test :build` mit Java 21 und Gradle 9.2.1 erfolgreich,
**236 Tests, 0 Fehler, 0 übersprungen**. Neue Regressionen prüfen die Entdeckung
nur des Kindes, gespeicherte Journalhinweise, Reload, vollständigen Regel-Wire-
Roundtrip, ungültige Referenzen/Zähler und Zuchtbedingungstexte ohne erfundene
Boden-/Lichtregeln. Im ersten Lauf war eine neue Testvorbereitung ungültig:
Die Registry lehnte korrekt ein Rezept mit fehlender Kindart ab. Die Prüfung
erwartet diese Ablehnung jetzt ausdrücklich. Beim statischen Review wurde zudem
die zunächst ungeeignete Konstruktion einer Pflanzenregel für reine
Zuchtbedingungen entfernt und durch direkt getestete gemeinsame Textausgabe
ersetzt. Der dokumentierte grüne Lauf bezieht sich auf den korrigierten Stand.

[Buildlog](test-results/breeding-display-0216-2026-12-06/build.log) und
[Einzelzählung, Metadaten und Versionsguard](test-results/breeding-display-0216-2026-12-06/verification.json).
Der neue GUI-Nachtest besteht den Originalvalidator des Testtrackers.

Bereitliegende JAR:
`D:\local-agent\minecraft\breeding-0.2.16-alpha-2026-12-06\cropgenetics-0.2.16-alpha.jar`.
Eingebettete Version und Dateiname **0.2.16-alpha**, SHA-256
`66211cbff5a2c5cbb4230b85790158050c81d96f2f7dd6897f4dcca7e108c188`.
Versionsguard gegenüber beiden installierten 0.2.15-JARs: **UPGRADE**.
Beim Build zunächst nur bereitgelegt, da der Testserver noch lief.
**Nach Nutzerbestätigung installiert:** Beide Instanzen beendet vorgefunden,
Versionsguard erneut erfolgreich, alte 0.2.15-JARs außerhalb der Modordner
gesichert und in den Modordnern mit `.disabled-v0216` stillgelegt. Auf beiden
Seiten genau eine aktive 0.2.16-JAR und den oben genannten Hash unabhängig
bestätigt. Tester-Bericht: `docs/DEPLOYMENT_0_2_16_2026_12_06.json`, VERIFIED.
Der frühere Buildbericht mit `installed: false` bleibt als historischer
Vorbereitungsnachweis unverändert. Neustart/Spielnachtest steht noch aus.

[Zwei kurze Nachtests v1.8](test-tracker/CropGenetics-Zuchtanzeigen-Nachtest-2026-12-06-v1.8.json).
Bestehende v1.7-Ergebnisse nicht löschen oder pauschal wiederholen. Keine neuen
Minecraft-PASS durch Implementierung oder Build. Installation und sichtbare
Spielprüfung erfolgen getrennt nach geprüftem Build und Versionsguard.
