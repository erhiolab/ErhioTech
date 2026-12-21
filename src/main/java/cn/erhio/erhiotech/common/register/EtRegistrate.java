package cn.erhio.erhiotech.common.register;

import cn.erhio.erhiotech.Erhiotech;
import com.tterrag.registrate.AbstractRegistrate;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.data.event.GatherDataEvent;

/**
 * @author Erhai_lake
 */
public final class EtRegistrate extends AbstractRegistrate<EtRegistrate> {
    /**
     * 模组共享注册器
     */
    static final EtRegistrate REGISTRATE = new EtRegistrate();

    /**
     * 私有构造函数
     */
    private EtRegistrate() {
        super(Erhiotech.MODID);
    }

    /**
     * 绑定模组事件总线并加载注册项
     *
     * @param modBus 模组事件总线
     */
    public static void register(IEventBus modBus) {
        REGISTRATE.registerEventListeners(modBus);
        // 默认创造模式标签必须在构建物品之前确定.
        EtCreativeTabs.register(modBus);
        EtBlocks.register();
        EtItems.register();
        modBus.addListener(EtMaterials::onRegisterMaterials);
    }

    /**
     * 保留项目手写的模型, 方块状态, 掉落表和语言文件
     *
     * @param event 数据生成事件
     */
    @Override
    protected void onData(GatherDataEvent event) {
        // 跳过 Registrate 的默认资源生成, 避免与 src/main/resources 中的文件重名.
    }
}
