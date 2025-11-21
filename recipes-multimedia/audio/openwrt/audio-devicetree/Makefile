include $(TOPDIR)/rules.mk
include $(INCLUDE_DIR)/kernel.mk

PKG_NAME:=audio-devicetree
PKG_VERSION:=1.0
PKG_RELEASE:=1
PKG_LICENSE:=BSD-3-Clause
PKG_FIXUP:=autoreconf

LOCAL_SRC ?= $(TOPDIR)/src/vendor/qcom/opensource/audio-devicetree

include $(INCLUDE_DIR)/package.mk

define KernelPackage/audio-devicetree
	SECTION:=Kernel Modules
	CATEGORY:=External Kernel Modules
	TITLE:=AUDIO-DEVICETREE
	DEPENDS:= +kmod-audio-kernel
endef

define KernelPackage/audio-devicetree/Description
	AUDIO-DEVICETREE
endef

define Build/Prepare
	mkdir -p $(PKG_BUILD_DIR)/
	$(CP) $(LOCAL_SRC)/* $(PKG_BUILD_DIR)/
	$(CP) $(STAGING_DIR)/usr/include/audio-kernel/* $(PKG_BUILD_DIR)/
endef

MAKE_OPTS:= \
	M="$(PKG_BUILD_DIR)" \
	TARGET_SUPPORT="$(KERNEL_PLATFORM_TARGET)"

define Build/Clean
	rm -rf $(PKG_BUILD_DIR)/
	rm -rf $(LINUX_DIR)/../techpack-dtbos/$(KERNEL_PLATFORM_TARGET)-audio.dtbo
	rm -rf $(PKG_BUILD_DIR)/../techpack-dtbos/$(KERNEL_PLATFORM_TARGET)-audio.dtbo
endef

define Build/Compile
	$(MAKE) -C $(PKG_BUILD_DIR) $(MAKE_OPTS) $(KERNEL_PLATFORM_TARGET)-audio
endef

define Build/InstallDev
	@true
endef

define KernelPackage/audio-devicetree/install
	mkdir -p $(LINUX_DIR)/../techpack-dtbos
	mkdir -p $(PKG_BUILD_DIR)/../techpack-dtbos
	$(CP) $(PKG_BUILD_DIR)/$(KERNEL_PLATFORM_TARGET)-audio.dtbo $(LINUX_DIR)/../techpack-dtbos/
	$(CP) $(PKG_BUILD_DIR)/$(KERNEL_PLATFORM_TARGET)-audio.dtbo $(PKG_BUILD_DIR)/../techpack-dtbos/
endef

$(eval $(call KernelPackage,audio-devicetree))
