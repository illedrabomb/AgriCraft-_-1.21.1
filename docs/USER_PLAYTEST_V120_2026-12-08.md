# Nutzer-Spieltest Journal v1.20 – Auswertung 08.12.2026

**Ergebnis laut Nutzerexport: 4 pass, 0 fail, 0 open.** Keine neue Agenten-Spielaktion. Der Export `test-results-2026-12-08 (1).zip` hat SHA-256 `6e383f3389f638f95a4d4bec0432beaacb47833b3ddb693ed616a09afd68864b`; Exportzeit 10:50:30 Europe/Berlin. Die eingebettete Suite stimmt als JSON exakt mit der veröffentlichten v1.20 überein. Der Fingerabdruck `crc32-2866da05` wurde mit dem Tracker-Verfahren aus IDs, Titeln, Schritten, Erwartung und Commands unabhängig bestätigt. [Rohdaten, Screenshot und Hashes](test-results/user-v1.20-2026-12-08/manifest.json).

| ID | Nutzerstatus |
| --- | --- |
| `JOURNAL-CHAPTERS-0227` | pass |
| `JOURNAL-PROGRESS-SEARCH-0227` | pass |
| `JOURNAL-CARDS-SOIL-0227` | pass |
| `JOURNAL-SCALE-SOIL-0227` | pass |

**Umgebung:** Hauptmod/Pam-Add-on 0.2.27-alpha, NeoForge 1.21.1. Die unveränderte Testsuite trägt noch `Singleplayer-Testwelt` als Modus; der Nutzer bestätigte ausdrücklich, dass diese vier Fälle auf dem **dedizierten Server** liefen. Das Serverlog zeigt seinen Beitritt um 10:43:50 und keinen Austritt vor dem Export. Die Suite wird wegen ihrer Nachweisidentität nicht rückwirkend geändert. Künftige Testdateien müssen den richtigen Modus nennen. Die PASS sind Nutzerbefunde für die konkreten Sichtprüfungen, keine pauschale Abnahme aller früheren oder Multiplayer-Fälle.

## Kommentar zur scheinbaren Rezeptdopplung

Der Screenshot zu `JOURNAL-PROGRESS-SEARCH-0227` zeigt vier unterschiedliche Ergebnisse:

- Karotte + Kartoffel → brauner Pilz, Kürbis oder roter Pilz.
- Kartoffel + Weizen → Karotte.

Für die drei Karten mit denselben Eltern unterscheidet sich **das Kind**. Die ausgelieferten Vanilla-Rezeptdefinitionen nennen für braunen und roten Pilz jeweils eine Kandidatenchance von 0,5 und für Kürbis 0,25; das Weizen-Kartoffel-Rezept nennt 0,75 für Karotte. Der Server filtert zunächst Bedingungen und prüft dann geeignete Mutationen in fester Datapack-ID-Reihenfolge bis zum ersten Erfolg. Diese Werte sind daher **keine einfache, sich zu 100 % summierende Verteilung** der drei Kinder. Der sichtbare Befund ist kein doppelter identischer Eintrag. Der Frage nach dem Unterschied wird mit dieser Erklärung entsprochen; eine zusätzliche Bucherklärung zu mehreren Kindern aus denselben Eltern ist als spätere UX-Aufgabe festgehalten.

Der Screenshot bestätigt die vier sichtbaren Karten. Für die anderen drei PASS liegen im Export keine Screenshots; ihre Bewertung bleibt ein Nutzerbefund. Eine neue Mod-JAR oder ein erneuter automatischer Test wird aus diesem Export nicht abgeleitet.
