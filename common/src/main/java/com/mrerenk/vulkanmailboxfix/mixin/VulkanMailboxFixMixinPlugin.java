package com.mrerenk.vulkanmailboxfix.mixin;

import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public final class VulkanMailboxFixMixinPlugin implements IMixinConfigPlugin {
	private static final String CLASS_26_3 = "com/mojang/renderpearl/backend/vulkan/VulkanGpuSurface.class";
	private static final String CLASS_26_2 = "com/mojang/blaze3d/vulkan/VulkanGpuSurface.class";

	private boolean has263;
	private boolean has262;

	@Override
	public void onLoad(String mixinPackage) {
		ClassLoader cl = VulkanMailboxFixMixinPlugin.class.getClassLoader();
		this.has263 = cl.getResource(CLASS_26_3) != null;
		this.has262 = cl.getResource(CLASS_26_2) != null;
	}

	@Override
	public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
		if (mixinClassName.endsWith("VulkanGpuSurface263Mixin")) {
			return this.has263;
		}
		if (mixinClassName.endsWith("VulkanGpuSurface262Mixin")) {
			return this.has262;
		}
		return true;
	}

	@Override public String getRefMapperConfig() { return null; }
	@Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
	@Override public List<String> getMixins() { return null; }
	@Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
	@Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
