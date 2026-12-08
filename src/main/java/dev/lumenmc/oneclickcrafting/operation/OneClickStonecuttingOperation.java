package dev.lumenmc.oneclickcrafting.operation;

import dev.lumenmc.oneclickcrafting.client.OneClickCraftingMod;
import dev.lumenmc.oneclickcrafting.item.OneClickItemStack;
import dev.lumenmc.oneclickcrafting.operation.v26_1.OneClickStonecuttingOperationImpl;
import dev.lumenmc.oneclickcrafting.stonecutter.OneClickStonecutterRecipe;

public abstract class OneClickStonecuttingOperation extends OneClickOperation {
   public static OneClickStonecuttingOperation create(OneClickCraftingMod mod, int selectedRecipe, OneClickStonecutterRecipe recipe, int button) {
      return new OneClickStonecuttingOperationImpl(mod, selectedRecipe, recipe, button);
   }

   protected OneClickStonecutterRecipe recipe;
   protected DeferredOperation onNextUpdate;

   public OneClickStonecuttingOperation(OneClickCraftingMod mod, int selectedRecipe, OneClickStonecutterRecipe recipe, int button) {
      super(mod, selectedRecipe, button, recipe.result());
      this.recipe = recipe;
   }

   @Override
   protected boolean checkEnabled() {
      if (!getMod().config.isEnableStonecutter()) return false;
      return super.checkEnabled();
   }

   protected void refill() {
      int slot = getMod().inventory.findMatchingSlot(recipe.ingredient());
      if (slot == -1) return;
      int count = getMod().inventory.getSlot(slot).count();
      boolean multi = count > 1;
      if (multi) {
         getMod().inventory.leftClickSlot(slot);
         getMod().inventory.rightClickSlot(0);
         getMod().inventory.leftClickSlot(slot);
      } else {
         getMod().inventory.shiftClickSlot(slot);
      }
   }
}
