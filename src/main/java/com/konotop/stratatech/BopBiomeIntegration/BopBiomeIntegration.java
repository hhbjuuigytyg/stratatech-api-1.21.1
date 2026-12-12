package com.konotop.stratatech.BopBiomeIntegration;

import java.util.List;

import com.concinnity.tfcbiomegen.api.BiomeAPI;
import com.concinnity.tfcbiomegen.api.BiomeEnums;
import net.neoforged.bus.api.IEventBus;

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
                    "lavender_field", "hills",
                    BiomeEnums.Surface.LOWLANDS,
                    BiomeEnums.RiverBlend.BANKED,
                    false,
                    List.of(
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 10f, 26f, 100f, 260f, 0.5f),
                            new Placement(BiomeEnums.Layer.PLAINS, 12f, 26f, 100f, 240f, 0.4f),
                            new Placement(BiomeEnums.Layer.HILLS, 12f, 26f, 100f, 240f, 0.4f)
                    )
            )
            /*
            new BiomeDef(
                    "aspen_glade", "rolling_hills",
                    BiomeEnums.Surface.LOWLANDS,
                    BiomeEnums.RiverBlend.FLOODPLAIN, // или TALL_BANKED для более выраженных речных долин в лесу
                    false,
                    List.of(
                            // Пологие холмы — основной рельеф для светлой рощи
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 4f, 16f, 150f, 320f, 0.7f),
                            // Холмы — переход к предгорьям
                            new Placement(BiomeEnums.Layer.HILLS, 3f, 15f, 160f, 340f, 0.6f),
                            // Возвышенности — осины часто растут на границе с горными лесами
                            new Placement(BiomeEnums.Layer.HIGHLANDS, 2f, 13f, 170f, 350f, 0.4f),
                            // Равнины — для небольших полян в умеренно-прохладном поясе
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 17f, 150f, 300f, 0.4f)
                    )
            ),
            new BiomeDef(
                    "auroral_garden", "rolling_hills",
                    BiomeEnums.Surface.NORMAL, // или PATTERNED_GROUND, если хочется эффект вечной мерзлоты
                    BiomeEnums.RiverBlend.BANKED, // выраженные берега, характерные для северных таёжных рек
                    false,
                    List.of(
                            // Пологие холмы — основной рельеф для северного редколесья и полярного сияния
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, -14f, -2f, 120f, 300f, 0.75f),
                            // Равнины — открытые заснеженные поляны с ирисами и фиалками
                            new Placement(BiomeEnums.Layer.PLAINS, -15f, -3f, 110f, 280f, 0.65f),
                            // Возвышенности — пихтовые леса на холодных склонах
                            new Placement(BiomeEnums.Layer.HIGHLANDS, -16f, -4f, 130f, 320f, 0.5f),
                            // Край ледникового щита — переходная зона перед сплошными ледниками
                            new Placement(BiomeEnums.Layer.ICE_SHEET_EDGE, -18f, -5f, 100f, 260f, 0.45f)
                    )
            ),
            new BiomeDef(
                    "bayou", "lowlands",
                    BiomeEnums.Surface.LOWLANDS, // рыхлая, влажная низинная почва, идеальная для болот
                    BiomeEnums.RiverBlend.FLOODPLAIN, // широкие разливы и пологие затопляемые берега
                    false,
                    List.of(
                            // Низины — основной рельеф для заболоченных лесов и заводей
                            new Placement(BiomeEnums.Layer.LOWLANDS, 16f, 28f, 300f, 500f, 0.85f),
                            // Равнины — для влажных прибрежных и лесных участков
                            new Placement(BiomeEnums.Layer.PLAINS, 17f, 29f, 320f, 500f, 0.6f),
                            // Пологие холмы — редкие приподнятые островки леса в болотистой зоне
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 18f, 28f, 340f, 500f, 0.35f)
                    )
            ),
            new BiomeDef(
                    "bog", "lowlands",
                    BiomeEnums.Surface.LOWLANDS, // рыхлая влажная низинная почва, идеальная для топей и торфяников
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие заболоченные берега и разливы
                    false,
                    List.of(
                            // Низины — основной рельеф для северных и умеренно-прохладных болот
                            new Placement(BiomeEnums.Layer.LOWLANDS, 2f, 12f, 240f, 450f, 0.85f),
                            // Равнины — открытые кочковатые торфяники с кустами и ягодниками
                            new Placement(BiomeEnums.Layer.PLAINS, 3f, 13f, 250f, 440f, 0.65f),
                            // Пологие холмы — переходные участки между топью и сухим лесом
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 4f, 12f, 260f, 420f, 0.4f)
                    )
            ),
            new BiomeDef(
                    "cold_desert", "plains",
                    BiomeEnums.Surface.ROCKY, // каменистая почва с выходами породы и валунами, идеально для холодной пустыни
                    BiomeEnums.RiverBlend.BANKED, // чёткие обрывистые берега рек в засушливом рельефе
                    false,
                    List.of(
                            // Равнины — основной рельеф для холодных пустынь и степей
                            new Placement(BiomeEnums.Layer.PLAINS, -6f, 6f, 0f, 110f, 0.8f),
                            // Каменистые плато — возвышенные засушливые пустоши
                            new Placement(BiomeEnums.Layer.PLATEAU, -8f, 4f, 0f, 100f, 0.65f),
                            // Пологие холмы — выветренные песчано-каменистые увалы
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, -5f, 6f, 10f, 120f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "coniferous_forest", "rolling_hills",
                    BiomeEnums.Surface.NORMAL, // стандартная лесная почва с дёрном для густого хвойного леса
                    BiomeEnums.RiverBlend.BANKED, // выраженные речные долины лесного пояса
                    false,
                    List.of(
                            // Пологие холмы — основной рельеф для хвойного леса
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 0f, 12f, 180f, 360f, 0.8f),
                            // Холмы — лесистые предгорья
                            new Placement(BiomeEnums.Layer.HILLS, -2f, 11f, 190f, 380f, 0.7f),
                            // Возвышенности — горная тайга
                            new Placement(BiomeEnums.Layer.HIGHLANDS, -4f, 10f, 200f, 400f, 0.55f),
                            // Равнины — таёжные лесные массивы в умеренно-прохладном поясе
                            new Placement(BiomeEnums.Layer.PLAINS, 1f, 13f, 180f, 340f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "crag", "mountains",
                    BiomeEnums.Surface.ROCKY, // каменистая поверхность с выходами скальной породы и валунами
                    BiomeEnums.RiverBlend.CANYON, // глубокие скалистые ущелья и каньоны для горных рек
                    false,
                    List.of(
                            // Молодые горы — основной рельеф для острых утёсов и скал
                            new Placement(BiomeEnums.Layer.MOUNTAINS, 4f, 18f, 160f, 360f, 0.85f),
                            // Старые горы — выветренные горные хребты
                            new Placement(BiomeEnums.Layer.OLD_MOUNTAINS, 5f, 19f, 170f, 380f, 0.7f),
                            // Каньоны — крутые скалистые обрывы
                            new Placement(BiomeEnums.Layer.CANYONS, 6f, 20f, 150f, 340f, 0.65f),
                            // Высокогорья — предгорья с мхом и горными лугами
                            new Placement(BiomeEnums.Layer.HIGHLANDS, 6f, 18f, 180f, 360f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "dead_forest", "rolling_hills",
                    BiomeEnums.Surface.ROCKY, // бедная каменистая почва, подчеркивающая атмосферу увядшего леса
                    BiomeEnums.RiverBlend.BANKED, // чёткие речные берега прохладного лесного пояса
                    false,
                    List.of(
                            // Пологие холмы — основной рельеф для сухого мёртвого леса
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 0f, 12f, 110f, 220f, 0.7f),
                            // Холмы — разреженные лесные массивы на возвышениях
                            new Placement(BiomeEnums.Layer.HILLS, -2f, 11f, 120f, 230f, 0.6f),
                            // Равнины — открытые пустоши с высохшими деревьями
                            new Placement(BiomeEnums.Layer.PLAINS, 1f, 13f, 100f, 200f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "dryland", "plains",
                    BiomeEnums.Surface.ROCKY, // засушливая каменисто-песчаная почва с редкой растительностью
                    BiomeEnums.RiverBlend.BANKED, // обрывистые берега пересыхающих степных рек
                    false,
                    List.of(
                            // Равнины — основной рельеф для жарких засушливых саванн и редколесий
                            new Placement(BiomeEnums.Layer.PLAINS, 18f, 30f, 30f, 130f, 0.8f),
                            // Пологие холмы — сухие кустарниковые возвышенности
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 17f, 29f, 40f, 140f, 0.65f),
                            // Плато — засушливые плоскогорья с кактусами и сухими кустами
                            new Placement(BiomeEnums.Layer.PLATEAU, 16f, 28f, 30f, 120f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "dune_beach", "plains",
                    BiomeEnums.Surface.GRASSY_DUNES, // песчаные дюны с травянистым покровом, идеальные для морского овса
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие песчаные отмели в местах впадения рек
                    false,
                    List.of(
                            // Равнины — прибрежные песчаные полосы и пологие дюны
                            new Placement(BiomeEnums.Layer.PLAINS, 10f, 24f, 120f, 320f, 0.7f),
                            // Низины — влажные приморские участки за линией прибоя
                            new Placement(BiomeEnums.Layer.LOWLANDS, 11f, 25f, 130f, 340f, 0.6f)
                    )
            ),
            new BiomeDef(
                    "field", "plains",
                    BiomeEnums.Surface.NORMAL, // плодородный луговой дёрн для разнотравья и цветов
                    BiomeEnums.RiverBlend.FLOODPLAIN, // широкие пологие речные долины и луга
                    false,
                    List.of(
                            // Равнины — основной рельеф для просторных цветущих полей
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 18f, 200f, 380f, 0.85f),
                            // Пологие холмы — живописные луговые увалы с редкими рощами
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 17f, 210f, 390f, 0.7f),
                            // Низины — влажные приречные луга
                            new Placement(BiomeEnums.Layer.LOWLANDS, 7f, 19f, 220f, 400f, 0.5f)
                    )

            ),
            new BiomeDef(
                    "fir_clearing", "rolling_hills",
                    BiomeEnums.Surface.NORMAL, // стандартный лесной дёрн для светлых пихтовых полян
                    BiomeEnums.RiverBlend.BANKED, // выраженные берега рек в умеренно-прохладном лесном поясе
                    false,
                    List.of(
                            // Пологие холмы — основной рельеф для пихтовых просек и редколесий
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 2f, 14f, 180f, 360f, 0.8f),
                            // Равнины — открытые травянистые поляны среди пихт
                            new Placement(BiomeEnums.Layer.PLAINS, 3f, 15f, 170f, 340f, 0.7f),
                            // Холмы — переходная зона к более густым хвойным лесам
                            new Placement(BiomeEnums.Layer.HILLS, 1f, 13f, 190f, 380f, 0.6f)
                    )
            ),
            new BiomeDef(
                    "floodplain", "lowlands",
                    BiomeEnums.Surface.LOWLANDS, // влажная низинная поверхность для затапливаемых пойм
                    BiomeEnums.RiverBlend.FLOODPLAIN, // широкие мелководные разливы рек
                    false,
                    List.of(
                            // Низины — основной рельеф для затопленных тропических пойм
                            new Placement(BiomeEnums.Layer.LOWLANDS, 18f, 30f, 340f, 500f, 0.9f),
                            // Равнины — влажные приречные долины дождевых лесов
                            new Placement(BiomeEnums.Layer.PLAINS, 19f, 30f, 350f, 500f, 0.7f)
                    )
            ),
            new BiomeDef(
                    "forested_field", "rolling_hills",
                    BiomeEnums.Surface.NORMAL, // плодородный лесостепной дёрн для луговых цветов и дубовых рощ
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие зелёные речные долины
                    false,
                    List.of(
                            // Пологие холмы — основной рельеф для лесистых полей и перелесков
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 17f, 210f, 390f, 0.85f),
                            // Равнины — переходная зона от открытых полей к лесам
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 18f, 200f, 380f, 0.7f),
                            // Холмы — более густые лесные массивы на возвышенностях
                            new Placement(BiomeEnums.Layer.HILLS, 4f, 16f, 220f, 400f, 0.55f)
                    )
            ),
            new BiomeDef(
                    "fungal_jungle", "lowlands",
                    BiomeEnums.Surface.LOWLANDS, // влажная, богатая органикой почва для мицелия и гигантских грибов
                    BiomeEnums.RiverBlend.FLOODPLAIN, // заболоченные тропические речные берега с тростником
                    false,
                    List.of(
                            // Низины — основной рельеф для влажных грибных джунглей
                            new Placement(BiomeEnums.Layer.LOWLANDS, 19f, 30f, 340f, 500f, 0.85f),
                            // Равнины — густые экваториальные леса с мицелием и поганками
                            new Placement(BiomeEnums.Layer.PLAINS, 20f, 30f, 350f, 500f, 0.7f),
                            // Пологие холмы — заросшие грибами тропические возвышенности
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 18f, 29f, 330f, 490f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "grassland", "rolling_hills",
                    BiomeEnums.Surface.NORMAL, // плодородный травянистый дёрн для открытых пастбищ и лугов
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие зелёные речные долины, удобные для тростника
                    false,
                    List.of(
                            // Пологие холмы — основной волнистый рельеф для травянистых лугов
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 8f, 20f, 180f, 360f, 0.85f),
                            // Равнины — широкие открытые степи и пастбища
                            new Placement(BiomeEnums.Layer.PLAINS, 9f, 21f, 170f, 350f, 0.8f),
                            // Холмы — возвышенные луговые увалы
                            new Placement(BiomeEnums.Layer.HILLS, 7f, 19f, 190f, 380f, 0.6f)
                    )
            ),
            new BiomeDef(
                    "gravel_beach", "plains",
                    BiomeEnums.Surface.SHORE_ROCKY, // каменисто-галечное побережье из булыжника и гравия
                    BiomeEnums.RiverBlend.BANKED, // чёткие галечные берега при впадении рек в море
                    false,
                    List.of(
                            // Низины — прибрежные полосы и галечные отмели
                            new Placement(BiomeEnums.Layer.LOWLANDS, 2f, 15f, 150f, 350f, 0.7f),
                            // Равнины — пологие каменистые берега
                            new Placement(BiomeEnums.Layer.PLAINS, 3f, 16f, 140f, 340f, 0.6f)
                    )
            ),
            new BiomeDef(
                    "highland", "highlands",
                    BiomeEnums.Surface.ROCKY, // травянистая почва с частыми выходами камня и валунами
                    BiomeEnums.RiverBlend.TALL_BANKED, // глубокие крутые речные долины возвышенностей
                    false,
                    List.of(
                            // Высокогорья — основной рельеф для травянистых нагорий со скалами
                            new Placement(BiomeEnums.Layer.HIGHLANDS, 5f, 18f, 180f, 380f, 0.85f),
                            // Холмы — открытые ветреные предгорья с высокой травой
                            new Placement(BiomeEnums.Layer.HILLS, 6f, 19f, 170f, 360f, 0.75f),
                            // Старые горы — сглаженные травянистые хребты
                            new Placement(BiomeEnums.Layer.OLD_MOUNTAINS, 4f, 17f, 190f, 390f, 0.6f)
                    )
            ) */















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