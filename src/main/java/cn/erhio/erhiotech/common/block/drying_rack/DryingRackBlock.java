package cn.erhio.erhiotech.common.block.drying_rack;

import cn.erhio.erhiotech.api.block.BasicEntityBlock;
import cn.erhio.erhiotech.common.register.EtBlockEntities;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class DryingRackBlock extends BasicEntityBlock<DryingRackBlockEntity> {
	public DryingRackBlock(Properties properties) {
		super(properties);
	}

	@Override
	public BlockEntityType<DryingRackBlockEntity> getBlockEntityType() {
		return EtBlockEntities.DRYING_RACK.get();
	}

	@Override
	public Class<DryingRackBlockEntity> getBlockEntityClass() {
		return DryingRackBlockEntity.class;
	}

	@Override
	protected boolean useWaterlogged() {
		return true ;
	}
}