package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.Erhiotech;
import cn.erhio.erhiotech.common.item.FlintAxeItem;
import cn.erhio.erhiotech.common.item.FlintKnifeItem;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

import java.util.function.BiFunction;

import static cn.erhio.erhiotech.common.register.EtRegistrate.REGISTRATE;

/**
 * @author Erhai_lake
 */
public final class EtItems {
    /**
     * 圆石碎块
     */
    public static final ItemEntry<Item> COBBLESTONE_PIECE = REGISTRATE.item("cobblestone_piece", Item::new).register();

    /**
     * 安山岩碎块
     */
    public static final ItemEntry<Item> ANDESITE_PIECE = REGISTRATE.item("andesite_piece", Item::new).register();

    /**
     * 玄武岩碎块
     */
    public static final ItemEntry<Item> BASALT_PIECE = REGISTRATE.item("basalt_piece", Item::new).register();

    /**
     * 闪长岩碎块
     */
    public static final ItemEntry<Item> DIORITE_PIECE = REGISTRATE.item("diorite_piece", Item::new).register();

    /**
     * 花岗岩碎块
     */
    public static final ItemEntry<Item> GRANITE_PIECE = REGISTRATE.item("granite_piece", Item::new).register();

    /**
     * 深板岩碎块
     */
    public static final ItemEntry<Item> DEEPSLATE_PIECE = REGISTRATE.item("deepslate_piece", Item::new).register();

    /**
     * 植物纤维
     */
    public static final ItemEntry<Item> PLANT_FIBER = REGISTRATE.item("plant_fiber", Item::new).register();

    /**
     * 草绳
     */
    public static final ItemEntry<Item> GRASS_ROPE = REGISTRATE.item("grass_rope", Item::new).register();

    /**
     * 燧石石片
     */
    public static final ItemEntry<Item> FLINT_FLAKE = REGISTRATE.item("flint_flake", Item::new).register();

    /**
     * 燧石碎屑
     */
    public static final ItemEntry<Item> FLINT_CHIPS = REGISTRATE.item("flint_chips", Item::new).register();

    /**
     * 燧石小刀
     */
    public static final ItemEntry<FlintKnifeItem> FLINT_KNIFE = flintTool("flint_knife", FlintKnifeItem::new, 24, 2F, -1.8F);

    /**
     * 燧石斧
     */
    public static final ItemEntry<FlintAxeItem> FLINT_AXE = flintTool("flint_axe", FlintAxeItem::new, 28, 5F, -3.2F);

    /**
     * 燧石镐
     */
    public static final ItemEntry<PickaxeItem> FLINT_PICKAXE = flintTool("flint_pickaxe", PickaxeItem::new, 26, 1F, -2.8F);

    /**
     * 燧石铲
     */
    public static final ItemEntry<ShovelItem> FLINT_SHOVEL = flintTool("flint_shovel", ShovelItem::new, 30, 1.5F, -3F);

    /**
     * 钻木取火器
     */
    public static final ItemEntry<FlintAndSteelItem> FIRE_DRILL = REGISTRATE
            .item("fire_drill", FlintAndSteelItem::new)
            .properties(properties -> properties.durability(8))
            .register();

    /**
     * 生羊肉片
     */
    public static final ItemEntry<Item> MUTTON_SLICE = registerSlice("mutton_slice", Foods.MUTTON);

    /**
     * 烤羊肉片
     */
    public static final ItemEntry<Item> COOKED_MUTTON_SLICE = registerSlice("cooked_mutton_slice", Foods.COOKED_MUTTON);

    /**
     * 生牛肉片
     */
    public static final ItemEntry<Item> BEEF_SLICE = registerSlice("beef_slice", Foods.BEEF);

    /**
     * 烤牛肉片
     */
    public static final ItemEntry<Item> COOKED_BEEF_SLICE = registerSlice("cooked_beef_slice", Foods.COOKED_BEEF);

    /**
     * 生猪肉片
     */
    public static final ItemEntry<Item> PORKCHOP_SLICE = registerSlice("porkchop_slice", Foods.PORKCHOP);

    /**
     * 烤猪肉片
     */
    public static final ItemEntry<Item> COOKED_PORKCHOP_SLICE = registerSlice("cooked_porkchop_slice", Foods.COOKED_PORKCHOP);

    /**
     * 生鸡肉片
     */
    public static final ItemEntry<Item> CHICKEN_SLICE = registerSlice("chicken_slice", Foods.CHICKEN);

    /**
     * 烤鸡肉片
     */
    public static final ItemEntry<Item> COOKED_CHICKEN_SLICE = registerSlice("cooked_chicken_slice", Foods.COOKED_CHICKEN);

    /**
     * 生兔肉片
     */
    public static final ItemEntry<Item> RABBIT_SLICE = registerSlice("rabbit_slice", Foods.RABBIT);

    /**
     * 烤兔肉片
     */
    public static final ItemEntry<Item> COOKED_RABBIT_SLICE = registerSlice("cooked_rabbit_slice", Foods.COOKED_RABBIT);

    /**
     * 注册肉片, 沿用对应原版食物的食用效果
     * @param path 物品路径
     * @param meat 整块肉的食物属性
     * @return 肉片注册项
     */
    private static ItemEntry<Item> registerSlice(String path, FoodProperties meat) {
        // 饥饿值只接受整数, 向下取整以免切片额外产生食物收益.
        FoodProperties slice = new FoodProperties(meat.nutrition() / 2, meat.saturation() / 2,
                meat.canAlwaysEat(), meat.eatSeconds() / 2, meat.usingConvertsTo(), meat.effects());
        return REGISTRATE.item(path, Item::new)
                .properties(properties -> properties.food(slice))
                .register();
    }

    /**
     * 注册燧石工具, 共享采集限制和修复材料
     * @param path 物品路径
     * @param factory 工具构造函数
     * @param durability 耐久值
     * @param damage 攻击伤害
     * @param speed 攻击速度修正
     * @param <T> 工具类型
     * @return 工具注册项
     */
    private static <T extends DiggerItem> ItemEntry<T> flintTool(String path, BiFunction<Tier, Item.Properties, T> factory,
                                                               int durability, float damage, float speed) {
        Tier tier = new SimpleTier(TagKey.create(Registries.BLOCK, Erhiotech.id("incorrect_for_flint_tool")),
                durability, 2.5F, 0, 5, () -> Ingredient.of(FLINT_FLAKE));
        return REGISTRATE.item(path, properties -> factory.apply(tier, properties))
                .properties(properties -> properties.attributes(DiggerItem.createAttributes(tier, damage, speed)))
                .register();
    }

    /**
     * 触发类初始化, 提交静态物品注册项
     */
    static void register() {
    }

    /**
     * 私有构造函数
     */
    private EtItems() {
    }
}
