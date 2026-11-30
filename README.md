# Minecraft Paper Plugin: MobDropMultiplier

MobDropMultiplier is a Minecraft Paper plugin with a command for changing the attack damage attribute of Breeze entities in the command user's current world. Despite its name and command wording, it does not modify mob drops or apply changes to all mob types.

## Install

1. Build the project with Java 21 and Maven: `mvn package`.
2. Copy `target/plugin.jar` into your Paper server's `plugins` directory.
3. Start or restart the server.

## Use

Run this command in-game as a player with the `plugin.breeze` permission: `/breeze drop multiplayer <percentage>`. For example, `/breeze drop multiplayer 120%` sets the base attack damage of each Breeze currently in your world to 120% of its existing base value. The command does not affect other mobs or future Breezes, and repeated use applies the percentage to the already-modified value.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/4c4f577c-a6f7-494f-a24e-42480736b7a9?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=4c4f577c-a6f7-494f-a24e-42480736b7a9
