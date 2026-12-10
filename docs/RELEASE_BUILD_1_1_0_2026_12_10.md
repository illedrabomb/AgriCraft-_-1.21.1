# AgriGenesis 1.1.0 release build — 2026-12-10

Source: d23bf0213 with main and Pam versions set to 1.1.0. Gradle :test :pam-hc2:test :jar :pam-hc2:jar succeeded. Core test reports: 310 tests, 0 failures, 0 skipped; Pam reports: 20 tests, 0 failures, 0 skipped. NeoForge 1.21.1; Java 21. Pam build used the local Pam Crops 1.0.9 jar as test runtime only.

- Core: agrigenesis-1.1.0.jar; SHA-256 550d6609c8ebcbe2e7de9520d8b6a7a23104678fb439325a7fa0a9b7b2fbeaec. Metadata confirms 1.1.0, Minecraft 1.21.1, NeoForge >= 21.1.265, and built-in watering mixin config.
- Pam: agrigenesis_pam-1.1.0.jar; SHA-256 01267583917dc4cc81cb718f1f25ab8573707c4f5290911a887dbe590d8d6078. Metadata confirms 1.1.0 and requires AgriGenesis exactly 1.1.0 plus Pam Crops.
- User confirmed the beta.8 follow-up checks for hidden new books and the existing Seed Journal, and previously confirmed beta.7 crop-stick appearance. Multiplayer explicitly excluded by user. Previous results and unverified findings remain in PLAYTEST_RESULTS_2026-12-10.md: pumpkin size comment and basin observations; new research books deferred to 1.2.
- These exact 1.1.0 JARs have not been tested in Minecraft or installed on client/server; the last tested build was beta.8. Optional Watering Cans absent/incompatible-version startup is not verified. The Pam rabbit_food tag error appeared in previous server logs. Build and unit tests do not establish that these remaining checks passed.
- Build artifacts have not been published or uploaded to CurseForge; beta.8 remains installed in the playtest environment.
