package com.konotop.stratatech.mixin;

import biomesoplenty.util.SimpleBlockPredicate;
import biomesoplenty.worldgen.feature.misc.HugeToadstoolFeature;
import com.mojang.serialization.Codec;
import net.dries007.tfc.common.TFCTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HugeToadstoolFeature.class, remap = false)
public abstract class HugeToadstoolFeatureMixin {

    @Shadow
    protected SimpleBlockPredicate placeOn;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void addTfcSoils(Codec<NoneFeatureConfiguration> deserializer, CallbackInfo ci) {
        SimpleBlockPredicate original = this.placeOn;

        this.placeOn = (world, pos) -> {
            if (original.matches(world, pos)) {
                return true;
            }

            BlockState state = world.getBlockState(pos);
            return state.is(TFCTags.Blocks.GRASS)       // Весь дерн/трава TFC
                    || state.is(TFCTags.Blocks.DIRT)        // Вся земля TFC (суглинок, ил, чернозем и др.)
                    || state.is(TFCTags.Blocks.COARSE_DIRT) // Каменистая/грубая земля TFC
                    || state.is(TFCTags.Blocks.DUFF)        // Лесная подстилка/перегной (отлично подходит для грибов)
                    || state.is(TFCTags.Blocks.MUD)         // Грязь TFC
                    || state.is(BlockTags.SAND);            // Все пески (TFC регистрирует свои пески в ванильный тег)
        };
    }
}
