package cn.erhio.erhiotech.network;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.EtApis;
import cn.erhio.erhiotech.client.knapping.KnappingScreen;
import cn.erhio.erhiotech.common.gameplay.KnappingSession;
import io.netty.buffer.ByteBuf;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

import java.util.BitSet;

/**
 * 打制界面与服务端会话共用的双向数据包
 */
@Getter
@AllArgsConstructor
@EventBusSubscriber(modid = ErhioTech.MODID)
public class KnappingPayload implements CustomPacketPayload {
	/**
	 * 标识打制数据包的网络类型 erhiotech:knapping
	 */
	private static final Type<KnappingPayload> TYPE = new Type(EtApis.loadResource("knapping"));

	/**
	 * 将石坯格子的位集合与网络传输的字节数组相互转换
	 */
	private static final StreamCodec<ByteBuf, BitSet> MASK = ByteBufCodecs.BYTE_ARRAY.map(BitSet::valueOf, BitSet::toByteArray);

	/**
	 * 服务端创建会话后通知客户端打开打制界面
	 */
	public static final int OPEN = -1;

	/**
	 * 客户端请求退出打制, 或服务端通知客户端关闭界面
	 */
	public static final int CLOSE = -2;

	/**
	 * 误击保留区, 但仍有容错次数, 石坯开裂后可继续打制
	 */
	public static final int CRACK = -3;

	/**
	 * 首击时工具不匹配或材料不足, 尚未锁定配方
	 */
	public static final int SHORTAGE = -4;

	/**
	 * 容错次数已用尽, 再次误击导致石坯破碎, 会话结束
	 */
	public static final int BROKEN = -5;

	/**
	 * 多余格子已全部敲除, 服务端结束会话并发放成品
	 */
	public static final int DONE = -6;

	/**
	 * 服务端分配的会话编号, 用于忽略上一轮打制的迟到消息
	 */
	private final int session;

	/**
	 * 非负值为敲击格索引(行号 × 网格宽度 + 列号), 负值为操作码
	 */
	private final int action;

	/**
	 * 客户端选中的配方 ID, 服务端未锁定配方时回传空字符串
	 */
	private final String recipe;

	/**
	 * 石坯剩余格子, 置位表示该格仍在, 敲除后清零
	 */
	private final BitSet mask;

	/**
	 * 本轮已消耗的容错次数, 导致石坯破碎的最后一次误击不计入
	 */
	private final int mistakes;

	/**
	 * 返回注册双向处理器时使用的数据包类型
	 *
	 * @return 打制数据包的类型标识 {@link #TYPE}
	 */
	@Override
	public Type<KnappingPayload> type() {
		return TYPE;
	}

	/**
	 * 注册游戏阶段的双向编解码器, 按数据包方向分发消息
	 * <p>
	 * 客户端由 {@link KnappingScreen#receive} 打开界面或同步石坯
	 * 服务端将会话编号, 操作和配方 ID 交给 {@link KnappingSession#handle}
	 * 石坯和误击次数由服务端维护, 忽略客户端传回的这两个字段
	 *
	 * @param event NeoForge 注册网络数据包处理器的事件
	 */
	@SubscribeEvent
	public static void register(RegisterPayloadHandlersEvent event) {
		event.registrar("1").playBidirectional(TYPE,
				StreamCodec.composite(
						ByteBufCodecs.INT, KnappingPayload::getSession,
						ByteBufCodecs.VAR_INT, KnappingPayload::getAction,
						ByteBufCodecs.STRING_UTF8, KnappingPayload::getRecipe,
						MASK, KnappingPayload::getMask,
						ByteBufCodecs.VAR_INT, KnappingPayload::getMistakes,
						KnappingPayload::new
				),
				(packet, context) -> {
					if (context.flow().isClientbound()) {
						KnappingScreen.receive(packet);
					} else if (context.player() instanceof ServerPlayer player) {
						KnappingSession.handle(player, packet.session, packet.action, packet.recipe);
					}
				});
	}
}