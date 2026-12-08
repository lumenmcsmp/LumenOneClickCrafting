package dev.lumenmc.oneclickcrafting.client;

import dev.lumenmc.oneclickcrafting.config.OneClickCraftingConfig;
import dev.lumenmc.oneclickcrafting.input.OneClickCraftingInput;
import dev.lumenmc.oneclickcrafting.inventory.OneClickInventory;
import dev.lumenmc.oneclickcrafting.recipebook.OneClickRecipeBook;
import dev.lumenmc.oneclickcrafting.stonecutter.OneClickStonecutter;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Supplier;


@Environment(EnvType.CLIENT)
public class OneClickCraftingMod implements ClientModInitializer {

   private static final Logger LOGGER = LoggerFactory.getLogger("lumenoneclickcrafting");
   private static OneClickCraftingMod INSTANCE;

   public static void debug(String message) {
      debug(message, () -> true);
   }

   public static void debug(String message, Supplier<Boolean> condition) {
      if (INSTANCE != null && INSTANCE.config.isDebugLogging() && condition.get()) {
         LOGGER.info("[OCC] {}", message);
      }
   }

   public final FreezeController freeze = new FreezeController();
   public OneClickCraftingConfig config;
   public OneClickCraftingInput input;
   public OneClickCraftingHandler craftingHandler;
   public OneClickStonecuttingHandler stonecuttingHandler;
   public OneClickInventory inventory;
   public OneClickRecipeBook recipeBook;
   public OneClickStonecutter stonecutter;

   public static OneClickCraftingMod getInstance() {
      return INSTANCE;
   }

   @Override
   public void onInitializeClient() {
      INSTANCE = this;
      OneClickCraftingConfig.loadModConfig();
      config = OneClickCraftingConfig.getInstance();
      inventory = OneClickInventory.getInstance();
      recipeBook = OneClickRecipeBook.getInstance();
      stonecutter = OneClickStonecutter.getInstance();
      input = new OneClickCraftingInput();
      input.registerBindings();
      craftingHandler = new OneClickCraftingHandler(this);
      craftingHandler.onInitialize();
      stonecuttingHandler = new OneClickStonecuttingHandler(this);
      stonecuttingHandler.onInitialize();
   }

}
