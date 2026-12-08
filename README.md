# Lumen One Click Crafting (LumenMC fork)

Fork of [BreadMoirai/OneClickCrafting](https://github.com/BreadMoirai/OneClickCrafting) by BreadMoirai (MIT, original copyright kept in `LICENSE`), Minecraft 26.3 only. Renamed from OneClickCrafting (2.5.0): mod id is now `lumenoneclickcrafting`, package `dev.lumenmc.oneclickcrafting`, jar `lumenoneclickcrafting-<version>+26.3.jar`.

What this fork adds:
- **Frozen recipe book while you craft**: with "craftable only" on, crafting changes your inventory and vanilla reorders the book, so new recipes (e.g. anvil after iron blocks) shift under the cursor. Now the book keeps its layout while you click recipes. It refreshes when the mouse leaves the book or after a timeout (default 1000 ms).
- **Hold to repeat**: keep the mouse button down on a recipe to repeat the craft (uses the repeat delay/interval settings).
- Settings screen on [LumenUI](https://github.com/lumenmcsmp/LumenUI) (required, `lumenui >=0.3.0`; put the release jar in `libs/` to build). Spanish (es_ar) added.


Rename notes (2.5.0): the old `config/oneclickcrafting.json` is copied once to `config/lumenoneclickcrafting.json` (the old file is left alone). Keybind assignments (toggle hold / repeat last) are stored by key name, so they reset once. Remove the old `one-click-crafting` jar when installing.

Not verified in a game window yet. The rest of this README is upstream's.

# OneClickCrafting

Supports RecipeBook and Stonecutter

This mod is clientside only.
After selecting a recipe in the recipe book, the client will shift-click the crafted 
item from the result slot into your inventory.

- Clicking a recipe will craft 1 of that item.  
  - This can be limited to only left click or only right click (by default, right click only)
- Shift-clicking a recipe will craft 1 stack of that item.
- Holding the drop key and clicking a recipe will craft 1 of that item and drop it.  
- Holding the drop key, Shift, and clicking on a recipe will drop a stack's worth of crafts.

### Keybinds
- Toggle (Hold)
  - Holding this key will enable or disable the mod functionality
  - If `Always On` is `True`, holding this key will disable the mod and vice versa.
- Repeat Last
  - Attempt to craft the last crafted recipe again by clicking it again in the recipe book.
  - This can be held down to craft as fast as possible
  
### Configurable Settings
- Enable on Left Click
- Enable on Right Click
- Always ON
- Alt Toggle (Hold)
  - Enables holding Alt to toggle the mod's functionality
- Ctrl Toggle (Hold)
  - Enables holding Ctrl to toggle the mod's functionality
- Enable Drop Key on Craft
  - Holding the drop key while clicking on a recipe will drop the results into the world 
  instead of moving them into your inventory
  
### Dependencies 

[Fabric API](https://modrinth.com/mod/fabric-api) is required.  
[ModMenu](https://modrinth.com/mod/modmenu) can be installed to configure the mod.

## Contributing
Feel free to fork this repo and submit PRs for fixes and/or improvements.
I can be reached on [The Fabric Project](https://discord.gg/AyRqsEcJmz) Discord server.
