package me.deecaad.core.compatibility;

/**
 * 26.3 版本别名。
 *
 * <p>26.1 起 Paper/Leaf 运行期采用 Mojang 映射，v26_1_R1 中引用的 NMS 类
 * （Packet / ServerPlayer / ServerGamePacketListenerImpl / CraftPlayer 等）
 * 在 26.3 中仍以同名同包存在，因此这里只补一个类名别名，
 * 让 {@link CompatibilitySetup#getCompatibleVersion(Class, String)}
 * 在 26.3 上能找到实现，避免为 26.3 重复编译整套 NMS 适配器。
 */
public class v26_3_R1 extends v26_1_R1 {
}
