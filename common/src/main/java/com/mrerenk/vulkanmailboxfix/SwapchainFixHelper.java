package com.mrerenk.vulkanmailboxfix;

import java.nio.LongBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.vulkan.KHRSurface;
import org.lwjgl.vulkan.KHRSwapchain;
import org.lwjgl.vulkan.VkAllocationCallbacks;
import org.lwjgl.vulkan.VkDevice;
import org.lwjgl.vulkan.VkSurfaceCapabilitiesKHR;
import org.lwjgl.vulkan.VkSwapchainCreateInfoKHR;

public final class SwapchainFixHelper {
	private SwapchainFixHelper() {
	}

	public static int createSwapchain(
		VkDevice vkDevice,
		VkSwapchainCreateInfoKHR createInfo,
		VkAllocationCallbacks allocator,
		LongBuffer pSwapchain
	) {
		int desired = VulkanMailboxFix.TARGET_MAILBOX_IMAGES;
		if (desired > 0 && createInfo.presentMode() == KHRSurface.VK_PRESENT_MODE_MAILBOX_KHR) {
			int currentMin = createInfo.minImageCount();
			if (currentMin < desired) {
				int target = desired;
				try (MemoryStack stack = MemoryStack.stackPush()) {
					VkSurfaceCapabilitiesKHR caps = VkSurfaceCapabilitiesKHR.calloc(stack);
					int status = KHRSurface.vkGetPhysicalDeviceSurfaceCapabilitiesKHR(
						vkDevice.getPhysicalDevice(),
						createInfo.surface(),
						caps
					);
					if (status == 0) {
						int maxImages = caps.maxImageCount();
						if (maxImages > 0 && target > maxImages) {
							target = maxImages;
						}
					}
				}
				if (target > currentMin) {
					createInfo.minImageCount(target);
					VulkanMailboxFix.LOGGER.info(
						"Boosted Vulkan MAILBOX swapchain minImageCount: {} -> {}",
						currentMin,
						target
					);
				}
			}
		}
		return KHRSwapchain.vkCreateSwapchainKHR(vkDevice, createInfo, allocator, pSwapchain);
	}
}
