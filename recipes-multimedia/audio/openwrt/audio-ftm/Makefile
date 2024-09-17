include $(TOPDIR)/rules.mk

PKG_NAME:=audio-ftm
PKG_RELEASE:=1
PKG_LICENSE:=BSD-3-Clause-Clear
PKG_FIXUP:=autoreconf

LOCAL_SRC:=$(TOPDIR)/src/vendor/qcom/opensource/audio_ftm

include $(INCLUDE_DIR)/package.mk

define Package/audio-ftm
  SECTION:=AUDIO
  CATEGORY:=AUDIO
  MAINTAINER:=QTI MM Audio
  TITLE:=ACDBDATA
  DEPENDS:= +common +tinyalsa +glib2 +diag +agm +capiv2-headers
endef

define Package/audio-ftm/description
  AUDIO FTM
endef

CONFIGURE_ARGS += \
	--with-openwrt \
	--with-glib

TARGET_CFLAGS += \
				-DFEATURE_IPQ_OPENWRT \
				-I$(STAGING_DIR)/usr/include/diag \
				-I$(STAGING_DIR)/usr/include \
				-I$(STAGING_DIR)/usr/include/agm/public \
				-I$(STAGING_DIR)/usr/include/agm/private\
				-I$(STAGING_DIR)/usr/include/glib-2.0 \
				-I$(STAGING_DIR)/usr/include/capiv2_headers

define Build/Prepare
	mkdir -p $(PKG_BUILD_DIR)/
	$(CP) $(LOCAL_SRC)/* $(PKG_BUILD_DIR)/
endef

ifeq ($(BOARD),sdx75)
define Build/InstallDev
	$(INSTALL_DIR) $(STAGING_DIR)
	mkdir -p $(1)/usr/include/audio-ftm/
	mkdir -p $(1)/etc/audio-ftm/IDP/
	mkdir -p $(1)/usr/bin/
	$(CP) $(PKG_BUILD_DIR)/ar/src/mm_audio_ftm $(1)/usr/bin/
	$(CP) $(PKG_BUILD_DIR)/ar/inc/*.h $(1)/usr/include/audio-ftm/
	$(CP) $(PKG_BUILD_DIR)/ar/config/sdxpinn/ftm_test_config $(1)/etc/
endef

define Package/audio-ftm/install
	$(INSTALL_DIR) $(1)/etc/audio-ftm/IDP
	$(INSTALL_DIR) $(1)/usr/bin/
	$(CP) $(PKG_BUILD_DIR)/ar/src/mm_audio_ftm $(1)/usr/bin/
	$(CP) $(PKG_BUILD_DIR)/ar/config/sdxpinn/ftm_test_config $(1)/etc/
endef
else ifeq ($(BOARD),sdx35)
define Build/InstallDev
	$(INSTALL_DIR) $(STAGING_DIR)
	mkdir -p $(1)/usr/include/audio-ftm/
	mkdir -p $(1)/etc/audio-ftm/IDP/
	mkdir -p $(1)/usr/bin/
	$(CP) $(PKG_BUILD_DIR)/ar/src/mm_audio_ftm $(1)/usr/bin/
	$(CP) $(PKG_BUILD_DIR)/ar/inc/*.h $(1)/usr/include/audio-ftm/
	$(CP) $(PKG_BUILD_DIR)/ar/config/sdxbaagha/ftm_test_config $(1)/etc/
endef

define Package/audio-ftm/install
	$(INSTALL_DIR) $(1)/etc/audio-ftm/IDP
	$(INSTALL_DIR) $(1)/usr/bin/
	$(CP) $(PKG_BUILD_DIR)/ar/src/mm_audio_ftm $(1)/usr/bin/
	$(CP) $(PKG_BUILD_DIR)/ar/config/sdxbaagha/ftm_test_config $(1)/etc/
endef

endif
$(eval $(call BuildPackage,audio-ftm))

