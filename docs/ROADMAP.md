# AgriGenesis – zentrale Roadmap
Stand: 2026-12-09. Ziel: Minecraft 1.21.1 / NeoForge. Nutzer meldet 1.0 veröffentlicht; exakten Release-Commit und Artefakte noch abgleichen. Diese Liste bündelt offene Wünsche, Prüfaufträge und zurückgestellte Ideen; keine automatische Build-/Testfreigabe.

## 1.1.x – bestätigte Wünsche
### Buch und Tutorials
- [ ] R01 Patchouli-Prototyp: Kompatibilität, Gestaltung, Übersetzungen, Abhängigkeit und Paketgröße prüfen.
- [ ] R02 Dynamisches Journal erhalten: Entdeckungen, verdeckte Rezepte, Spielstand ohne Informationsleck oder Datenverlust; statisches Handbuch ggf. separat.
- [ ] R03 Bedienung/Bilder mit V1 vergleichen; erst dann Migration entscheiden.
- [ ] R04 Mehrere mögliche Kinder pro Elternpaar erklären; Chancen nur korrekt unter Bedingungsfiltern und sequentieller Prüfung darstellen.
- [ ] R05 Ponder-Unterstützung prüfen (Nutzer nennt „Pownder“; genaue Bezeichnung und Umfang bestätigen).
Quelle: [Buch-TODO](TODO_V1_1_BOOK.md), Nutzerauftrag 09.12.

### Wasserbeete
- [ ] R06 Gefüllte Beete bewässern Boden im Radius 1; leere nicht.
- [ ] R07 Betroffene Bodenarten/Höhen, Vanilla-Acker und Bodenchemie definieren.
- [ ] R08 Randbereich, Entleeren und unabhängige Wasserquellen testen.
- [ ] R09 Pflanzen in Beetvertiefung rendern; Crop-Stick-Gameplay unverändert; verschiedene Formen und Füllstände prüfen.
- [ ] R10 Leeres feuchtes Beet für Erdbeeren u.a. gestalten; Stroh als Idee, Material/Bedienung/Wirkung offen, nicht automatisch bewässernd.
Quelle: [Wasserbeet-TODO](TODO_V1_1_WATER_BED.md).

### Genetik
- [ ] R11 Drei Mehrfach-Elternpaare prüfen; bewusste Mehrfachregel vs. eindeutige Paare vs. gewichtete Auswahl entscheiden; Rezeptgraph und Erreichbarkeit vor Änderung prüfen.
Quelle: [Mutations-Audit](MULTI_OUTCOME_MUTATIONS_AUDIT_2026-12-08.md).

### Neue Add-ons
- [ ] R12 Create: Umfang und APIs klären, separate JAR; Ernte/Automation als Prüfidee, nicht beschlossene Mechanik.
- [ ] R13 Mystical Agriculture: Umfang, Pflanzen, Wachstumsregeln und Balancing klären, separate JAR.
Quelle: Nutzerauftrag 09.12. Keine Fremdmod-Pflichtabhängigkeit im Core.

## Historische Wünsche – Status gegen 1.0 prüfen
- [ ] R14 MineColonies-Add-on (historisch hohe Priorität nach Pam).
- [ ] R15 Pam HC2-Kompatibilität und bestehendes Add-on weiter prüfen; keine Baum-/Setzlingsgenetik.
- [ ] R16 HC1-HC2-ID-Migration: historische Kandidaten, keine automatische Item-Ersetzung ohne Nachweis.
- [ ] R17 Saatgutmodelle/Texturen, insbesondere Beeren und Originalitem-Identität.
- [ ] R18 Crop-Stick-Geometrie (vier erkennbare Stäbe, normal/doppelt).
- [ ] R19 JEI-Pflanzbedingungen, Pflanzablehnungsgründe, Command-Autovervollständigung und genetisches Stacking (gleiche Art/Gene auch bei anderen Eltern): frühere Nutzeranforderungen, keine bestätigten offenen Bugs.
- [ ] R20 Multiplayer- und Mod-Kompatibilitätsregression, historische offene Testfälle gegen neuere PASS-Belege abgleichen.
Quellen: [Projektstatus](PROJECT_STATUS.md), [Add-on-Plan](ADDON_EXTRACTION_PLAN_2026-11-19.md), [Schnelleinstieg](AI_START_HERE.md), verfügbare Projektchat-Zusammenfassungen vom 17.–22.11.

## Später / nicht fest für 1.1 zugesagt
- [ ] R21 Optionale Jahreszeiten (z.B. Serene Seasons).
- [ ] R22 Weitere Bewässerungssysteme.
- [ ] R23 Gewächshäuser.
- [ ] R24 Farmer's Delight: weitere Funktionen, insbesondere nativer Reis, historisch sehr niedrige Priorität.
Quellen: [Projektstatus](PROJECT_STATUS.md), [Add-on-Plan](ADDON_EXTRACTION_PLAN_2026-11-19.md).

## Infrastruktur und Release-Nachweise (separat)
- [ ] R25 Ponytail: Lizenz prüfen, projektspezifisch installieren, AGENTS ergänzen, Codex-Erkennung testen/dokumentieren; keine globale Installation.
- [ ] R26 Automatische Agenten-/Tracker-Anbindung (historischer README-Stand; aktuellen Stand prüfen).
- [ ] R27 Asset-Herkunft, Release-Commit/Hashes und Spielprüfung nach Namespace-Wechsel abgleichen; keine bereits bestandenen Tests ohne Grund wiederholen.
Quellen: TODO.md und README.md auf master, [Schnelleinstieg](AI_START_HERE.md).

## Pflege
Diese Roadmap ist die zentrale Aufgabenübersicht. Codex und ChatGPT sollen neue Nutzerwünsche hier mit ID, Quelle, Zielversion und Status ergänzen; Fachdokumente behalten Details. Erledigt nur mit Nachweis markieren, historische Wünsche nicht ungeprüft als Bugs behandeln. Keine Builds/Tests ohne Freigabe. Unterversionen und Reihenfolge innerhalb 1.1.x noch nicht festgelegt. Weitere frühere Chats waren nur als begrenzte Zusammenfassungen verfügbar; Vollständigkeit nicht garantiert. Vorschläge ohne Nutzerfreigabe ausdrücklich kennzeichnen.
