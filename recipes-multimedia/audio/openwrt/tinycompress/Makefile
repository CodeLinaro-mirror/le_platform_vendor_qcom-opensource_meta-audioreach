include $(TOPDIR)/rules.mk

PKG_NAME:=tinycompress
PKG_RELEASE:=1
PKG_LICENSE:=BSD-3-Clause | LGPL-2.1
PKG_FIXUP:=autoreconf

PKG_SOURCE_PROTO:=git
PKG_SOURCE_URL:=https://github.com/alsa-project/tinycompress.git
PKG_SOURCE_VERSION:=e98e500873c9c4fdd752d1c85b6116da426a8a70
PKG_MIRROR_HASH:=00481685503d23e03d9831c6bcbaa3a0c528d486bd748728dd1b93a5885350e8

include $(INCLUDE_DIR)/package.mk

define Package/tinycompress
   SECTION:=AUDIO
   CATEGORY:=AUDIO
   TITLE:=TINYCOMPRESS
   DEPENDS:= +libcutils +glib2
endef

define Package/tinycompress/description
	TinyCompress Library
endef

CONFIGURE_ARGS += \
	--with-openwrt \
	--with-glib

TARGET_CFLAGS += \
	-DFEATURE_IPQ_OPENWRT

define Build/InstallDev
	$(INSTALL_DIR) $(STAGING_DIR)
	mkdir -p $(1)/usr/include
	mkdir -p $(1)/usr/include/tinycompress
	mkdir -p $(1)/usr/lib
	$(CP) $(PKG_BUILD_DIR)/include/sound/*.h $(1)/usr/include/tinycompress
	$(CP) $(PKG_BUILD_DIR)/include/tinycompress/*.h $(1)/usr/include/tinycompress
	$(CP) $(PKG_BUILD_DIR)/src/lib/.libs/* $(1)/usr/lib/
endef

define Package/tinycompress/install
	$(INSTALL_DIR) $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/src/lib/.libs/* $(1)/usr/lib/
endef

$(eval $(call BuildPackage,tinycompress))
