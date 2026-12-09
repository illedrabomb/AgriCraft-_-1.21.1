# Beta 5 playtest: research book rendering and pumpkin foliage

- Player reported blurred contents but sharp navigation buttons in both research books. Their common VanillaResearchBookScreen drew the book before Screen.render reapplied its background blur. Drawing the content in renderBackground after the base background keeps it behind widgets and tooltips, following the prior SeedJournalScreen fix. Both standalone and embedded paths need in-game visual verification.
- Pumpkin foliage rendered on crop sticks is scaled to 85% of its former height and width; the internal fruit is unchanged. No plant or harvest logic was changed. In-game visual verification is pending.
- NeoForge core and Pam build/test tasks succeeded. Main and Pam beta.5 JARs were installed on the test server and G: client with matching SHA-256 hashes. Watering Cans compatibility remains beta.3. The previous server process was force-stopped before restarting, as previously authorized.
- Main JAR SHA-256: f37b874916ab49bc75a747c7ce7d91c0502fed309534f28a93bb74d83b54e160
- Pam JAR SHA-256: 2658001908e97b1c4dc3a35dceb40b58459065eee650188135d37949ea67cdde
