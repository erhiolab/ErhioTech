package cn.erhio.erhiotech.api;

import cn.erhio.erhiotech.ErhioTech;
import cn.erhio.erhiotech.api.register.EtRegistrate;
import cn.howxu.mmcr.MMCR;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;

public class EtApis {
	public static final EtRegistrate REGISTRATE = EtRegistrate.create(ErhioTech.MODID)
			.defaultCreativeTab((ResourceKey<CreativeModeTab>) null);

	public static ResourceLocation loadResource(String path) {
		return ResourceLocation.fromNamespaceAndPath(ErhioTech.MODID, path);
	}

	public static ResourceLocation loadVanilla(String path) {
		return ResourceLocation.withDefaultNamespace(path);
	}

	public static ResourceLocation loadMMCR(String path) {
		return MMCR.id(path);
	}
}