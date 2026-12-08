package dev.lumenmc.oneclickcrafting.input;

import dev.lumenmc.oneclickcrafting.mixin.KeyMappingAccessor;
import net.minecraft.client.Minecraft;

public class DropBinding extends InputBindingImpl {
   public DropBinding() {
      super(null);
   }

   @Override
   public boolean isDown() {
      return OneClickCraftingInput.isKeyDown(
         OneClickCraftingInput.keyboardCode(((KeyMappingAccessor) Minecraft.getInstance().options.keyDrop).getKey()));
   }
}
