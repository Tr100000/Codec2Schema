### Changed
- The `codec2schema:main` entrypoint has been renamed to `codec2schema:common`
- Now built with Stonecutter!
- The mod now uses creates schemas using a builder-based system, mostly to prevent typos
- Changed how datapack schemas are generated to make updating to new versions easier
- Changed when schemas are generated (I have no idea why this works, but it seems to have a positive effect)
- Duplicate plugin ids will no longer throw an error, and will log an error instead
