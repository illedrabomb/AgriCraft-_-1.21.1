# Beta 6 playtest deployment — 2026-12-10

Source integration commit 44f115188 with core and Pam versions set to 1.1.0-beta.6. Gradle :test, :pam-hc2:test, :jar and :pam-hc2:jar succeeded. Both JARs installed and SHA-256 verified on G: playtest client and dedicated development server. Legacy agrigenesis_wateringcans beta.3 was disabled and preserved on both sides; NotTyzo Watering Cans remains installed.

- Core SHA-256: a2a44e525aefe8958eb33cd8042c74a5cd7b8c765b2373b377e0053021c7cb71
- Pam SHA-256: 6db8535b93244257e49741b73606dbe1e23e2e1742fb209f1105775fc8e30bb7
- Server started successfully on port 25565, lists core and Pam beta.6, Watering Cans 1.0.6, Jade and Patchouli. Existing Pam rabbit_food tag error persists.
- Startup does not prove watering integration, basin rendering, or behavior in a client. Those require playtests; test with and without optional mod remains outstanding. The other failures and comments in PLAYTEST_RESULTS_2026-12-10.md remain open unless separately addressed.
