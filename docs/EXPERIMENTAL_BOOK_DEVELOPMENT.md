# 1.1 – parallele Buchentwicklung
Stand 09.12.2026; Ausgangscommit 55091c36423134e9239a766369cc6bfd6ddcf002.
Erstes Teilpaket: isolierte Slot-Traversierung ExperimentalBookBatch und drei JUnit-Fälle geschrieben, nicht ausgeführt. Noch keine registrierten Items, Menüs oder Config-Änderungen.
## Architektur
- Bestehendes Journal und Analyzer unverändert lassen. Neue Vanilla- und Patchouli-Bücher parallel.
- Vier Buchslots (1–4), Saatgutslot 0; feste Slotzahl als erster Entwicklungsentwurf, nicht als dynamische Config implementiert.
- Jeder Buchstack besitzt seinen eigenen Forschungsstand. Server aktualisiert jeden kompatiblen Stack unabhängig; keine Übertragung zwischen Büchern.
- Bestehende JournalMutationRules filtert serverseitig nach entdecktem Kind. Neue Adapter dürfen keine unentdeckten Rezepte an Clients übertragen.
- Nächster Schritt: Registry, Menü, Config und separate Speicherung/Entnahme untersuchen; serverseitige Adapter und Vanilla-Buch implementieren. Patchouli-API und optionales Laden separat verifizieren.
- Entwicklungsprofil aktiviert; Release-Standard false. Kein Survival-Rezept. Deaktivierung darf gespeicherte Items nicht vernichten.
## Prüfplan (nicht ausgeführt)
- Vier Bücher, unterschiedliche Forschungsstände, leere Slots, fremde Items, wiederholte Analyse, letzter Slot, Shift-Klick, Schließen/Entnahme, Multiplayer, Neustart, Config aus, ohne Patchouli.
- Altes Journal und Analyzer unverändert prüfen.
- Vor Build/Test Nutzerfreigabe einholen; vor JAR-Auslieferung Versionsregel beachten.
