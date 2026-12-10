# Playtest export 2026-12-10: AgriGenesis 1.1 beta.5

Source: user-provided test-results-2026-12-10.zip, suite agrigenesis-1.1-beta5-playtest-v1.2. Export contains 30 PASS, 2 FAIL and 1 OPEN; no screenshots. PASS records are player reports, not independent automated verification.

- BED-16 FAIL: player could plant agave on an empty basin and fill it afterwards; other plants could be placed on straw. Confirm intended crop and moisture rules before changing data or rejecting planting. Straw could not be removed while occupied.
- BED-20 FAIL and PAM-02 PASS comment: on filled water beds plants appear at the basin bottom rather than just below the water; straw height looked right. Rendering change prepared; live visual verification remains open.
- BED-03 OPEN: straw insertion and removal remains unreported.
- BOOK-11 PASS comment: breeding recipes for analyzed seeds appear to be missing; investigate discovery rules and presentation, do not infer a cause.
- ANALYZER-08 PASS comment: Patchouli and experimental books did not work in the normal analyzer; investigate separately.
- REG-04 PASS comment: the pumpkin inside the crop sticks still appeared too large despite the status. The previous beta.5 change adjusted foliage, not the fruit; investigate the separate fruit size.
- User confirms watering can behavior is satisfactory; CAN-01, CAN-02, CAN-03 and CAN-08 were marked PASS. Integration into core requested separately.

## Watering and basin follow-up
The former watering addon is moved to core with a mixin plugin that opts in only for Watering Cans internal version 1.0.6. If the legacy addon remains installed, core integration is skipped to avoid applying the same hook twice; it should be removed on deployment. Other versions remain unsupported. Basin crop-stick rendering extends posts from the bottom of the basin to the top of the upper block, including empty crop sticks. Plant offset is selected by dry, straw, and full-water basin. These are source changes only, not verified in a running client/server. Test startup without Watering Cans, with verified Watering Cans and no old addon, with the old addon present, and with an unsupported version; also inspect normal and cross sticks over all basin states.
