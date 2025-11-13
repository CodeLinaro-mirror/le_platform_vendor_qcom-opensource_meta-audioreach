include $(TOPDIR)/rules.mk

PKG_NAME:=tinyalsa
PKG_RELEASE:=1
PKG_LICENSE:=BSD-3-Clause

PKG_SOURCE_PROTO:=git
PKG_SOURCE_URL:=https://git.codelinaro.org/clo/le/platform/external/tinyalsa.git
PKG_SOURCE_VERSION:=f78ed25aced2dfea743867b8205a787bfb091340
PKG_MIRROR_HASH:=13347d24b44a880bc2fa6e0c8e2f3b7c86f704006ca3444ad8c05e1c6909bb08

include $(INCLUDE_DIR)/package.mk
include $(INCLUDE_DIR)/cmake.mk

define Package/tinyalsa
   SECTION:=AUDIO
   CATEGORY:=AUDIO
   TITLE:=TINYALSA
   DEPENDS:= +libcutils +glib2 +libutils
endef

define Package/tinyalsa/description
	Tinyalsa Library
endef

CONFIGURE_ARGS += \
	--with-openwrt \
	--with-glib

TARGET_CFLAGS += \
	-DFEATURE_IPQ_OPENWRT \
	-DTINYALSA_USES_PLUGINS=1

define Build/InstallDev
	$(INSTALL_DIR) $(STAGING_DIR)
	mkdir -p $(1)/usr/include
	mkdir -p $(1)/usr/include/tinyalsa
	mkdir -p $(1)/usr/lib
	mkdir -p $(1)/usr/bin
	$(CP) $(PKG_BUILD_DIR)/ipkg-install/usr/include/tinyalsa/*.h $(1)/usr/include/tinyalsa
	$(CP) $(PKG_BUILD_DIR)/src/*.h $(1)/usr/include/tinyalsa
	$(CP) $(PKG_BUILD_DIR)/ipkg-install/usr/lib/* $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/ipkg-install/usr/bin/* $(1)/usr/bin/
endef

define Package/tinyalsa/install
	$(INSTALL_DIR) $(1)/usr/bin/
	$(INSTALL_DIR) $(1)/usr/lib/
	$(INSTALL_BIN) $(PKG_BUILD_DIR)/ipkg-install/usr/bin/* $(1)/usr/bin/
	$(CP) $(PKG_BUILD_DIR)/ipkg-install/usr/lib/* $(1)/usr/lib/
endef

$(eval $(call BuildPackage,tinyalsa))
