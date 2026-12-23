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
 * @author Erhai_lake
 */
@Getter
@AllArgsConstructor
@EventBusSubscriber(modid = ErhioTech.MODID)
public class KnappingPayload implements CustomPacketPayload {
	private static final Type<KnappingPayload> TYPE = new Type(EtApis.loadResource("knapping"));
	private static final StreamCodec<ByteBuf, BitSet> MASK = ByteBufCodecs.BYTE_ARRAY.map(BitSet::valueOf, BitSet::toByteArray);
	public static final int OPEN = -1;
	public static final int CLOSE = -2;
	public static final int CRACK = -3;
	public static final int SHORTAGE = -4;
	public static final int BROKEN = -5;
	public static final int DONE = -6;

	private final int session;
	private final int action;
	private final String recipe;
	private final BitSet mask;
	private final int mistakes;

	// 返回打制包类型
	@Override
	public Type<KnappingPayload> type() {
		return TYPE;
	}

	// 客户端只提交目标和落点, 石坯状态由服务端维护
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