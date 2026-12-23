package cn.erhio.erhiotech.client.journal;

import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.api.EtTranKeys;
import cn.erhio.erhiotech.client.knapping.KnappingGrid;
import cn.erhio.erhiotech.common.gameplay.EngineeringJournal;
import cn.erhio.erhiotech.common.recipe.knapping.KnappingRecipe;
import cn.erhio.erhiotech.common.register.EtKeyMapping;
import com.ibm.icu.text.BreakIterator;
import com.lowdragmc.lowdraglib2.gui.holder.ModularUIScreen;
import com.lowdragmc.lowdraglib2.gui.texture.ColorRectTexture;
import com.lowdragmc.lowdraglib2.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib2.gui.texture.ItemStackTexture;
import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import com.lowdragmc.lowdraglib2.gui.ui.UI;
import com.lowdragmc.lowdraglib2.gui.ui.UIElement;
import com.lowdragmc.lowdraglib2.gui.ui.elements.ItemSlot;
import com.lowdragmc.lowdraglib2.gui.ui.elements.TextElement;
import com.lowdragmc.lowdraglib2.gui.ui.event.HoverTooltips;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvent;
import com.lowdragmc.lowdraglib2.gui.ui.event.UIEvents;
import com.lowdragmc.lowdraglib2.gui.ui.rendering.GUIContext;
import com.lowdragmc.lowdraglib2.math.Size;
import dev.vfyjxf.taffy.style.TaffyPosition;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import org.lwjgl.glfw.GLFW;

import java.util.*;

/**
 * @author Erhai_lake
 */
public class JournalScreen extends ModularUIScreen {
	/**
	 * 当前界面宽度下已排版的正文
	 */
	private final Map<String, List<String>> paragraphs = new HashMap();

	/**
	 * 本地阅读位置
	 */
	private static final String BOOKMARK = EtApis.loadResource("journal_bookmark").toString();

	/**
	 * 本地正文滚动位置
	 */
	private static final String OFFSET = EtApis.loadResource("journal_scroll").toString();

	/**
	 * 章节列表
	 */
	private static final EngineeringJournal.Entry[] ENTRIES = EngineeringJournal.Entry.values();

	/**
	 * 界面元素树根
	 */
	private final UIElement root;

	/**
	 * 正文内容容器
	 */
	private UIElement content;

	/**
	 * 正文滚动条
	 */
	private UIElement scrollbar;

	/**
	 * 手记左边界
	 */
	private int left;

	/**
	 * 手记右边界
	 */
	private int right;

	/**
	 * 正文左边界
	 */
	private int column;

	/**
	 * 正文上边界
	 */
	private int top;

	/**
	 * 正文下边界
	 */
	private int bottom;

	/**
	 * 当前页码, 零为序章
	 */
	private int page;

	/**
	 * 正文滚动距离
	 */
	private int scroll;

	/**
	 * 正文最大滚动距离
	 */
	private int maxScroll;

	/**
	 * 当前页所有配方格共用的轮换起点
	 */
	private long recipeStartMillis;

	/**
	 * 打开工程手记
	 */
	public JournalScreen() {
		this(new UIElement());
	}

	/**
	 * 用指定的根元素创建界面
	 *
	 * @param root 界面元素树根
	 */
	private JournalScreen(UIElement root) {
		super(createModularUI(root), Component.translatable(EtTranKeys.JOURNAL_TITLE));
		this.root = root;
		this.root.addEventListener(UIEvents.MOUSE_WHEEL, this::onMouseWheel);
	}

	/**
	 * 创建铺满屏幕的手记界面
	 *
	 * @param root 界面元素树根
	 * @return 模块化界面
	 */
	private static ModularUI createModularUI(UIElement root) {
		return ModularUI.of(UI.of(root, JournalScreen::screenSize));
	}

	/**
	 * 让根元素铺满整个界面
	 *
	 * @param screen 界面尺寸
	 * @return 根元素尺寸
	 */
	private static Size screenSize(Size screen) {
		return Size.of(screen.getWidth(), screen.getHeight());
	}

	/**
	 * 根据界面缩放计算双栏布局
	 */
	@Override
	public void init() {
		paragraphs.clear();
		CompoundTag data = minecraft.player.getPersistentData();
		page = Math.clamp(data.getInt(BOOKMARK), 0, ENTRIES.length);
		scroll = Math.max(0, data.getInt(OFFSET));
		left = Math.max(6, (width - 490) / 2);
		right = width - left;
		column = left + 106;
		top = Math.max(6, (height - 298) / 2) + 32;
		bottom = height - top + 10;
		build();
		super.init();
	}

	/**
	 * 关闭时为本次游玩保留阅读位置
	 */
	@Override
	public void removed() {
		if (minecraft.player != null) {
			CompoundTag data = minecraft.player.getPersistentData();
			data.putInt(BOOKMARK, page);
			data.putInt(OFFSET, scroll);
		}
		super.removed();
	}

	/**
	 * 还原原版界面的背景绘制
	 *
	 * @param graphics    绘图上下文
	 * @param mouseX      鼠标横坐标
	 * @param mouseY      鼠标纵坐标
	 * @param partialTick 部分游戏刻
	 */
	@Override
	public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
		if (minecraft.level == null) {
			renderPanorama(graphics, partialTick);
		}
		renderBlurredBackground(partialTick);
		renderMenuBackground(graphics);
	}

	/**
	 * 阅读时暂停游戏
	 *
	 * @return 始终暂停
	 */
	@Override
	public boolean isPauseScreen() {
		return true;
	}

	/**
	 * 生成整页手记的元素树
	 */
	private void build() {
		recipeStartMillis = Util.getMillis();
		EngineeringJournal journal = EngineeringJournal.read(minecraft.player);
		String progress = Integer.bitCount(journal.getEntries()) + " / " + ENTRIES.length;
		root.clearAllChildren();
		content = null;
		scrollbar = null;
		UIElement paper = createPaper();
		root.addChildren(
				rect(left - 1, top - 33, right - left + 2, bottom - top + 56, 0xFF89704C),
				rect(left, top - 32, right - left, bottom - top + 54, 0xFF192C30),
				paper,
				rect(left, top - 2, right - left, 2, 0xFFC59951),
				createBook(),
				label(left + 29, top - 20, title, 0xFFFFD388),
				label(right - 32 - font.width(progress), top - 20, Component.literal(progress), 0xFFADDDD1),
				createClose()
		);
		createDirectory(journal);
		int contentBottom = createContent(paper, journal);
		maxScroll = Math.max(0, contentBottom + 4 - (bottom - top));
		scroll = Math.min(scroll, maxScroll);
		if (maxScroll > 0) {
			scrollbar = rect(right - 4, top, 3, 10, 0xFF976D38);
			root.addChild(scrollbar);
		}
		root.addChild(label(left + 9, bottom + 7, Component.translatable(EtTranKeys.JOURNAL_CONTROLS), 0xFFB9D4CA));
		applyScroll();
	}

	/**
	 * 生成裁掉溢出内容的正文纸面
	 *
	 * @return 纸面元素
	 */
	private UIElement createPaper() {
		UIElement paper = new UIElement();
		paper.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(column);
			layout.top(top);
			layout.width(right - column);
			layout.height(bottom - top);
		});
		paper.style((style) -> {
			style.background(new ColorRectTexture(0xFFF2E6C8));
			style.overflowVisible(false);
		});
		return paper;
	}

	/**
	 * 生成标题旁的手记图标
	 *
	 * @return 图标元素
	 */
	private UIElement createBook() {
		UIElement book = new UIElement();
		book.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(left + 7);
			layout.top(top - 25);
			layout.width(16);
			layout.height(16);
		});
		book.style((style) -> {
			style.background(new ItemStackTexture(Items.WRITABLE_BOOK.getDefaultInstance()));
		});
		book.setAllowHitTest(false);
		return book;
	}

	/**
	 * 生成关闭按钮
	 *
	 * @return 关闭按钮元素
	 */
	private UIElement createClose() {
		UIElement close = new UIElement();
		close.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(right - 24);
			layout.top(top - 32);
			layout.width(24);
			layout.height(32);
		});
		close.addChild(label(9, 12, Component.literal("x"), 0xFFFFFFFF));
		close.addEventListener(UIEvents.CLICK, (event) -> {
			if (event.button == 0) {
				onClose();
			}
		});
		return close;
	}

	/**
	 * 生成章节目录
	 *
	 * @param journal 当前手记
	 */
	private void createDirectory(EngineeringJournal journal) {
		int row = (bottom - top) / (ENTRIES.length + 1);
		int half = row / 2;
		for (int i = 0; i <= ENTRIES.length; i++) {
			int index = i;
			int y = top + i * row;
			boolean active = i == page;
			boolean marked = i == 0 || journal.has(ENTRIES[i - 1]);
			ChapterRow entry = new ChapterRow(active);
			entry.layout((layout) -> {
				layout.positionType(TaffyPosition.ABSOLUTE);
				layout.left(left);
				layout.top(y);
				layout.width(column - left);
				layout.height(row);
			});
			if (active) {
				entry.addChild(rect(0, 0, 2, row, 0xFFFFC66B));
			}
			entry.addChildren(
					rect(7, half - 2, 4, 4, marked ? 0xFFFFC66B : 0xFF637C7C),
					label(16, half - 4, Component.translatable(chapter(i) + ".title"), active ? 0xFFFFDC9C : 0xFFDAE8DE)
			);
			entry.addEventListener(UIEvents.CLICK, (event) -> {
				if (event.button == 0) {
					select(index);
				}
			});
			root.addChild(entry);
		}
	}

	/**
	 * 生成正文内容
	 *
	 * @param paper   正文纸面
	 * @param journal 当前手记
	 * @return 正文底部的纵向位置
	 */
	private int createContent(UIElement paper, EngineeringJournal journal) {
		content = new UIElement();
		content.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(0);
			layout.top(-scroll);
			layout.width(right - column);
		});
		paper.addChild(content);
		String key = chapter(page);
		int y = 11;
		content.addChild(label(12, y, Component.translatable(key + ".title"), 0xFF8B451F));
		y += 15;
		content.addChild(rect(12, y, right - column - 24, 1, 0xFFC3A777));
		y += 9;
		if (page == 0 || journal.has(ENTRIES[page - 1])) {
			y = paragraph(content, key + ".story", y, 0xFF423728);
		}
		if (page != 0) {
			y = paragraph(content, EtTranKeys.JOURNAL_GUIDE, y, 0xFF166057);
		}
		y = paragraph(content, key + ".guide", y, 0xFF302C25);
		if (page > 0) {
			if (ENTRIES[page - 1] == EngineeringJournal.Entry.KNAPPING) {
				y = outlines(content, y);
			}
			for (String name : recipes(ENTRIES[page - 1])) {
				y = recipe(content, name, y);
			}
		}
		return y;
	}

	/**
	 * 生成自动换行的段落文本
	 *
	 * @param parent 段落容器
	 * @param key    翻译键
	 * @param y      起始纵向位置
	 * @param color  字体颜色
	 * @return 下一段的纵向位置
	 */
	private int paragraph(UIElement parent, String key, int y, int color) {
		List<String> lines = paragraphs.computeIfAbsent(Component.translatable(key).getString(), this::wrap);
		int step = font.lineHeight + 3;
		parent.addChild(text(12, y, Component.literal(String.join("\n", lines)), color, right - column - 24, lines.size() * step - 3, 3));
		return y + lines.size() * step + 8;
	}

	/**
	 * 按实际字宽寻找断行位置, 保留原文中的空行
	 *
	 * @param text 已翻译的正文
	 * @return 排版后的各行
	 */
	private List<String> wrap(String text) {
		int available = right - column - 24;
		List<String> lines = new ArrayList();
		BreakIterator breaks = BreakIterator.getLineInstance(Locale.CHINESE);
		for (String part : text.split("\\R", -1)) {
			breaks.setText(part);
			int start = 0;
			while (start < part.length()) {
				String remaining = part.substring(start);
				int limit = start + font.plainSubstrByWidth(remaining, available).length();
				if (limit == part.length()) {
					break;
				}

				// 优先在汉字之间或英文单词边界换行, 超长单词按字宽截断.
				int end = breaks.preceding(limit + 1);
				if (end <= start) {
					end = limit > start ? limit : part.offsetByCodePoints(start, 1);
				}
				lines.add(part.substring(start, end).stripTrailing());
				start = end;
				while (start < part.length() && part.charAt(start) == ' ') {
					start++;
				}
			}
			if (start < part.length() || part.isEmpty()) {
				lines.add(part.substring(start));
			}
		}
		return lines;
	}

	// 图样与服务端共用, 用料图标可悬停查看
	private int outlines(UIElement parent, int y) {
		int columns = Math.max(1, (right - column - 24) / 80);
		List<RecipeHolder<KnappingRecipe>> recipes = KnappingRecipe.all(minecraft.level);
		for (int index = 0; index < recipes.size(); index++) {
			KnappingRecipe recipe = recipes.get(index).value();
			int x = 12 + index % columns * 80;
			int top = y + index / columns * 50;
			parent.addChild(new KnappingGrid(recipe, 6, x, top));
			if (recipe.getMaterials().isEmpty()) {
				continue;
			}
			SizedIngredient material = recipe.getMaterials().getFirst();
			parent.addChild(slot(x + 47, top + 4, material.getItems()));
			parent.addChild(label(x + 49, top + 27, Component.literal("×" + material.count()), 0xFF423728));
		}
		return y + ((recipes.size() + columns - 1) / columns) * 50;
	}

	/**
	 * 列出当前章节的示例配方
	 *
	 * @param entry 工程节点
	 * @return 配方标识列表
	 */
	private List<String> recipes(EngineeringJournal.Entry entry) {
		return switch (entry) {
			case HAMMER -> List.of("crafting/shaped/tools/stone/hammer", "crafting/shaped/tools/stone/axe", "crafting/shaped/tools/stone/pickaxe", "crafting/shaped/tools/stone/shovel", "crafting/shaped/tools/stone/hoe", "crafting/shaped/tools/stone/sword");
			case ROPE -> List.of("crafting/shaped/material/grass_rope");
			case KNIFE -> List.of("crafting/shaped/tools/flint/knife", "crafting/shapeless/food/slice/mutton_slice");
			case AXE -> List.of("crafting/shaped/tools/flint/axe", "crafting/shaped/tools/flint/pickaxe", "crafting/shaped/tools/flint/shovel");
			case BENCH -> List.of("crafting/shapeless/material/planks/oak_planks", "crafting/shaped/workbench/crafting_table");
			case CAMP -> List.of("crafting/shaped/tools/fire_drill", "crafting/shaped/workbench/campfire");
			default -> List.of();
		};
	}

	/**
	 * 从同步配方生成合成格展示
	 *
	 * @param parent 正文容器
	 * @param name   配方标识
	 * @param y      起始纵向位置
	 * @return 下一行的纵向位置
	 */
	private int recipe(UIElement parent, String name, int y) {
		ResourceLocation id = name.contains(":") ? ResourceLocation.parse(name) : EtApis.loadResource(name);
		Optional<RecipeHolder<?>> holder = minecraft.level.getRecipeManager().byKey(id);
		if (holder.isEmpty()) {
			return y;
		}
		Recipe<?> recipe = holder.get().value();
		List<Ingredient> ingredients = recipe.getIngredients();
		int columns = recipe instanceof ShapedRecipe shaped ? shaped.getWidth() : 2;
		int rows = (ingredients.size() + columns - 1) / columns;
		ItemStack output = recipe.getResultItem(minecraft.level.registryAccess());
		parent.addChild(label(12, y, output.getHoverName(), 0xFF78441F));
		y += 13;
		for (int i = 0; i < ingredients.size(); i++) {
			ItemStack[] choices = ingredients.get(i).getItems();
			parent.addChild(slot(12 + i % columns * 19, y + i / columns * 19, choices));
		}
		int center = y + (rows - 1) * 19 / 2;
		parent.addChild(label(12 + 65, center + 5, Component.literal("→"), 0xFF78441F));
		parent.addChild(slot(12 + 84, center, output));
		return y + rows * 19 + 10;
	}

	/**
	 * 生成展示物品的方格
	 *
	 * @param x     格子横坐标
	 * @param y     格子纵坐标
	 * @param choices 可轮换展示的物品
	 * @return 物品格元素
	 */
	private ItemSlot slot(int x, int y, ItemStack... choices) {
		ItemSlot slot = new JournalSlot(choices);
		slot.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(x);
			layout.top(y);
		});
		slot.style((style) -> {
			style.background(new ColorRectTexture(0xFFCEBA94));
		});
		slot.slotStyle((style) -> {
			style.hoverOverlay(IGuiTexture.EMPTY);
		});
		return slot;
	}

	/**
	 * 切换章节并回到页首
	 *
	 * @param index 目标章节
	 */
	private void select(int index) {
		page = Math.clamp(index, 0, ENTRIES.length);
		scroll = 0;
		build();
	}

	/**
	 * 同步滚动后的正文与滚动条位置
	 */
	private void applyScroll() {
		if (content == null) {
			return;
		}
		content.layout((layout) -> {
			layout.top(-scroll);
		});
		if (scrollbar == null) {
			return;
		}
		int visible = bottom - top;
		int bar = Math.max(10, visible * visible / (visible + maxScroll));
		int start = top + scroll * (visible - bar) / maxScroll;
		scrollbar.layout((layout) -> {
			layout.top(start);
			layout.height(bar);
		});
	}

	/**
	 * 滚轮控制正文滚动
	 *
	 * @param event 滚轮事件
	 */
	private void onMouseWheel(UIEvent event) {
		scroll = Math.clamp(scroll - (int) (event.deltaY * 24), 0, maxScroll);
		applyScroll();
	}

	/**
	 * 处理键盘翻页和关闭操作
	 *
	 * @param key       按键
	 * @param scan      扫描码
	 * @param modifiers 修饰键
	 * @return 是否处理按键
	 */
	@Override
	public boolean keyPressed(int key, int scan, int modifiers) {
		if (EtKeyMapping.OPEN.matches(key, scan)) {
			onClose();
		} else if (key == GLFW.GLFW_KEY_LEFT || key == GLFW.GLFW_KEY_RIGHT) {
			select(page + (key == GLFW.GLFW_KEY_LEFT ? -1 : 1));
		} else if (key == GLFW.GLFW_KEY_UP || key == GLFW.GLFW_KEY_DOWN) {
			scroll = Math.clamp(scroll + (key == GLFW.GLFW_KEY_UP ? -24 : 24), 0, maxScroll);
			applyScroll();
		} else {
			return super.keyPressed(key, scan, modifiers);
		}
		return true;
	}

	/**
	 * 获取章节名称
	 *
	 * @param index 章节序号
	 * @return 章节键
	 */
	private String chapter(int index) {
		return EtTranKeys.journalKey(index == 0 ? "landing" : ENTRIES[index - 1].id);
	}

	/**
	 * 生成纯色矩形元素
	 *
	 * @param x      横坐标
	 * @param y      纵坐标
	 * @param width  宽度
	 * @param height 高度
	 * @param color  颜色
	 * @return 矩形元素
	 */
	private UIElement rect(int x, int y, int width, int height, int color) {
		UIElement element = new UIElement();
		element.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(x);
			layout.top(y);
			layout.width(width);
			layout.height(height);
		});
		element.style((style) -> {
			style.background(new ColorRectTexture(color));
		});
		element.setAllowHitTest(false);
		return element;
	}

	/**
	 * 生成文本元素
	 *
	 * @param x         横坐标
	 * @param y         纵坐标
	 * @param text      文本
	 * @param color     颜色
	 * @param width     宽度
	 * @param height    高度
	 * @param lineSpace 行间距
	 * @return 文本元素
	 */
	private TextElement text(int x, int y, Component text, int color, int width, int height, int lineSpace) {
		TextElement element = new JournalText();
		element.setText(text);
		element.textStyle((style) -> {
			style.textColor(color);
			style.textShadow(false);
			style.fontSize(font.lineHeight);
			style.lineSpacing(lineSpace);
		});
		element.layout((layout) -> {
			layout.positionType(TaffyPosition.ABSOLUTE);
			layout.left(x);
			layout.top(y);
			layout.width(width);
			layout.height(height);
		});
		element.setAllowHitTest(false);
		return element;
	}

	/**
	 * 生成单行文本元素
	 *
	 * @param x     横坐标
	 * @param y     纵坐标
	 * @param text  文本
	 * @param color 颜色
	 * @return 文本元素
	 */
	private TextElement label(int x, int y, Component text, int color) {
		return text(x, y, text, color, font.width(text), font.lineHeight, 0);
	}

	/**
	 * 保持原版字体与字宽的文本
	 */
	private static class JournalText extends TextElement {
		/**
		 * 获取原版字体
		 *
		 * @return 原版字体
		 */
		@Override
		public Font getFont() {
			return Minecraft.getInstance().font;
		}
	}

	/**
	 * 目录行, 按悬停状态切换底色
	 */
	private static class ChapterRow extends UIElement {
		/**
		 * 当前章节底色
		 */
		private static final IGuiTexture ACTIVE_TEXTURE = new ColorRectTexture(0xFF355354);

		/**
		 * 悬停底色
		 */
		private static final IGuiTexture HOVER_TEXTURE = new ColorRectTexture(0xFF294346);

		/**
		 * 是否为当前章节
		 */
		private final boolean active;

		/**
		 * 创建目录行
		 *
		 * @param active 是否为当前章节
		 */
		private ChapterRow(boolean active) {
			this.active = active;
		}

		/**
		 * 按当前章节与悬停状态绘制底色
		 *
		 * @param guiContext 界面绘制上下文
		 */
		@Override
		public void drawBackgroundTexture(GUIContext guiContext) {
			if (active) {
				guiContext.drawTexture(ACTIVE_TEXTURE, getPositionX(), getPositionY(), getSizeWidth(), getSizeHeight());
			} else if (isHover()) {
				guiContext.drawTexture(HOVER_TEXTURE, getPositionX(), getPositionY(), getSizeWidth(), getSizeHeight());
			}
		}
	}

	/**
	 * 物品格, 悬停提示沿用原版字体
	 */
	private class JournalSlot extends ItemSlot {
		/**
		 * 当前格接受的全部物品
		 */
		private final ItemStack[] choices;

		/**
		 * 初始化展示物品, 空白格保持为空
		 * @param choices 候选物品
		 */
		private JournalSlot(ItemStack[] choices) {
			this.choices = choices;
			if (choices.length > 0) {
				setItem(choices[0], false);
			}
		}

		/**
		 * 使用实际经过的时间轮换物品, 避免暂停游戏时停止
		 * @param guiContext 界面绘制上下文
		 */
		@Override
		public void drawBackgroundAdditional(GUIContext guiContext) {
			if (choices.length > 1) {
				long seconds = (Util.getMillis() - recipeStartMillis) / 1000L;
				setItem(choices[(int) (seconds % choices.length)], false);
			}
			super.drawBackgroundAdditional(guiContext);
		}

		/**
		 * 改用原版字体绘制悬停提示
		 *
		 * @return 悬停提示
		 */
		@Override
		public HoverTooltips collectHoverTooltips() {
			HoverTooltips tooltips = super.collectHoverTooltips();
			if (tooltips == null) {
				return null;
			}
			return tooltips.font(Minecraft.getInstance().font);
		}
	}
}