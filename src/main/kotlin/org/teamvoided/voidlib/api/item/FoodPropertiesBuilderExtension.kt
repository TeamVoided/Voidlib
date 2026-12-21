package org.teamvoided.voidlib.api.item

import net.minecraft.world.food.FoodProperties
import net.minecraft.world.item.ItemStack

interface FoodPropertiesBuilderExtension {

    fun eatSeconds(seconds: Float): FoodProperties.Builder

    fun usingConvertsTo(stack: ItemStack): FoodProperties.Builder

}