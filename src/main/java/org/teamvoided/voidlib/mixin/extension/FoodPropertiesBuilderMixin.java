package org.teamvoided.voidlib.mixin.extension;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.teamvoided.voidlib.api.item.FoodPropertiesBuilderExtension;

import java.util.Optional;

@SuppressWarnings("AddedMixinMembersNamePattern")
@Mixin(FoodProperties.Builder.class)
public class FoodPropertiesBuilderMixin implements FoodPropertiesBuilderExtension {

    @Shadow
    private float eatSeconds;

    @Shadow
    private Optional<ItemStack> usingConvertsTo;

    @Override
    public FoodProperties.@NotNull Builder eatSeconds(float seconds) {
        eatSeconds = seconds;
        return (FoodProperties.Builder) (Object) this;
    }

    @Override
    public FoodProperties.@NotNull Builder usingConvertsTo(@NotNull ItemStack stack) {
        usingConvertsTo = Optional.of(stack);
        return (FoodProperties.Builder) (Object) this;
    }

}