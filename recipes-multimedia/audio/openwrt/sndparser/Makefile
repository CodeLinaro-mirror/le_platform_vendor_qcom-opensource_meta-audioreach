include $(TOPDIR)/rules.mk

PKG_NAME:=sndparser
PKG_RELEASE:=1
PKG_LICENSE:=BSD-3-Clause
PKG_FIXUP:=autoreconf

LOCAL_SRC ?= $(TOPDIR)/src/vendor/qcom/opensource/agm/snd_parser/

include $(INCLUDE_DIR)/package.mk

define Package/sndparser
  SECTION:=AUDIO
  CATEGORY:=AUDIO
  MAINTAINER:=QTI MM Audio
  TITLE:=SNDPARSER
  DEPENDS:= +glib2 +core-include +libexpat
endef

define Package/sndparser/description
  SNDPARSER
endef

CONFIGURE_ARGS += \
	--with-openwrt

TARGET_CFLAGS += \
	-DFEATURE_IPQ_OPENWRT \
	-I$(STAGING_DIR)/usr/include/ \
	-I$(STAGING_DIR)/usr/include/glib-2.0/

define Build/Prepare
	mkdir -p $(PKG_BUILD_DIR)/
	$(CP) $(LOCAL_SRC)/* $(PKG_BUILD_DIR)/
	$(CP) $(LOCAL_SRC)/../service/inc/public/agm $(PKG_BUILD_DIR)/inc
endef

define Build/InstallDev
	$(INSTALL_DIR) $(STAGING_DIR)
	mkdir -p $(1)/usr/include/sndparser/
	mkdir -p $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/inc/*.h $(1)/usr/include/sndparser/
	$(CP) $(PKG_BUILD_DIR)/.libs/libsndcardparser.so* $(1)/usr/lib/
endef

define Package/sndparser/install
	$(INSTALL_DIR) $(1)/usr/lib
	$(CP) $(PKG_BUILD_DIR)/.libs/libsndcardparser.so* $(1)/usr/lib
endef

$(eval $(call BuildPackage,sndparser))
