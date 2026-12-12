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
            ),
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
                    "lush_desert", "desert",
                    BiomeEnums.Surface.DUNES,
                    BiomeEnums.RiverBlend.FLOODPLAIN,
                    false,
                    List.of(
                            // Пустынные равнины — основная территория биома
                            new Placement(BiomeEnums.Layer.PLAINS, 20f, 32f, 50f, 180f, 0.8f),

                            // Песчаные массивы — участки с дюнами и редкой растительностью
                            new Placement(BiomeEnums.Layer.DUNE_SEA, 21f, 33f, 40f, 150f, 0.7f),

                            // Низины — более влажные участки с пустынными деревьями
                            new Placement(BiomeEnums.Layer.LOWLANDS, 19f, 30f, 100f, 220f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "rocky_rainforest", "jungle",
                    BiomeEnums.Surface.ROCKY,
                    BiomeEnums.RiverBlend.TALL_BANKED,
                    false,
                    List.of(
                            // Холмы — основной рельеф скалистого тропического леса
                            new Placement(BiomeEnums.Layer.HILLS, 20f, 30f, 300f, 500f, 0.8f),

                            // Высокогорья — скалистые возвышенности с тропической растительностью
                            new Placement(BiomeEnums.Layer.HIGHLANDS, 19f, 28f, 280f, 480f, 0.7f),

                            // Горы — крутые склоны и скалистые обрывы
                            new Placement(BiomeEnums.Layer.MOUNTAINS, 18f, 27f, 300f, 500f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "redwood_forest", "forest",
                    BiomeEnums.Surface.NORMAL,
                    BiomeEnums.RiverBlend.BANKED,
                    false,
                    List.of(
                            // Равнины — обширные участки секвойевого леса
                            new Placement(BiomeEnums.Layer.PLAINS, 10f, 24f, 120f, 320f, 0.8f),

                            // Холмы — естественные возвышенности с густыми секвойями
                            new Placement(BiomeEnums.Layer.HILLS, 10f, 23f, 140f, 340f, 0.9f),

                            // Холмистые территории — переходные лесные массивы
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 9f, 22f, 130f, 330f, 0.6f)
                    )
            ),
            new BiomeDef(
                    "marsh", "swamp",
                    BiomeEnums.Surface.LOWLANDS, // влажные низменные участки с тростником, камышом и высокой травой
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие заболоченные берега и поймы у воды
                    false,
                    List.of(
                            // Низины — основные влажные болотистые участки и водоёмы
                            new Placement(BiomeEnums.Layer.LOWLANDS, 10f, 24f, 120f, 340f, 0.75f),
                            // Приливные отмели и солончаки — переходы у кромки воды и сырые участки
                            new Placement(BiomeEnums.Layer.TIDAL_FLATS, 8f, 20f, 100f, 280f, 0.45f)
                    )
            ),
            new BiomeDef(
                    "maple_woods", "forest",
                    BiomeEnums.Surface.NORMAL, // умеренный лесной грунт с листвой, папоротниками и кучами красной листвы
                    BiomeEnums.RiverBlend.BANKED, // чёткие лесные берега у рек
                    false,
                    List.of(
                            // Холмы и катящиеся холмы — основной рельеф кленового леса
                            new Placement(BiomeEnums.Layer.HILLS, 4f, 18f, 90f, 260f, 0.7f),
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 20f, 100f, 280f, 0.55f)
                    )
            ),
            new BiomeDef(
                    "lush_savanna", "savanna",
                    BiomeEnums.Surface.NORMAL, // травянистые участки с высокой травой, порослью и кустами роз
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие берега рек в открытой саванне
                    false,
                    List.of(
                            // Равнины и плато — просторные травяные массивы саванны
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.75f),
                            new Placement(BiomeEnums.Layer.PLATEAU, 16f, 32f, 160f, 380f, 0.45f)
                    )
            ),
            new BiomeDef(
                    "mediterranean_forest", "forest",
                    BiomeEnums.Surface.ROCKY, // каменистые участки с кальцитовыми дисками, кустарниками и средиземноморскими деревьями
                    BiomeEnums.RiverBlend.BANKED, // умеренные берега с каменистыми переходами
                    false,
                    List.of(
                            // Холмы и нагорья — тёплые средиземноморские склоны
                            new Placement(BiomeEnums.Layer.HILLS, 6f, 22f, 100f, 280f, 0.7f),
                            new Placement(BiomeEnums.Layer.HIGHLANDS, 14f, 28f, 150f, 360f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "moor", "swamp",
                    BiomeEnums.Surface.LOWLANDS, // сырые вересково-болотные участки с кустарниками, цветами и высокой травой
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие влажные берега и отмели
                    false,
                    List.of(
                            // Низины и холмы — болотистые пустоши и возвышенности с козами
                            new Placement(BiomeEnums.Layer.LOWLANDS, 10f, 24f, 110f, 320f, 0.7f),
                            new Placement(BiomeEnums.Layer.HILLS, 6f, 20f, 100f, 280f, 0.45f)
                    )
            ),
            new BiomeDef(
                    "muskeg", "forest",
                    BiomeEnums.Surface.ICE_SHEET_EDGE,
                    BiomeEnums.RiverBlend.FLOODPLAIN,
                    false,
                    List.of(
                            // Низины и грязевые отмели — холодное заболоченное редколесье
                            new Placement(BiomeEnums.Layer.HILLS, 2f, -5f, 100f, 300f, 0.7f),
                            new Placement(BiomeEnums.Layer.ICE_SHEET, 6f, -18f, 90f, 260f, 0.55f)
                    )
            ),
            new BiomeDef(
                    "mystic_grove", "forest",
                    BiomeEnums.Surface.NORMAL, // сказочный лес с гортензиями, клевером, сиренью и гигантскими грибами
                    BiomeEnums.RiverBlend.FLOODPLAIN, // мягкие берега у лесных ручьёв и водоёмов
                    false,
                    List.of(
                            // Холмы и равнины — уютные лесные поляны и склоны
                            new Placement(BiomeEnums.Layer.HILLS, 5f, 20f, 100f, 280f, 0.65f),
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "old_growth_dead_forest", "forest",
                    BiomeEnums.Surface.ROCKY, // сухой каменистый лес с мёртвыми деревьями, сухостоем и редкой травой
                    BiomeEnums.RiverBlend.BANKED, // чёткие берега без пышной растительности
                    false,
                    List.of(
                            // Холмы и нагорья — прохладные каменистые лесные массивы
                            new Placement(BiomeEnums.Layer.HILLS, 5f, 22f, 100f, 280f, 0.65f),
                            new Placement(BiomeEnums.Layer.HIGHLANDS, 14f, 28f, 150f, 360f, 0.45f)
                    )
            ),
            new BiomeDef(
                    "old_growth_woodland", "forest",
                    BiomeEnums.Surface.NORMAL, // густое лесное редколесье с упавшими брёвнами, кустами роз и высокой травой
                    BiomeEnums.RiverBlend.BANKED, // естественные лесные берега у рек
                    false,
                    List.of(
                            // Катящиеся холмы и равнины — просторные лесные массивы
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 20f, 100f, 280f, 0.7f),
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "ominous_woods", "forest",
                    BiomeEnums.Surface.NORMAL, // мрачный лес с мёртвой травой, грибами и иллюзионерами
                    BiomeEnums.RiverBlend.BANKED, // крутые или тенистые берега в тёмном лесу
                    false,
                    List.of(
                            // Холмы и катящиеся холмы — неровный рельеф мрачного леса
                            new Placement(BiomeEnums.Layer.HILLS, 5f, 20f, 100f, 280f, 0.7f),
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 6f, 22f, 110f, 300f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "orchard", "forest",
                    BiomeEnums.Surface.NORMAL, // плодовый сад с клевером, кустами роз, цветами и травой
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие берега у садовых водоёмов
                    false,
                    List.of(
                            // Равнины и катящиеся холмы — ровные и слегка холмистые участки под сады
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.75f),
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 18f, 95f, 260f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "origin_valley", "plains",
                    BiomeEnums.Surface.NORMAL, // долинные луга с деревьями и цветами origin_valley и гравийными обрывами
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие берега в долине
                    false,
                    List.of(
                            // Равнины и низины — открытая долина с мягким рельефом
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.75f),
                            new Placement(BiomeEnums.Layer.LOWLANDS, 8f, 20f, 100f, 280f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "overgrown_greens", "plains",
                    BiomeEnums.Surface.NORMAL, // густая трава, высокая трава, клевер и гигантский клевер при высокой влажности
                    BiomeEnums.RiverBlend.FLOODPLAIN, // плавные зелёные берега без резких обрывов
                    false,
                    List.of(
                            // Равнины и катящиеся холмы — заросшие травой и клевером просторы
                            new Placement(BiomeEnums.Layer.PLAINS, 7f, 24f, 110f, 320f, 0.75f),
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 20f, 100f, 280f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "pasture", "plains",
                    BiomeEnums.Surface.NORMAL, // пастбища с ячменём, травой и спавном скота, лошадей и ослов
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие берега для водопоя скота
                    false,
                    List.of(
                            // Равнины и катящиеся холмы — открытые пастбищные угодья
                            new Placement(BiomeEnums.Layer.PLAINS, 7f, 24f, 110f, 320f, 0.8f),
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 18f, 95f, 260f, 0.45f)
                    )
            ),
            new BiomeDef(
                    "prairie", "plains",
                    BiomeEnums.Surface.NORMAL, // открытые прерии с золотарником, высокой травой, пнями и лошадьми
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие берега рек в прериях
                    false,
                    List.of(
                            // Равнины и катящиеся холмы — широкие просторы прерий
                            new Placement(BiomeEnums.Layer.PLAINS, 7f, 24f, 110f, 320f, 0.75f),
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 18f, 95f, 260f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "pumpkin_patch", "forest",
                    BiomeEnums.Surface.NORMAL, // осенние заросли с тыквами, гигантскими тыквами, поганкам и оранжевой листвой
                    BiomeEnums.RiverBlend.FLOODPLAIN, // плавные берега у небольших водоёмов и тростника
                    false,
                    List.of(
                            // Катящиеся холмы и равнины — мягкий рельеф под тыквенные поля и рощи
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 20f, 100f, 280f, 0.65f),
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.55f)
                    )
            ),
            new BiomeDef(
                    "rainforest", "jungle",
                    BiomeEnums.Surface.NORMAL, // влажный тропический лес с папоротниками, лианами-дриплефами, кувшинками и попугаями
                    BiomeEnums.RiverBlend.FLOODPLAIN, // влажные берега и протоки в тропическом лесу
                    false,
                    List.of(
                            // Холмы и низины — густой рельеф дождевого леса с высокой влажностью
                            new Placement(BiomeEnums.Layer.HILLS, 6f, 22f, 100f, 280f, 0.7f),
                            new Placement(BiomeEnums.Layer.LOWLANDS, 9f, 22f, 110f, 300f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "rocky_shrubland", "plains",
                    BiomeEnums.Surface.ROCKY, // каменистые заросли кустарников с редкой травой и спавном лам
                    BiomeEnums.RiverBlend.BANKED, // чёткие берега на фоне каменистого рельефа
                    false,
                    List.of(
                            // Холмы и равнины — сухие каменистые участки с кустарниками
                            new Placement(BiomeEnums.Layer.HILLS, 5f, 20f, 100f, 280f, 0.65f),
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "scrubland", "savanna",
                    BiomeEnums.Surface.ROCKY, // жаркие кустарниковые заросли с термитниками, сухой травой и броненосцами
                    BiomeEnums.RiverBlend.BANKED, // берега в засушливом кустарниковом биоме
                    false,
                    List.of(
                            // Равнины и холмы — жаркие открытые пространства с кустарником
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.7f),
                            new Placement(BiomeEnums.Layer.HILLS, 5f, 20f, 100f, 280f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "seasonal_forest", "forest",
                    BiomeEnums.Surface.NORMAL, // сезонный лес с опавшей красной, оранжевой и жёлтой листвой и грибами
                    BiomeEnums.RiverBlend.BANKED, // лесные берега у рек
                    false,
                    List.of(
                            // Катящиеся холмы и холмы — умеренный рельеф сезонного леса
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 20f, 100f, 280f, 0.7f),
                            new Placement(BiomeEnums.Layer.HILLS, 5f, 20f, 100f, 280f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "shrubland", "plains",
                    BiomeEnums.Surface.NORMAL, // заросли кустарников, сирени, камыша и травы при низкой влажности
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие берега у водоёмов и зарослей камыша
                    false,
                    List.of(
                            // Равнины и катящиеся холмы — кустарниковые равнины и невысокие холмы
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.7f),
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 18f, 95f, 260f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "snowblossom_grove", "forest",
                    BiomeEnums.Surface.NORMAL, // морозная цветущая роща с лесным валуном, цветами, кроликами и лисами
                    BiomeEnums.RiverBlend.BANKED, // берега в холодной роще
                    false,
                    List.of(
                            // Холмы и равнины — холодные склоны и поляны цветущей рощи
                            new Placement(BiomeEnums.Layer.HILLS, -5f, -8f, 100f, 280f, 0.65f),
                            new Placement(BiomeEnums.Layer.PLAINS, -6f, -2f, 110f, 300f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "snowy_coniferous_forest", "forest",
                    BiomeEnums.Surface.NORMAL, // снежный хвойный лес с папоротниками, ягодами, цветами и северной фауной
                    BiomeEnums.RiverBlend.BANKED, // берега в хвойном лесу
                    false,
                    List.of(
                            // Холмы и нагорья — холодные хвойные склоны и возвышенности
                            new Placement(BiomeEnums.Layer.HILLS, 2f, -6f, 100f, 280f, 0.7f),
                            new Placement(BiomeEnums.Layer.HIGHLANDS, -15f, 0f, 150f, 360f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "snowy_fir_clearing", "forest",
                    BiomeEnums.Surface.NORMAL, // снежная пихтовая поляна с упавшими брёвнами пихты, папоротниками и ягодами
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие берега на лесной поляне
                    false,
                    List.of(
                            // Равнины и катящиеся холмы — открытые лесные поляны и невысокие склоны
                            new Placement(BiomeEnums.Layer.PLAINS, -6f, 0f, 110f, 300f, 0.7f),
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, -18f, 95f, 260f, 0.5f)
                    )
            ),new BiomeDef(
                    "spider_nest", "forest",
                    BiomeEnums.Surface.NORMAL, // лесисто-луговые участки, опутанные паутиной, коконами и яйцами пауков
                    BiomeEnums.RiverBlend.BANKED, // берега у рек и ручьёв с паутиной и пещерными пауками
                    false,
                    List.of(
                            // Холмы и катящиеся холмы — неровные участки логова пауков
                            new Placement(BiomeEnums.Layer.HILLS, 5f, 20f, 100f, 280f, 0.65f),
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 18f, 95f, 260f, 0.45f)
                    )
            ),
            new BiomeDef(
                    "tropics", "jungle",
                    BiomeEnums.Surface.NORMAL, // тропические берега и заросли с бамбуком, гортензиями, цветами и морской фауной
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие влажные берега и прибрежные отмели
                    false,
                    List.of(
                            // Равнины и низины — тёплые влажные тропические участки у воды
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.7f),
                            new Placement(BiomeEnums.Layer.LOWLANDS, 9f, 22f, 110f, 300f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "tundra", "plains",
                    BiomeEnums.Surface.PATTERNED_GROUND, // тундровый грунт с морозной сортировкой, разбросанными камнями и кустарником
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие берега у тундровых водоёмов
                    false,
                    List.of(
                            // Равнины и каменистые плато — холодные открытые пространства тундры
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.7f),
                            new Placement(BiomeEnums.Layer.ROCKY_PLATEAU, 14f, 28f, 140f, 340f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "volcanic_plains", "volcanic",
                    BiomeEnums.Surface.VOLCANIC_SOIL, // вулканические равнины с чёрным песком, мхом, лавовыми источниками и травой
                    BiomeEnums.RiverBlend.BANKED, // чёткие берега на вулканическом грунте
                    false,
                    List.of(
                            // Равнины и плато — широкие вулканические поля и возвышенные участки
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.7f),
                            new Placement(BiomeEnums.Layer.PLATEAU, 16f, 32f, 160f, 380f, 0.45f)
                    )
            ),
            new BiomeDef(
                    "volcano", "volcanic",
                    BiomeEnums.Surface.SHIELD_VOLCANO_ACTIVE, // активный вулкан с лавовыми озёрами, магмой, базальтом и пеплом
                    BiomeEnums.RiverBlend.TALL_CANYON, // крутые склоны и расщелины вокруг вулкана
                    false,
                    List.of(
                            // Активный щитовой вулкан и вулканические горы — основной рельеф конуса
                            new Placement(BiomeEnums.Layer.ACTIVE_SHIELD_VOLCANO, 24f, 48f, 180f, 420f, 0.75f),
                            new Placement(BiomeEnums.Layer.VOLCANIC_MOUNTAINS, 20f, 42f, 160f, 400f, 0.55f)
                    )
            ),
            new BiomeDef(
                    "wasteland", "wasteland",
                    BiomeEnums.Surface.ROCKY, // выжженные пустоши с мицелиевыми частицами, редкой травой и кадаврами
                    BiomeEnums.RiverBlend.BANKED, // сухие обрывистые берега в пустоши
                    false,
                    List.of(
                            // Равнины и холмы — открытые участки пустоши и неровные возвышенности
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.7f),
                            new Placement(BiomeEnums.Layer.HILLS, 5f, 20f, 100f, 280f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "wasteland_steppe", "wasteland",
                    BiomeEnums.Surface.ROCKY, // сухая степь с мёртвой и пустынной травой на фоне пустошей
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие переходы в степной части
                    false,
                    List.of(
                            // Равнины — сухие степные просторы
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.75f),
                            new Placement(BiomeEnums.Layer.LOWLANDS, 7f, 18f, 95f, 260f, 0.4f)
                    )
            ),
            new BiomeDef(
                    "wetland", "swamp",
                    BiomeEnums.Surface.LOWLANDS, // заболоченные низины с грязью, камышом, кувшинками, тростником и лягушками
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие водно-болотные берега и поймы
                    false,
                    List.of(
                            // Низины и приливные отмели — влажные водно-болотные угодья
                            new Placement(BiomeEnums.Layer.LOWLANDS, 10f, 24f, 110f, 320f, 0.75f),
                            new Placement(BiomeEnums.Layer.TIDAL_FLATS, 8f, 20f, 100f, 280f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "wintry_origin_valley", "plains",
                    BiomeEnums.Surface.NORMAL, // морозная долина с деревьями и цветами origin_valley и гравийными обрывами
                    BiomeEnums.RiverBlend.FLOODPLAIN, // пологие берега в зимней долине
                    false,
                    List.of(
                            // Равнины и низины — холодная долина с мягким рельефом
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.75f),
                            new Placement(BiomeEnums.Layer.LOWLANDS, 8f, 20f, 100f, 280f, 0.5f)
                    )
            ),
            new BiomeDef(
                    "woodland", "forest",
                    BiomeEnums.Surface.NORMAL, // лесистые участки с упавшими брёвнами, кустами роз, цветами и травой
                    BiomeEnums.RiverBlend.BANKED, // естественные берега у рек в лесу
                    false,
                    List.of(
                            // Катящиеся холмы и равнины — умеренный лесной рельеф
                            new Placement(BiomeEnums.Layer.ROLLING_HILLS, 5f, 20f, 100f, 280f, 0.7f),
                            new Placement(BiomeEnums.Layer.PLAINS, 6f, 22f, 110f, 300f, 0.5f)
                    )
            )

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