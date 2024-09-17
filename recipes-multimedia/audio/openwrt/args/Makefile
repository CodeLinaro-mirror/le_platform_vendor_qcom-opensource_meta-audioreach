include $(TOPDIR)/rules.mk
include $(INCLUDE_DIR)/kernel.mk

PKG_NAME:=args
PKG_RELEASE:=1
PKG_LICENSE:=BSD-3-Clause-Clear
PKG_FIXUP:=autoreconf


LOCAL_SRC ?= $(TOPDIR)/src/audio/args

include $(INCLUDE_DIR)/package.mk

define Package/args
  SECTION:=QTI
  CATEGORY:=Audio
  MAINTAINER:=QTI MM Audio
  TITLE:=args
  DEPENDS:= +libstdcpp +libcutils +libion +glib2 +kmod-audio-kernel +diag +common +libutils
endef

define Package/args/description
	Audio Reach Graph Services
endef

CONFIGURE_ARGS += \
		  --with-openwrt \
		  --with-glib \
		  --without-cutils \
		  --with-dummy_diag \
		  --with-libion

ifeq ($(LINUX_VERSION), 5.15)
CONFIGURE_ARGS += --with-audio_dma_support
endif

TARGET_CFLAGS += -DFEATURE_IPQ_OPENWRT \
		-DMDSP_PROC \
		-I$(STAGING_DIR)/usr/include \
		-I$(STAGING_DIR)/usr/include/glib-2.0 \
		-I$(STAGING_DIR)/usr/include/audio-kernel \
		-I$(STAGING_DIR)/usr/include/audio-kernel/uapi/audio \
		-I$(STAGING_DIR)/usr/include/audio \

define Build/Prepare
	mkdir -p $(PKG_BUILD_DIR)
	$(CP) $(LOCAL_SRC)/* $(PKG_BUILD_DIR)/
endef

define Build/InstallDev
	$(INSTALL_DIR) $(STAGING_DIR)
	mkdir -p $(1)/usr/include/acdb/
	mkdir -p $(1)/usr/include/ats/
	mkdir -p $(1)/usr/include/ar-util/
	mkdir -p $(1)/usr/include/ar-util/test
	mkdir -p $(1)/usr/include/ar-osal
	mkdir -p $(1)/usr/include/spf/api/apm
	mkdir -p $(1)/usr/include/spf/api/asps
	mkdir -p $(1)/usr/include/spf/api/ar_utils
	mkdir -p $(1)/usr/include/spf/api/modules
	mkdir -p $(1)/usr/include/spf/api/vcpm
	mkdir -p $(1)/usr/include/ar-gsl/inc
	mkdir -p $(1)/usr/include/ar-gsl/api
	mkdir -p $(1)/usr/include/ar-gsl/hw_rsc_api
	mkdir -p $(1)/usr/include/ar-gsl/rtc_api
	mkdir -p $(1)/usr/include/gpr
	mkdir -p $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/acdb/inc/*.h $(1)/usr/include/acdb/
	$(CP) $(PKG_BUILD_DIR)/acdb/api/*.h $(1)/usr/include/acdb/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/inc/*.h $(1)/usr/include/ats/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/api/*.h $(1)/usr/include/ats/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/transports/diag/linux/actp/inc/*.h $(1)/usr/include/ats/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/transports/diag/linux/audtp/inc/*.h $(1)/usr/include/ats/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/online/common/inc/*.h $(1)/usr/include/ats/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/rtc/common/inc/*.h $(1)/usr/include/ats/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/fts/common/inc/*.h $(1)/usr/include/ats/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/mcs/common/api/*.h $(1)/usr/include/ats/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/mcs/common/inc/*.h $(1)/usr/include/ats/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/adie/common/inc/*.h $(1)/usr/include/ats/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/transports/tcpip/linux/inc/*.h $(1)/usr/include/ats/
	$(CP) $(PKG_BUILD_DIR)/ar_util/api/*.h $(1)/usr/include/ar-util/
	$(CP) $(PKG_BUILD_DIR)/ar_util/test/inc/*.h $(1)/usr/include/ar-util/test/
	$(CP) $(PKG_BUILD_DIR)/ar_osal/api/*.h $(1)/usr/include/ar-osal/
	$(CP) $(PKG_BUILD_DIR)/spf/api/apm/*.h $(1)/usr/include/spf/api/apm
	$(CP) $(PKG_BUILD_DIR)/spf/api/asps/*.h $(1)/usr/include/spf/api/asps
	$(CP) $(PKG_BUILD_DIR)/spf/api/ar_utils/*.h $(1)/usr/include/spf/api/ar_utils
	$(CP) $(PKG_BUILD_DIR)/spf/api/modules/*.h $(1)/usr/include/spf/api/modules
	$(CP) $(PKG_BUILD_DIR)/spf/api/vcpm/*.h $(1)/usr/include/spf/api/vcpm
	$(CP) $(PKG_BUILD_DIR)/gsl/inc/*.h $(1)/usr/include/ar-gsl/inc
	$(CP) $(PKG_BUILD_DIR)/gsl/api/*.h $(1)/usr/include/ar-gsl/api
	$(CP) $(PKG_BUILD_DIR)/gsl/hw_rsc_api/*.h $(1)/usr/include/ar-gsl/hw_rsc_api
	$(CP) $(PKG_BUILD_DIR)/gsl/rtc_api/*.h $(1)/usr/include/ar-gsl/rtc_api
	$(CP) $(PKG_BUILD_DIR)/gpr/api/*.h $(1)/usr/include/gpr/
	$(CP) $(PKG_BUILD_DIR)/gpr/core/inc/*.h $(1)/usr/include/gpr/
	$(CP) $(PKG_BUILD_DIR)/gpr/datalinks/gpr_lx/inc/*.h $(1)/usr/include/gpr/
	$(CP) $(PKG_BUILD_DIR)/gpr/ext/logging/inc/*.h $(1)/usr/include/gpr/
	$(CP) $(PKG_BUILD_DIR)/gpr/ext/dynamic_allocation/inc/*.h $(1)/usr/include/gpr/
	$(CP) $(PKG_BUILD_DIR)/spf/.libs/* $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/acdb/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/ar_osal/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/ar_util/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/gpr/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/gsl/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/.libs/*.so $(1)/usr/lib/
endef

define Package/args/install
	$(INSTALL_DIR) $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/spf/.libs/* $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/acdb/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/ar_osal/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/ar_util/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/gpr/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/gsl/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/acdb/ats/.libs/*.so $(1)/usr/lib/
endef


$(eval $(call BuildPackage,args))
