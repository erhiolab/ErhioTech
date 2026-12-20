package cn.erhio.erhiotech.client;

import cn.erhio.erhiotech.Erhiotech;
import cn.erhio.erhiotech.common.EngineeringJournal;
import cn.erhio.erhiotech.common.EngineeringJournal.Entry;
import com.ibm.icu.text.BreakIterator;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.ShapedRecipe;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * @author Erhai_lake
 */
public final class JournalScreen extends Screen {
    /**
     * 当前界面宽度下已排版的正文
     */
    private final Map<String, List<String>> paragraphs = new HashMap<>();

    /**
     * 本地阅读位置
     */
    private static final String BOOKMARK = "erhiotech:journal_bookmark";

    /**
     * 本地正文滚动位置
     */
    private static final String OFFSET = "erhiotech:journal_scroll";

    /**
     * 章节列表
     */
    private static final Entry[] ENTRIES = Entry.values();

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
     * 当前悬停物品
     */
    private ItemStack hovered = ItemStack.EMPTY;

    /**
     * 打开工程手记
     */
    public JournalScreen() {
        super(Component.translatable("journal.erhiotech.title"));
    }

    /**
     * 根据界面缩放计算双栏布局
     */
    @Override
    protected void init() {
        paragraphs.clear();
        var data = minecraft.player.getPersistentData();
        page = Math.clamp(data.getInt(BOOKMARK), 0, ENTRIES.length);
        scroll = Math.max(0, data.getInt(OFFSET));
        left = Math.max(6, (width - 490) / 2);
        right = width - left;
        column = left + 106;
        top = Math.max(6, (height - 298) / 2) + 32;
        bottom = height - top + 10;
    }

    /**
     * 关闭时为本次游玩保留阅读位置
     */
    @Override
    public void removed() {
        if (minecraft.player != null) {
            var data = minecraft.player.getPersistentData();
            data.putInt(BOOKMARK, page);
            data.putInt(OFFSET, scroll);
        }
        super.removed();
    }

    /**
     * 获取章节名称
     * @param index 章节序号
     * @return 章节键
     */
    private String chapter(int index) {
        return "journal.erhiotech." + (index == 0 ? "landing" : ENTRIES[index - 1].id);
    }

    /**
     * 绘制目录, 正文和配方
     * @param graphics 绘图上下文
     * @param mouseX 鼠标横坐标
     * @param mouseY 鼠标纵坐标
     * @param partialTick 部分游戏刻
     */
    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        var journal = EngineeringJournal.read(minecraft.player);
        hovered = ItemStack.EMPTY;
        graphics.fill(left - 1, top - 33, right + 1, bottom + 23, 0xFF89704C);
        graphics.fill(left, top - 32, right, bottom + 22, 0xFF192C30);
        graphics.fill(column, top, right, bottom, 0xFFF2E6C8);
        graphics.fill(left, top - 2, right, top, 0xFFC59951);
        graphics.renderItem(Items.WRITABLE_BOOK.getDefaultInstance(), left + 7, top - 25);
        graphics.drawString(font, title, left + 29, top - 20, 0xFFFFD388, false);
        String progress = Integer.bitCount(journal.entries()) + " / " + ENTRIES.length;
        graphics.drawString(font, progress, right - 32 - font.width(progress), top - 20, 0xFFADDDD1, false);
        graphics.drawString(font, "x", right - 15, top - 20, 0xFFFFFFFF, false);

        int row = (bottom - top) / (ENTRIES.length + 1);
        for (int i = 0; i <= ENTRIES.length; i++) {
            int y = top + i * row;
            boolean active = i == page;
            boolean marked = i == 0 || journal.has(ENTRIES[i - 1]);
            if (active || (mouseX >= left && mouseX < column && mouseY >= y && mouseY < y + row)) {
                graphics.fill(left, y, column, y + row, active ? 0xFF355354 : 0xFF294346);
            }
            if (active) {
                graphics.fill(left, y, left + 2, y + row, 0xFFFFC66B);
            }
            int center = y + row / 2;
            graphics.fill(left + 7, center - 2, left + 11, center + 2, marked ? 0xFFFFC66B : 0xFF637C7C);
            graphics.drawString(font, Component.translatable(chapter(i) + ".title"), left + 16, center - 4, active ? 0xFFFFDC9C : 0xFFDAE8DE, false);
        }

        String key = chapter(page);
        graphics.enableScissor(column, top, right, bottom);
        int y = top + 11 - scroll;
        graphics.drawString(font, Component.translatable(key + ".title"), column + 12, y, 0xFF8B451F, false);
        y += 15;
        graphics.fill(column + 12, y, right - 12, y + 1, 0xFFC3A777);
        y += 9;
        if (page == 0 || journal.has(ENTRIES[page - 1])) {
            y = paragraph(graphics, key + ".story", y, 0xFF423728);
        }
        if (page != 0) {
            y = paragraph(graphics, "journal.erhiotech.guide", y, 0xFF166057);
        }
        y = paragraph(graphics, key + ".guide", y, 0xFF302C25);
        if (page > 0) {
            for (String recipe : recipes(ENTRIES[page - 1])) {
                y = recipe(graphics, recipe, y, mouseX, mouseY);
            }
        }
        graphics.disableScissor();
        int visible = bottom - top;
        maxScroll = Math.max(0, y + scroll + 4 - bottom);
        scroll = Math.min(scroll, maxScroll);
        if (maxScroll > 0) {
            int bar = Math.max(10, visible * visible / (visible + maxScroll));
            int start = top + scroll * (visible - bar) / maxScroll;
            graphics.fill(right - 4, start, right - 1, start + bar, 0xFF976D38);
        }
        graphics.drawString(font, Component.translatable("journal.erhiotech.controls"), left + 9, bottom + 7, 0xFFB9D4CA, false);
        if (!hovered.isEmpty()) {
            graphics.renderTooltip(font, hovered, mouseX, mouseY);
        }
    }

    /**
     * 自动换行显示段落
     * @param graphics 绘图上下文
     * @param key 翻译键
     * @param y 起始位置
     * @param color 字体颜色
     * @return 下一段的纵坐标
     */
    private int paragraph(GuiGraphics graphics, String key, int y, int color) {
        String text = Component.translatable(key).getString();
        for (String line : paragraphs.computeIfAbsent(text, this::wrap)) {
            graphics.drawString(font, line, column + 12, y, color, false);
            y += font.lineHeight + 3;
        }
        return y + 8;
    }

    /**
     * 按实际字宽寻找断行位置, 保留原文中的空行
     * @param text 已翻译的正文
     * @return 排版后的各行
     */
    private List<String> wrap(String text) {
        int available = right - column - 24;
        List<String> lines = new ArrayList<>();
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

    /**
     * 列出当前章节的示例配方
     * @param entry 工程节点
     * @return 配方标识列表
     */
    private List<String> recipes(Entry entry) {
        return switch (entry) {
            case ROPE -> List.of("grass_rope");
            case KNIFE -> List.of("flint_knife", "mutton_slice");
            case AXE -> List.of("flint_axe", "flint_pickaxe", "flint_shovel");
            case BENCH -> List.of("minecraft:oak_planks", "minecraft:crafting_table");
            case CAMP -> List.of("fire_drill", "minecraft:campfire");
            default -> List.of();
        };
    }

    /**
     * 从同步配方绘制合成格
     * @param graphics 绘图上下文
     * @param name 配方标识
     * @param y 起始位置
     * @param mouseX 鼠标横坐标
     * @param mouseY 鼠标纵坐标
     * @return 下一行纵坐标
     */
    private int recipe(GuiGraphics graphics, String name, int y, int mouseX, int mouseY) {
        ResourceLocation id = name.contains(":") ? ResourceLocation.parse(name) : Erhiotech.id(name);
        var holder = minecraft.level.getRecipeManager().byKey(id);
        if (holder.isEmpty()) {
            return y;
        }
        var recipe = holder.get().value();
        var ingredients = recipe.getIngredients();
        int columns = recipe instanceof ShapedRecipe shaped ? shaped.getWidth() : 2;
        int rows = (ingredients.size() + columns - 1) / columns;
        int x = column + 12;
        ItemStack output = recipe.getResultItem(minecraft.level.registryAccess());
        graphics.drawString(font, output.getHoverName(), x, y, 0xFF78441F, false);
        y += 13;
        for (int i = 0; i < ingredients.size(); i++) {
            var choices = ingredients.get(i).getItems();
            ItemStack stack = choices.length == 0 ? ItemStack.EMPTY : choices[0];
            slot(graphics, stack, x + i % columns * 19, y + i / columns * 19, mouseX, mouseY);
        }
        int center = y + (rows - 1) * 19 / 2;
        graphics.drawString(font, "→", x + 65, center + 5, 0xFF78441F, false);
        slot(graphics, output, x + 84, center, mouseX, mouseY);
        return y + rows * 19 + 10;
    }

    /**
     * 绘制物品和数量并记录悬停目标
     * @param graphics 绘图上下文
     * @param stack 物品
     * @param x 格子横坐标
     * @param y 格子纵坐标
     * @param mouseX 鼠标横坐标
     * @param mouseY 鼠标纵坐标
     */
    private void slot(GuiGraphics graphics, ItemStack stack, int x, int y, int mouseX, int mouseY) {
        graphics.fill(x, y, x + 18, y + 18, 0xFFCEBA94);
        if (!stack.isEmpty()) {
            graphics.renderItem(stack, x + 1, y + 1);
            graphics.renderItemDecorations(font, stack, x + 1, y + 1);
            if (mouseY >= top && mouseY < bottom && mouseX >= x && mouseX < x + 18 && mouseY >= y && mouseY < y + 18) {
                hovered = stack;
            }
        }
    }

    /**
     * 切换章节并回到页首
     * @param index 目标章节
     */
    private void select(int index) {
        page = Math.clamp(index, 0, ENTRIES.length);
        scroll = 0;
    }

    /**
     * 处理目录与关闭按钮
     * @param x 鼠标横坐标
     * @param y 鼠标纵坐标
     * @param button 鼠标按键
     * @return 是否处理点击
     */
    @Override
    public boolean mouseClicked(double x, double y, int button) {
        if (button == 0 && x >= left && x < column && y >= top && y < bottom) {
            select((int) (y - top) / ((bottom - top) / (ENTRIES.length + 1)));
            return true;
        }
        if (button == 0 && x >= right - 24 && x <= right && y >= top - 32 && y < top) {
            onClose();
            return true;
        }
        return super.mouseClicked(x, y, button);
    }

    /**
     * 滚动正文
     * @param x 鼠标横坐标
     * @param y 鼠标纵坐标
     * @param horizontal 水平滚动量
     * @param vertical 垂直滚动量
     * @return 是否处理滚动
     */
    @Override
    public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        scroll = Math.clamp(scroll - (int) (vertical * 24), 0, maxScroll);
        return true;
    }

    /**
     * 处理键盘翻页和关闭操作
     * @param key 按键
     * @param scan 扫描码
     * @param modifiers 修饰键
     * @return 是否处理按键
     */
    @Override
    public boolean keyPressed(int key, int scan, int modifiers) {
        if (JournalClient.OPEN.matches(key, scan)) {
            onClose();
        } else if (key == GLFW.GLFW_KEY_LEFT || key == GLFW.GLFW_KEY_RIGHT) {
            select(page + (key == GLFW.GLFW_KEY_LEFT ? -1 : 1));
        } else if (key == GLFW.GLFW_KEY_UP || key == GLFW.GLFW_KEY_DOWN) {
            scroll = Math.clamp(scroll + (key == GLFW.GLFW_KEY_UP ? -24 : 24), 0, maxScroll);
        } else {
            return super.keyPressed(key, scan, modifiers);
        }
        return true;
    }
}
