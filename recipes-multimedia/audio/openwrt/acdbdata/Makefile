include $(TOPDIR)/rules.mk

PKG_NAME:=acdbdata
PKG_RELEASE:=1
PKG_LICENSE:=BSD-3-Clause-Clear
PKG_FIXUP:=autoreconf

AR_CONF_SRC:=$(TOPDIR)/src/vendor/qcom/opensource/audioreach-conf
LOCAL_SRC:=$(TOPDIR)/src/vendor/qcom/opensource/audioreach-conf/ar-acdb/acdbdata

include $(INCLUDE_DIR)/package.mk

define Package/acdbdata
  SECTION:=AUDIO
  CATEGORY:=AUDIO
  MAINTAINER:=QTI MM Audio
  TITLE:=ACDBDATA
endef

define Package/acdbdata/description
  ACDBDATA
endef

CONFIGURE_ARGS += --with-openwrt

TARGET_CFLAGS += -DFEATURE_IPQ_OPENWRT

define Build/Prepare
	mkdir -p $(PKG_BUILD_DIR)/
	$(CP) $(LOCAL_SRC)/* $(PKG_BUILD_DIR)/
	$(CP) -pr $(AR_CONF_SRC)/acdbdata $(PKG_BUILD_DIR)/
endef

define Build/InstallDev
	$(INSTALL_DIR) $(STAGING_DIR)
	mkdir -p $(1)/usr/include/acdbdata/
	mkdir -p $(1)/etc/acdbdata/sdx_tavil/
	mkdir -p $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/.libs/libacdbdata.so* $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/sdx_target/acdb_cal.acdb $(1)/etc/acdbdata/sdx_tavil/ && \
	$(CP) $(PKG_BUILD_DIR)/sdx_target/workspaceFile.qwsp $(1)/etc/acdbdata/sdx_tavil/)
endef

define Package/acdbdata/install
	$(INSTALL_DIR) $(1)/usr/lib/
	$(INSTALL_DIR) $(1)/etc/acdbdata/sdx_tavil/
	$(INSTALL_DIR) $(1)/data/audio/delta
	$(CP) $(PKG_BUILD_DIR)/.libs/libacdbdata.so* $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/sdx_target/acdb_cal.acdb $(1)/etc/acdbdata/sdx_tavil/ && \
	$(CP) $(PKG_BUILD_DIR)/sdx_target/workspaceFile.qwsp $(1)/etc/acdbdata/sdx_tavil/)
endef

$(eval $(call BuildPackage,acdbdata))

