# 工具与零件注册

[发展流程与配方](ErhioTech-Progression-Design.md) · [注册入口](../src/main/java/cn/erhio/erhiotech/api/register/EtRegistrate.java)

## 选择入口

用 `EtApis.REGISTRATE` 注册。普通工具头在 `EtToolHeads` 声明，成品在 `EtTools` 声明。以石镐为例，下面两段对应已有注册项。

```java
STONE_PICKAXE_HEAD = EtApis.REGISTRATE.toolHead("stone_pickaxe_head", ToolType.PICKAXE)
		.color(STONE_COLOR)
		.lang("Stone Pickaxe Head")
		.register();

STONE_PICKAXE = EtApis.REGISTRATE.pickaxe("stone_pickaxe", EtToolTiers.STONE_PICKAXE)
		.color(EtToolHeads.STONE_COLOR)
		.lang("Stone Pickaxe")
		.register();
```

| 方法                                | 参数                                 | 说明                                                                  |
| ----------------------------------- | ------------------------------------ | --------------------------------------------------------------------- |
| `toolHead`                          | 注册名、`ToolType`                   | 零件使用主标签页，加入 `erhiotech:tool_heads` 和对应类型的子标签      |
| `axe`                               | 注册名、等级、可选工厂               | 可传入支持合成余物的斧类。允许劈板的斧还需加入 `erhiotech:plank_axes` |
| `pickaxe`、`shovel`、`hoe`、`sword` | 注册名、等级                         | 使用对应原版工具类和物品标签                                          |
| `hammer`                            | 注册名、耐久                         | 注册带耐久的锤。新增锤的打制行为需在服务端和界面同步接入              |
| `digger`                            | 注册名、类型、等级、工厂、伤害、攻速 | 自定义采掘类工具的属性                                                |

## 着色与模型

- `textures/item/tool/color/<类型>/head.png` 与 `handle.png` 保持同一画布坐标。成品的第 0 层是柄，第 1 层是头，单独展示的零件只使用头部贴图。
- `.color(0x989892)` 指定头部颜色。成品可用 `.handleColor(...)` 单独设置柄色，省略时保留原图颜色。
- 接入 Material-Core 时可把固定色换成下方调用。材料在渲染时读取，须保证该材料已在材料事件中注册。

```java
.material(() -> {
	return EtMaterials.TIN;
})
```

- `.builder()` 返回 Registrate 原生物品构建器，可继续追加属性、标签等配置。中文名在 `Chinese.addItem` 维护。
- 新工具类型需要在 `ToolType` 指定标签和单件图标的缩放、偏移。石器的打制轮廓、用料、工具头与成品在 `KnappingPattern` 关联，装配配方、手记与 JEI 共用该定义。
- 修改注册、模型、标签或配方后运行 DataGen，再检查生成资源。
