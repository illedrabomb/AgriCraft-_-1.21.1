# V1: JEI-Papierhinweis über tatsächliche Zutaten erreichbar

UI-07 im Nutzerexport meldete fehlende Erklärung des wiederverwendbaren Papiers.
Der lokalisierte Hinweis existierte bereits, war aber nur an einen generischen
genetischen Seed ohne Pflanzen-Untertyp gebunden. Der JEI-Subtype-Interpreter
trennt konkrete Pflanzen; die registrierte Infoseite war daher über den im
Rezept angezeigten artgenauen Seed nicht zuverlässig auffindbar.

Die Info wird jetzt mit jedem tatsächlich erzeugten, rückwandelbaren
Seed-Untertyp, dessen Originalitem und Papier verbunden. Es werden nur dieselben
durch die echte Rückwandlungslogik geprüften Beispiele benutzt wie zuvor für die
Rezeptvorschau. Der Hinweis erklärt DE/EN das zurückgegebene Papier samt Daten,
die verlorene Genetik des regulären Ergebnisses und die Einschränkung der
illustrativen Rezeptvorschau. Er ist eine JEI-Informationsseite, kein zusätzlicher
Text direkt auf der Vanilla-Crafting-Rezeptgrafik.

Kein Eingriff in Crafting-Ausgabe, Zutatenverbrauch, Papier-Reststack,
Itemkomponenten, Serverregeln oder persistente Daten. JEI bleibt optional.
Statischer Review gemäß `CODE_REVIEW_NBT_GUIDELINES.md` ohne zusätzlichen
Inventar-/Codecpfad. Die Änderung nutzt vorhandene API-Aufrufe, keine neuen
versionsabhängigen Erweiterungsschnittstellen.

**9 gezielte Core-JUnit-Tests und :build erfolgreich**, 06.12.2026,
Java 21 / Gradle 9.2.1 / NeoForge 21.1.265. Drei Testklassen umfassen GUI-Ressourcen,
Papierreste und Journal-Mutationsfilter. Dies prüft keine tatsächlich geöffnete
JEI-Infoseite und ist kein vollständiger JUnit-Gesamtlauf.
[Testklassen/Reporthashes/JAR-Hash](test-results/v1-jei-recovery-2026-12-06/targeted-results.json).

Nach Installation im Client JEI-Informationen einmal über Papier, einmal über
einen genetischen Karottenseed und einmal über dessen Ursprungskarotte öffnen.
Die Informationsseite zur Rückwandlung muss erreichbar sein und DE/EN explizit
das wiederverwendbare Papier nennen. Rezeptvorschau bleibt illustrativ; für die
echte Rückgabe gilt der vorhandene ER-08-Nachweis bzw. gezielter Rezeptnachtest.
Keine Installation und kein neuer UI-07-Live-PASS durch diesen Commit.
