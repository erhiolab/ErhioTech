package cn.erhio.erhiotech.api;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.register.EtRegistrate;
import cn.howxu.mmcr.MMCR;
import lombok.experimental.UtilityClass;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;

@UtilityClass
public class EtApis {
	public final EtRegistrate REGISTRATE = EtRegistrate.create(ErhioTech.MODID)
			.defaultCreativeTab((ResourceKey<CreativeModeTab>) null);

	public ResourceLocation loadResource(String path) {
		return ResourceLocation.fromNamespaceAndPath(ErhioTech.MODID, path);
	}

	public ResourceLocation loadMachine(String path) {
		return EtApis.loadResource("block/machine/" + path);
	}

	public ResourceLocation loadVanilla(String path) {
		return ResourceLocation.withDefaultNamespace(path);
	}

	public ResourceLocation loadMMCR(String path) {
		return MMCR.id(path);
	}
}