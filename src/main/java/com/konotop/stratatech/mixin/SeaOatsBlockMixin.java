package com.konotop.stratatech.mixin;

import biomesoplenty.block.SeaOatsBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import biomesoplenty.block.FoliageBlockBOP;

import java.util.Set;

@Mixin({SeaOatsBlock.class, FoliageBlockBOP.class})

public abstract class SeaOatsBlockMixin
{
    @Unique
    private static final Set<ResourceLocation> STRATATECH_EXTRA_SOILS = Set.of(
            ResourceLocation.parse("tfc:sand/white"),
            ResourceLocation.parse("tfc:sand/yellow"),
            ResourceLocation.parse("tfc:sand/red"),
            ResourceLocation.parse("tfc:sand/pink"),
            ResourceLocation.parse("tfc:sand/green"),
            ResourceLocation.parse("tfc:sand/black"),
            ResourceLocation.parse("tfc:sand/brown")
    );

    @Unique
    private static final TagKey<Block> STRATATECH_PLANTS =
            TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("stratatech", "tfc_sand_plants"));

    @Inject(method = "canSurvive", at = @At("HEAD"), cancellable = true)
    private void stratatech$allowTfcSand(BlockState state, LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> cir)
    {
        // Только растения из нашего тега
        if (!state.is(STRATATECH_PLANTS)) return;

        // Верхняя половина двойных растений стоит не на почве
        if (state.hasProperty(DoublePlantBlock.HALF)
                && state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER) return;

        BlockState soil = level.getBlockState(pos.below());
        if (STRATATECH_EXTRA_SOILS.contains(BuiltInRegistries.BLOCK.getKey(soil.getBlock())))
        {
            cir.setReturnValue(true);
        }
    }
}