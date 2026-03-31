include $(TOPDIR)/rules.mk
include $(INCLUDE_DIR)/kernel.mk

PKG_NAME:=audio-kernel
PKG_VERSION:=1.0
PKG_RELEASE:=1
PKG_LICENSE:=GPL-2.0
PKG_FIXUP:=autoreconf

LOCAL_SRC ?= $(TOPDIR)/src/vendor/qcom/opensource/audio-kernel
KERNEL_SRC ?= $(TOPDIR)/src/kernel-6.6/kernel_platform/kernel

include $(INCLUDE_DIR)/package.mk

define KernelPackage/audio-kernel
	SECTION:=Kernel Modules
	CATEGORY:=External Kernel Modules
	TITLE:=AUDIO-KERNEL
endef

define Package/audio-kernel/Description
	AUDIO-KERNEL
endef

define Build/Prepare
	mkdir -p $(PKG_BUILD_DIR)/
	$(CP) $(LOCAL_SRC)/* $(PKG_BUILD_DIR)/
endef

ifneq ($(filter echo.cpe.wkk echo,$(KERNEL_PLATFORM_TARGET)),)
TARGET_BOARD:=echo
else
TARGET_BOARD:=$(KERNEL_PLATFORM_TARGET)
endif


MAKE_OPTS:= M="$(PKG_BUILD_DIR)" \
			TARGET_SUPPORT="$(TARGET_BOARD)" \
			KERNEL_SRC=$(KERNEL_SRC)

define Build/Compile
	$(if $(filter sdx85,$(TARGET_BOARD)),$(MAKE) -C "$(LINUX_DIR)" $(MAKE_OPTS) modules)
	$(if $(filter echo,$(TARGET_BOARD)),$(KERNEL_MAKE) -C "$(LINUX_DIR)" $(MAKE_OPTS) modules)
endef

define Build/InstallDev
	$(INSTALL_DIR) $(STAGING_DIR)
	mkdir -p $(1)/usr/include/audio-kernel/
	$(CP) $(PKG_BUILD_DIR)/include/* $(1)/usr/include/audio-kernel/
endef

DLKM_DIR := $(PKG_BUILD_DIR)/.pkgdir/kmod-audio-kernel/lib/modules/audio
define KernelPackage/audio-kernel/install
	$(INSTALL_DIR) $(1)/lib/modules/audio/asoc
	$(INSTALL_DIR) $(1)/lib/modules/audio/asoc/codecs/wcd934x/
	$(INSTALL_DIR) $(1)/lib/modules/audio/asoc/codecs/
	$(INSTALL_DIR) $(1)/lib/modules/audio/dsp/
	$(INSTALL_DIR) $(1)/lib/modules/audio/soc/
	$(INSTALL_DIR) $(1)/lib/modules/audio/ipc/

ifeq ($(TARGET_BOARD),sdx85)
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/swr_dlkm.ko $(1)/lib/modules/audio/soc/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/swr_ctrl_dlkm.ko $(1)/lib/modules/audio/soc/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/snd_event_dlkm.ko $(1)/lib/modules/audio/soc/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/pinctrl_wcd_dlkm.ko $(1)/lib/modules/audio/soc/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/machine_dlkm.ko $(1)/lib/modules/audio/asoc/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/platform_dlkm.ko $(1)/lib/modules/audio/asoc/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/gpr_dlkm.ko $(1)/lib/modules/audio/ipc/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/audio_pkt_dlkm.ko $(1)/lib/modules/audio/ipc/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/q6_dlkm.ko $(1)/lib/modules/audio/dsp/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/q6_pdr_dlkm.ko $(1)/lib/modules/audio/dsp/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/spf_core_dlkm.ko $(1)/lib/modules/audio/dsp/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/audio_prm_dlkm.ko $(1)/lib/modules/audio/dsp/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/audpkt_ion_dlkm.ko $(1)/lib/modules/audio/dsp/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/adsp_loader_dlkm.ko $(1)/lib/modules/audio/dsp/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/q6_notifier_dlkm.ko $(1)/lib/modules/audio/dsp/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/stub_dlkm.ko $(1)/lib/modules/audio/asoc/codecs/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/mbhc_dlkm.ko $(1)/lib/modules/audio/asoc/codecs/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/wcd9xxx_dlkm.ko $(1)/lib/modules/audio/asoc/codecs/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/wsa881x_dlkm.ko $(1)/lib/modules/audio/asoc/codecs/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/wcd_core_dlkm.ko $(1)/lib/modules/audio/asoc/codecs/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/wcd934x_dlkm.ko $(1)/lib/modules/audio/asoc/codecs/wcd934x/
else ifeq ($(TARGET_BOARD),echo)
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/asoc/*.ko $(1)/lib/modules/audio/asoc/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/asoc/codecs/wcd934x/*.ko $(1)/lib/modules/audio/asoc/codecs/wcd934x/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/asoc/codecs/*.ko $(1)/lib/modules/audio/asoc/codecs/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/dsp/*.ko $(1)/lib/modules/audio/dsp/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/soc/*.ko $(1)/lib/modules/audio/soc/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/ipc/*.ko $(1)/lib/modules/audio/ipc/
endif

	#install audio-kernel ko's in /bin/targets/$(TARGET_VARIANT)/modules to be shown in owrt CRM APPS
	$(INSTALL_DIR) $(TOPDIR)/bin/targets/$(TARGET_VARIANT)/modules
	$(INSTALL_BIN) $(DLKM_DIR)/asoc/*.ko $(TOPDIR)/bin/targets/$(TARGET_VARIANT)/modules/
	$(INSTALL_BIN) $(DLKM_DIR)/asoc/codecs/wcd934x/*.ko $(TOPDIR)/bin/targets/$(TARGET_VARIANT)/modules/
	$(INSTALL_BIN) $(DLKM_DIR)/asoc/codecs/*.ko $(TOPDIR)/bin/targets/$(TARGET_VARIANT)/modules/
	$(INSTALL_BIN) $(DLKM_DIR)/dsp/*.ko $(TOPDIR)/bin/targets/$(TARGET_VARIANT)/modules/
	$(INSTALL_BIN) $(DLKM_DIR)/soc/*.ko $(TOPDIR)/bin/targets/$(TARGET_VARIANT)/modules/
	$(INSTALL_BIN) $(DLKM_DIR)/ipc/*.ko $(TOPDIR)/bin/targets/$(TARGET_VARIANT)/modules/
endef

$(eval $(call KernelPackage,audio-kernel))

