package com.konotop.stratatech.BopBiomeIntegration;

import java.util.List;

import com.concinnity.tfcbiomegen.api.BiomeAPI;
import com.concinnity.tfcbiomegen.api.BiomeEnums;
import com.konotop.stratatech.stratatech;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

/** Регистрация биомов мода. Новый биом = одна запись в BIOMES (+ JSON в data/). */
public final class BopBiomeIntegration {

    private BopBiomeIntegration() {}

    /** Правило размещения: на каком слое TFC, при какой температуре/осадках и как часто. */
    private record Placement(
            BiomeEnums.Layer layer,
            float tempMin, float tempMax,    // °C
            float rainMin, float rainMax,    // мм осадков
            float rarity                     // 0.0 .. 1.0
    ) {}

    /** Описание биома: рельеф, поверхность, переход в реку, список правил размещения. */
    private record BiomeDef(
            String name,                      // имя = имя JSON-файла
            String heightmap,                 // plains, hills, mountains ...
            BiomeEnums.Surface surface,
            BiomeEnums.RiverBlend riverBlend,
            boolean spawnable,
            List<Placement> placements

    ) {}

    private static final List<BiomeDef> BIOMES = List.of(
            new BiomeDef(
                    "lavender_field", "plains",
                    BiomeEnums.Surface.NORMAL,
                    BiomeEnums.RiverBlend.FLOODPLAIN,
                    true,
                    List.of(
                            new Placement(BiomeEnums.Layer.PLAINS, 5f, 18f, 150f, 300f, 0.05f),
                            new Placement(BiomeEnums.Layer.HILLS, 0f, 12f, 200f, 350f, 0.03f)
                    )
            )
            // , new BiomeDef("другой_биом", ...)
    );

    /** Вызывать один раз из конструктора главного класса мода. */
    public static void register(IEventBus modEventBus, String modId) {
        BiomeAPI.init(modEventBus, modId);

        for (BiomeDef def : BIOMES) {
            var biome = BiomeAPI.registerBiome(
                    modId,
                    def.name(),
                    BiomeAPI.parseHeightmap(def.heightmap()),
                    def.surface(),
                    def.riverBlend(),
                    def.spawnable()
            );

            for (Placement p : def.placements()) {
                BiomeAPI.place(biome)
                        .replaces(p.layer())
                        .temperature(p.tempMin(), p.tempMax())
                        .rainfall(p.rainMin(), p.rainMax())
                        .rarity(p.rarity())
                        .register();
            }
        }
    }
}