package cn.erhio.erhiotech.api.register;

import com.tterrag.registrate.AbstractRegistrate;

/**
 * @author Erhai_lake
 */
public class EtRegistrate extends AbstractRegistrate<EtRegistrate> {
	/**
	 * 私有构造函数
	 */
	private EtRegistrate(String modId) {
		super(modId);
	}

	public static EtRegistrate create(String modId) {
		return new EtRegistrate(modId);
	}
}