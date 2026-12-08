//? if >=1.21.2 {
package dev.lumenmc.oneclickcrafting.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractRecipeBookScreen.class)
public interface AbstractRecipeBookScreenAccessor {
   @Accessor
   RecipeBookComponent<?> getRecipeBookComponent();
}
//? } else {

/*package dev.lumenmc.oneclickcrafting.mixin;
public interface AbstractRecipeBookScreenAccessor {}

*///? }
