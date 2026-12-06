# Pam's HarvestCraft 2 – Add-on 0.2.19-alpha

Dieses Add-on verbindet **Pam's HarvestCraft 2 – Crops** mit Crop Genetics. Es ist eine eigene JAR im selben Git; die Hauptmod enthält keine Pam-Pflanzen. Bäume aus Pam Trees und zusätzliche Food-Core-Gerichte gehören nicht zu dieser Integration.

## Benötigte Dateien

- Minecraft 1.21.1 / NeoForge.
- `cropgenetics-0.2.18-alpha.jar` (Hauptmod).
- `cropgenetics_pam-0.2.19-alpha.jar` (dieses Add-on).
- Pam Crops; technisch geprüft mit `pamhc2crops-NEOFORGE-1.21.1-1.0.9.jar`.

Im Singleplayer müssen diese Mods in der Clientinstanz liegen. Auf einem dedizierten Server werden Hauptmod, Pam Crops und Add-on auf beiden Seiten benötigt. Eine Installation/Spielprüfung dieses neuen Pakets ist noch nicht erfolgt. Keine laufende Instanz durch Dateiaustausch aktualisieren.

## So funktioniert es

Nutze den **Saatgegenstand** der Pam-Pflanze, etwa „Bean Seed“ oder „Agave Seed“. Bean/Agave als Ernteprodukt sind nicht dasselbe. Der Analysator akzeptiert bis zu 64 gleiche Saaten im leeren Saatfach; Gene und Anzahl bleiben erhalten. Unterschiedliche Gene/Eigenschaften bleiben getrennte Stapel.

Pflanze Saat auf einfache Crop Sticks bei den in JEI angegebenen Bedingungen. Normale Saat beginnt mit 1/1/1. Genetische Saat behält ihre gespeicherten Werte. Ernte reife Pflanzen mit Rechtsklick; die Pflanze bleibt zum Nachwachsen stehen. Beim Abbau gelten die gemeinsamen Samen-/Genetikregeln der Hauptmod. Analyse würfelt keine Gene neu aus.

Die Pflanzen verwenden jetzt Pams eigene Wachstumsbilder statt des Blätter-Ersatzbilds. Das Add-on referenziert vorhandene Texturen; es kopiert keine Bilder oder Klassen aus Pam. Die Crop-Sticks-Geometrie ist eine Annäherung an Pams Pflanzenmodell.

## Umfang und Grenzen

Die geprüfte Crops-Version bietet **97 Saat-/Erntepaare**: **37 ausdrücklich definierte Pflanzen** und **60 ergänzend erkannte Pflanzen**. Explizite Pflanzen behalten ihre eigenen Anbaubedingungen, Erntewerte und vorhandenen Zuchtrezepte. Die übrigen erhalten die dokumentierten allgemeinen Regeln aus `pam_auto_discovery.json`; deren Unterstützung behauptet keine historischen AgriCraft-Spezialregeln. Neue oder umbenannte Pflanzen in anderen Pam-Versionen müssen erneut geprüft werden.

Es gibt **33 ausdrücklich definierte Pam-Zuchtrezepte**. Die Erkennung weiterer Saaten erzeugt keine neuen Artenkreuzungsrezepte. Gleiche Arten können über die gemeinsame Genetiklogik gezüchtet werden; nicht jede der 97 Arten lässt sich dadurch aus anderen Arten freischalten. Saison-/Bodenbedingungen und optionale Erweiterungen können die Zucht am konkreten Standort einschränken. Bei deaktivierter Erkennung entfällt die Unterstützung der 60 ergänzten Arten. Datapacks haben Vorrang.

Die gemeinsame Hauptmod begrenzt neue Arten auf höchstens 4/4/4 und gemischte Eltern gemäß vereinbarter Artgrenze. Das Add-on implementiert keine zweite Vererbungs- oder Ertragsberechnung.

## Diagnose und Saaten unterscheiden

Diese Befehle lesen nur den aktuellen Weltstand:

```mcfunction
/cropgenetics data summary
/cropgenetics data pam
/cropgenetics data errors
/data get entity @s SelectedItem
```

Für den letzten Befehl den jeweiligen Samen in der Haupthand halten. `genome` beschreibt Art und Gene, `original_seed` den ursprünglichen Pam-Saatgegenstand; `count` ist die Menge. Gleiche Gene allein bedeuten bei unterschiedlichen weiteren Eigenschaften keine stapelbaren Samen.

Ohne fremde Datapacks und weitere Pflanzen-Add-ons ist der Standardumfang 139 Arten (42 Vanilla + 97 Pam) und 71 Rezepte (38 + 33). Die Pam-Diagnose unterscheidet jetzt **37 explizite Pam-Pflanzen**, **60 automatisch ergänzte** und **97 aktive Pam-Arten**. Der alte Zähler für explizite Pflanzen zählte fälschlich auch andere Mods mit.

Folgende Befehle erzeugen Testgegenstände und verändern das Inventar:

```mcfunction
/give @s pamhc2crops:beanseeditem 4
/give @s pamhc2crops:agaveseeditem 4
```

## Saatkatalog der geprüften Version

„Explizit“ verwendet die vorhandenen individuellen Daten. „Erkannt“ verwendet die allgemeinen Ergänzungsregeln. Die Kennungen entsprechen den tatsächlich registrierten Items; die technische Registry-Prüfung ist kein Spieltest jeder Pflanze.

| Pflanze | Saatgegenstand | Regeln |
| --- | --- | --- |
| agave | `pamhc2crops:agaveseeditem` | Erkannt |
| alfalfa | `pamhc2crops:alfalfaseeditem` | Erkannt |
| aloe | `pamhc2crops:aloeseeditem` | Erkannt |
| amaranth | `pamhc2crops:amaranthseeditem` | Erkannt |
| arrowroot | `pamhc2crops:arrowrootseeditem` | Erkannt |
| artichoke | `pamhc2crops:artichokeseeditem` | Erkannt |
| asparagus | `pamhc2crops:asparagusseeditem` | Explizit |
| barley | `pamhc2crops:barleyseeditem` | Explizit |
| barrelcactus | `pamhc2crops:barrelcactusseeditem` | Erkannt |
| bean | `pamhc2crops:beanseeditem` | Explizit |
| bellpepper | `pamhc2crops:bellpepperseeditem` | Erkannt |
| blackberry | `pamhc2crops:blackberryseeditem` | Erkannt |
| blueberry | `pamhc2crops:blueberryseeditem` | Explizit |
| bokchoy | `pamhc2crops:bokchoyseeditem` | Erkannt |
| broccoli | `pamhc2crops:broccoliseeditem` | Explizit |
| brusselsprout | `pamhc2crops:brusselsproutseeditem` | Explizit |
| cabbage | `pamhc2crops:cabbageseeditem` | Explizit |
| cactusfruit | `pamhc2crops:cactusfruitseeditem` | Erkannt |
| calabash | `pamhc2crops:calabashseeditem` | Erkannt |
| candleberry | `pamhc2crops:candleberryseeditem` | Erkannt |
| canola | `pamhc2crops:canolaseeditem` | Erkannt |
| cantaloupe | `pamhc2crops:cantaloupeseeditem` | Explizit |
| cassava | `pamhc2crops:cassavaseeditem` | Erkannt |
| cattail | `pamhc2crops:cattailseeditem` | Erkannt |
| cauliflower | `pamhc2crops:cauliflowerseeditem` | Explizit |
| celery | `pamhc2crops:celeryseeditem` | Explizit |
| chia | `pamhc2crops:chiaseeditem` | Erkannt |
| chickpea | `pamhc2crops:chickpeaseeditem` | Erkannt |
| chilipepper | `pamhc2crops:chilipepperseeditem` | Erkannt |
| cloudberry | `pamhc2crops:cloudberryseeditem` | Erkannt |
| coffeebean | `pamhc2crops:coffeebeanseeditem` | Erkannt |
| corn | `pamhc2crops:cornseeditem` | Explizit |
| cotton | `pamhc2crops:cottonseeditem` | Explizit |
| cranberry | `pamhc2crops:cranberryseeditem` | Erkannt |
| cucumber | `pamhc2crops:cucumberseeditem` | Erkannt |
| eggplant | `pamhc2crops:eggplantseeditem` | Erkannt |
| elderberry | `pamhc2crops:elderberryseeditem` | Erkannt |
| flax | `pamhc2crops:flaxseeditem` | Explizit |
| garlic | `pamhc2crops:garlicseeditem` | Explizit |
| ginger | `pamhc2crops:gingerseeditem` | Explizit |
| grape | `pamhc2crops:grapeseeditem` | Explizit |
| greengrape | `pamhc2crops:greengrapeseeditem` | Erkannt |
| guarana | `pamhc2crops:guaranaseeditem` | Erkannt |
| huckleberry | `pamhc2crops:huckleberryseeditem` | Erkannt |
| jicama | `pamhc2crops:jicamaseeditem` | Erkannt |
| juniperberry | `pamhc2crops:juniperberryseeditem` | Erkannt |
| jute | `pamhc2crops:juteseeditem` | Explizit |
| kale | `pamhc2crops:kaleseeditem` | Explizit |
| kenaf | `pamhc2crops:kenafseeditem` | Explizit |
| kiwi | `pamhc2crops:kiwiseeditem` | Explizit |
| kohlrabi | `pamhc2crops:kohlrabiseeditem` | Erkannt |
| leek | `pamhc2crops:leekseeditem` | Explizit |
| lentil | `pamhc2crops:lentilseeditem` | Erkannt |
| lettuce | `pamhc2crops:lettuceseeditem` | Explizit |
| lotus | `pamhc2crops:lotusseeditem` | Erkannt |
| millet | `pamhc2crops:milletseeditem` | Erkannt |
| mulberry | `pamhc2crops:mulberryseeditem` | Erkannt |
| mustardseeds | `pamhc2crops:mustardseedsseeditem` | Explizit |
| nettles | `pamhc2crops:nettlesseeditem` | Erkannt |
| nopales | `pamhc2crops:nopalesseeditem` | Erkannt |
| oats | `pamhc2crops:oatsseeditem` | Explizit |
| okra | `pamhc2crops:okraseeditem` | Explizit |
| onion | `pamhc2crops:onionseeditem` | Explizit |
| papyrus | `pamhc2crops:papyrusseeditem` | Erkannt |
| parsnip | `pamhc2crops:parsnipseeditem` | Erkannt |
| peanut | `pamhc2crops:peanutseeditem` | Explizit |
| peas | `pamhc2crops:peasseeditem` | Explizit |
| pineapple | `pamhc2crops:pineappleseeditem` | Erkannt |
| quinoa | `pamhc2crops:quinoaseeditem` | Erkannt |
| radish | `pamhc2crops:radishseeditem` | Explizit |
| raspberry | `pamhc2crops:raspberryseeditem` | Erkannt |
| rhubarb | `pamhc2crops:rhubarbseeditem` | Erkannt |
| rice | `pamhc2crops:riceseeditem` | Explizit |
| rutabaga | `pamhc2crops:rutabagaseeditem` | Erkannt |
| rye | `pamhc2crops:ryeseeditem` | Explizit |
| scallion | `pamhc2crops:scallionseeditem` | Explizit |
| sesameseeds | `pamhc2crops:sesameseedsseeditem` | Erkannt |
| sisal | `pamhc2crops:sisalseeditem` | Erkannt |
| sorghum | `pamhc2crops:sorghumseeditem` | Erkannt |
| soybean | `pamhc2crops:soybeanseeditem` | Explizit |
| spiceleaf | `pamhc2crops:spiceleafseeditem` | Erkannt |
| spinach | `pamhc2crops:spinachseeditem` | Erkannt |
| strawberry | `pamhc2crops:strawberryseeditem` | Explizit |
| sunchoke | `pamhc2crops:sunchokeseeditem` | Erkannt |
| sweetpotato | `pamhc2crops:sweetpotatoseeditem` | Explizit |
| taro | `pamhc2crops:taroseeditem` | Explizit |
| tealeaf | `pamhc2crops:tealeafseeditem` | Erkannt |
| tomatillo | `pamhc2crops:tomatilloseeditem` | Erkannt |
| tomato | `pamhc2crops:tomatoseeditem` | Explizit |
| truffle | `pamhc2crops:truffleseeditem` | Erkannt |
| turnip | `pamhc2crops:turnipseeditem` | Erkannt |
| waterchestnut | `pamhc2crops:waterchestnutseeditem` | Erkannt |
| whitemushroom | `pamhc2crops:whitemushroomseeditem` | Erkannt |
| wintersquash | `pamhc2crops:wintersquashseeditem` | Erkannt |
| wolfberry | `pamhc2crops:wolfberryseeditem` | Erkannt |
| yucca | `pamhc2crops:yuccaseeditem` | Erkannt |
| zucchini | `pamhc2crops:zucchiniseeditem` | Erkannt |

## Vorhandene Artenkreuzungen

Die tatsächlichen Standortbedingungen stehen in JEI. Journalrezepte werden nach Entdeckung der Kindart sichtbar.

| Eltern 1 | Eltern 2 | Kindart |
| --- | --- | --- |
| `pamhc2crops:scallion_plant` | `pamhc2crops:corn_plant` | `pamhc2crops:asparagus_plant` |
| `minecraft:wheat_plant` | `minecraft:sugar_cane_plant` | `pamhc2crops:barley_plant` |
| `minecraft:pumpkin_plant` | `minecraft:potato_plant` | `pamhc2crops:bean_plant` |
| `pamhc2crops:strawberry_plant` | `pamhc2crops:soybean_plant` | `pamhc2crops:blueberry_plant` |
| `pamhc2crops:lettuce_plant` | `pamhc2crops:soybean_plant` | `pamhc2crops:broccoli_plant` |
| `pamhc2crops:cabbage_plant` | `pamhc2crops:peas_plant` | `pamhc2crops:brusselsprout_plant` |
| `pamhc2crops:broccoli_plant` | `pamhc2crops:lettuce_plant` | `pamhc2crops:cabbage_plant` |
| `minecraft:melon_plant` | `pamhc2crops:strawberry_plant` | `pamhc2crops:cantaloupe_plant` |
| `pamhc2crops:cabbage_plant` | `pamhc2crops:lettuce_plant` | `pamhc2crops:cauliflower_plant` |
| `minecraft:wheat_plant` | `pamhc2crops:soybean_plant` | `pamhc2crops:celery_plant` |
| `pamhc2crops:barley_plant` | `pamhc2crops:rye_plant` | `pamhc2crops:corn_plant` |
| `pamhc2crops:barley_plant` | `pamhc2crops:soybean_plant` | `pamhc2crops:cotton_plant` |
| `pamhc2crops:onion_plant` | `pamhc2crops:ginger_plant` | `pamhc2crops:garlic_plant` |
| `pamhc2crops:mustardseeds_plant` | `pamhc2crops:peanut_plant` | `pamhc2crops:ginger_plant` |
| `pamhc2crops:blueberry_plant` | `pamhc2crops:cantaloupe_plant` | `pamhc2crops:grape_plant` |
| `pamhc2crops:cantaloupe_plant` | `pamhc2crops:strawberry_plant` | `pamhc2crops:kiwi_plant` |
| `pamhc2crops:scallion_plant` | `pamhc2crops:celery_plant` | `pamhc2crops:leek_plant` |
| `pamhc2crops:soybean_plant` | `pamhc2crops:celery_plant` | `pamhc2crops:lettuce_plant` |
| `pamhc2crops:chilipepper_plant` | `pamhc2crops:bean_plant` | `pamhc2crops:mustardseeds_plant` |
| `pamhc2crops:corn_plant` | `pamhc2crops:rice_plant` | `pamhc2crops:oats_plant` |
| `pamhc2crops:bean_plant` | `pamhc2crops:leek_plant` | `pamhc2crops:okra_plant` |
| `pamhc2crops:celery_plant` | `pamhc2crops:brusselsprout_plant` | `pamhc2crops:onion_plant` |
| `pamhc2crops:peas_plant` | `pamhc2crops:corn_plant` | `pamhc2crops:peanut_plant` |
| `pamhc2crops:soybean_plant` | `pamhc2crops:okra_plant` | `pamhc2crops:peas_plant` |
| `pamhc2crops:tomato_plant` | `pamhc2crops:brusselsprout_plant` | `pamhc2crops:radish_plant` |
| `pamhc2crops:rye_plant` | `minecraft:sugar_cane_plant` | `pamhc2crops:rice_plant` |
| `pamhc2crops:barley_plant` | `minecraft:wheat_plant` | `pamhc2crops:rye_plant` |
| `minecraft:carrot_plant` | `minecraft:sugar_cane_plant` | `pamhc2crops:scallion_plant` |
| `pamhc2crops:bean_plant` | `pamhc2crops:rice_plant` | `pamhc2crops:soybean_plant` |
| `pamhc2crops:lettuce_plant` | `minecraft:cactus_plant` | `pamhc2crops:spinach_plant` |
| `pamhc2crops:radish_plant` | `pamhc2crops:soybean_plant` | `pamhc2crops:strawberry_plant` |
| `minecraft:potato_plant` | `minecraft:sugar_cane_plant` | `pamhc2crops:sweetpotato_plant` |
| `pamhc2crops:sweetpotato_plant` | `minecraft:carrot_plant` | `pamhc2crops:tomato_plant` |

[Texturquellen und SHA-256](pam-visual-provenance-2026-12-06.json) · [Prüfbericht](PAM_ADDON_0219_2026-12-06.md).
