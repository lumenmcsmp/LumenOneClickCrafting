package com.github.breadmoirai.oneclickcrafting.config.modmenu;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class OneClickCraftingModMenuEntry implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return dev.leivur.ui.config.ModMenuSupport.factory(com.github.breadmoirai.oneclickcrafting.config.OneClickCraftingLeivurScreen::create);
    }
}
