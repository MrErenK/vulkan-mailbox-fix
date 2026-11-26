package com.mrerenk.vulkanmailboxfix;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class VulkanMailboxFix {
	public static final String MOD_ID = "vulkanmailboxfix";
	public static final String MOD_NAME = "Vulkan Mailbox Fix";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final int TARGET_MAILBOX_IMAGES = resolveTargetImages();

	private VulkanMailboxFix() {
	}

	private static int resolveTargetImages() {
		String prop = System.getProperty("vulkanmailboxfix.images");
		if (prop == null || prop.isBlank()) {
			return 4;
		}
		try {
			return Math.max(0, Integer.parseInt(prop.trim()));
		} catch (NumberFormatException e) {
			LOGGER.warn("Invalid -Dvulkanmailboxfix.images='{}', falling back to 4", prop);
			return 4;
		}
	}
}
