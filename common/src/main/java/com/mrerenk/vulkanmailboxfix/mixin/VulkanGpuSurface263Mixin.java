package com.mrerenk.vulkanmailboxfix.mixin;

import com.mrerenk.vulkanmailboxfix.SwapchainFixHelper;
import java.nio.LongBuffer;
import org.lwjgl.vulkan.VkAllocationCallbacks;
import org.lwjgl.vulkan.VkDevice;
import org.lwjgl.vulkan.VkSwapchainCreateInfoKHR;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "com.mojang.renderpearl.backend.vulkan.VulkanGpuSurface", remap = false)
public class VulkanGpuSurface263Mixin {
	@Redirect(
		method = "configure",
		at = @At(
			value = "INVOKE",
			target = "Lorg/lwjgl/vulkan/KHRSwapchain;vkCreateSwapchainKHR(Lorg/lwjgl/vulkan/VkDevice;Lorg/lwjgl/vulkan/VkSwapchainCreateInfoKHR;Lorg/lwjgl/vulkan/VkAllocationCallbacks;Ljava/nio/LongBuffer;)I"
		),
		remap = false
	)
	private int vulkanMailboxFix$createSwapchain(
		VkDevice vkDevice,
		VkSwapchainCreateInfoKHR createInfo,
		VkAllocationCallbacks allocator,
		LongBuffer pSwapchain
	) {
		return SwapchainFixHelper.createSwapchain(vkDevice, createInfo, allocator, pSwapchain);
	}
}
