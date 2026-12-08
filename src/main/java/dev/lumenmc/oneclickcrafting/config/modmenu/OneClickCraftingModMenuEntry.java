package dev.lumenmc.oneclickcrafting.config.modmenu;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class OneClickCraftingModMenuEntry implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return dev.lumenmc.ui.config.ModMenuSupport.factory(dev.lumenmc.oneclickcrafting.config.OneClickCraftingLumenScreen::create);
    }
}
