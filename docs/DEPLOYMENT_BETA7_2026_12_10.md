# Beta 7: basin humidity and crop-stick rendering

Playtest feedback on beta.6: lower and upper stick extensions were too transparent, and the sticks protruded too high. Alfa grew in a watery basin, wheat in a dry basin, and water could be removed from an occupied incompatible basin. User reported the watering can working.

The lower stick extension now samples only the opaque four pixels of its texture. Upper extensions were removed; ordinary upper block model remains unchanged. Basin crops without an explicit humidity rule default to damp/wet rather than accepting dry or watery; explicitly configured humidity rules still use their declared comparison and Strength tolerance. A bucket transition checks the occupied plant's target soil and humidity before changing the basin. This affects all crops on basins without an explicit humidity requirement; validate representative normal and specialist crops in game. No changes were made to ordinary farmland or watering can behavior.

Core and Pam build/test tasks succeeded. Main and Pam beta.7 JARs were installed and hashes verified on client and server; beta.6 JARs retained with disabled extension. Prior server process was force-stopped as authorized. Startup and gameplay are separate checks; the texture, planting, hydration, and bucket effects require user retesting.

Core SHA256: 87a5aa1d4e17353bf8856b91a19c214918bba0ad40e3b391fda699d5f029ea3a
Pam SHA256: c7e0e668a46885c29a854ed3f5e7964150a64612fcc8fcb70a1e6d618f56d0d9
