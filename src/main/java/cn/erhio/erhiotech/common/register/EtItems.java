package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.Erhiotech;
import cn.erhio.erhiotech.common.item.FlintAxeItem;
import cn.erhio.erhiotech.common.item.FlintKnifeItem;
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
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * @author Erhai_lake
 */
public final class EtItems {
    /**
     * 物品注册器
     */
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Erhiotech.MODID);

    /**
     * 植物纤维
     */
    public static final DeferredItem<Item> PLANT_FIBER = ITEMS.registerSimpleItem("plant_fiber");

    /**
     * 草绳
     */
    public static final DeferredItem<Item> GRASS_ROPE = ITEMS.registerSimpleItem("grass_rope");

    /**
     * 燧石石片
     */
    public static final DeferredItem<Item> FLINT_FLAKE = ITEMS.registerSimpleItem("flint_flake");

    /**
     * 燧石碎屑
     */
    public static final DeferredItem<Item> FLINT_CHIPS = ITEMS.registerSimpleItem("flint_chips");

    /**
     * 燧石小刀
     */
    public static final DeferredItem<FlintKnifeItem> FLINT_KNIFE = ITEMS.register("flint_knife", () -> {
        Tier tier = flintTier(24);
        return new FlintKnifeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, 2F, -1.8F)));
    });

    /**
     * 燧石斧
     */
    public static final DeferredItem<FlintAxeItem> FLINT_AXE = ITEMS.register("flint_axe", () -> {
        Tier tier = flintTier(28);
        return new FlintAxeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, 5F, -3.2F)));
    });

    /**
     * 燧石镐
     */
    public static final DeferredItem<PickaxeItem> FLINT_PICKAXE = ITEMS.register("flint_pickaxe", () -> {
        Tier tier = flintTier(26);
        return new PickaxeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, 1F, -2.8F)));
    });

    /**
     * 燧石铲
     */
    public static final DeferredItem<ShovelItem> FLINT_SHOVEL = ITEMS.register("flint_shovel", () -> {
        Tier tier = flintTier(30);
        return new ShovelItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, 1.5F, -3F)));
    });

    /**
     * 钻木取火器
     */
    public static final DeferredItem<FlintAndSteelItem> FIRE_DRILL = ITEMS.register("fire_drill",
            () -> new FlintAndSteelItem(new Item.Properties().durability(8))
    );

    /**
     * 生羊肉片
     */
    public static final DeferredItem<Item> MUTTON_SLICE = registerSlice("mutton_slice", Foods.MUTTON);

    /**
     * 烤羊肉片
     */
    public static final DeferredItem<Item> COOKED_MUTTON_SLICE = registerSlice("cooked_mutton_slice", Foods.COOKED_MUTTON);

    /**
     * 生牛肉片
     */
    public static final DeferredItem<Item> BEEF_SLICE = registerSlice("beef_slice", Foods.BEEF);

    /**
     * 烤牛肉片
     */
    public static final DeferredItem<Item> COOKED_BEEF_SLICE = registerSlice("cooked_beef_slice", Foods.COOKED_BEEF);

    /**
     * 生猪肉片
     */
    public static final DeferredItem<Item> PORKCHOP_SLICE = registerSlice("porkchop_slice", Foods.PORKCHOP);

    /**
     * 烤猪肉片
     */
    public static final DeferredItem<Item> COOKED_PORKCHOP_SLICE = registerSlice("cooked_porkchop_slice", Foods.COOKED_PORKCHOP);

    /**
     * 生鸡肉片
     */
    public static final DeferredItem<Item> CHICKEN_SLICE = registerSlice("chicken_slice", Foods.CHICKEN);

    /**
     * 烤鸡肉片
     */
    public static final DeferredItem<Item> COOKED_CHICKEN_SLICE = registerSlice("cooked_chicken_slice", Foods.COOKED_CHICKEN);

    /**
     * 生兔肉片
     */
    public static final DeferredItem<Item> RABBIT_SLICE = registerSlice("rabbit_slice", Foods.RABBIT);

    /**
     * 烤兔肉片
     */
    public static final DeferredItem<Item> COOKED_RABBIT_SLICE = registerSlice("cooked_rabbit_slice", Foods.COOKED_RABBIT);

    /**
     * 注册肉片, 沿用对应原版食物的食用效果
     * @param path 物品路径
     * @param meat 整块肉的食物属性
     * @return 肉片注册项
     */
    private static DeferredItem<Item> registerSlice(String path, FoodProperties meat) {
        // 饥饿值只接受整数, 向下取整以免切片额外产生食物收益.
        FoodProperties slice = new FoodProperties(meat.nutrition() / 2, meat.saturation() / 2,
                meat.canAlwaysEat(), meat.eatSeconds() / 2, meat.usingConvertsTo(), meat.effects());
        return ITEMS.registerSimpleItem(path, new Item.Properties().food(slice));
    }

    /**
     * 创建燧石工具等级
     * @param durability 耐久值
     * @return 燧石工具等级
     */
    private static Tier flintTier(int durability) {
        return new SimpleTier(TagKey.create(Registries.BLOCK, Erhiotech.id("incorrect_for_flint_tool")), durability, 2.5F, 0, 5, () -> Ingredient.of(FLINT_FLAKE.get()));
    }

    /**
     * 私有构造函数
     */
    private EtItems() {
    }
}
