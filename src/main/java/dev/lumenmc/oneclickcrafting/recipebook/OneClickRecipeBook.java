package dev.lumenmc.oneclickcrafting.recipebook;

import dev.lumenmc.oneclickcrafting.item.OneClickItemStack;
import dev.lumenmc.oneclickcrafting.recipebook.v26_1.OneClickRecipeBookImpl;

public interface OneClickRecipeBook {
   static OneClickRecipeBook getInstance() {
      return new OneClickRecipeBookImpl();
   }

   int selectLast(boolean isShift);

   OneClickItemStack recipeResult(int recipeId);

}