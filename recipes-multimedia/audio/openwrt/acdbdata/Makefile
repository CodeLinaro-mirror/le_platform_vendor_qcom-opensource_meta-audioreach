include $(TOPDIR)/rules.mk

PKG_NAME:=acdbdata
PKG_RELEASE:=1
PKG_LICENSE:=BSD-3-Clause-Clear
PKG_FIXUP:=autoreconf

LOCAL_SRC:=$(TOPDIR)/src/vendor/qcom/opensource/audioreach-conf/
ACDB_SRC_DIR:=qcom/mbb/sdx_target/acdbdata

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

CONFIGURE_ARGS += --with-openwrt \
		  --sysconfdir=$(TARGET_SYSCONFDIR) \
		  --with-qcom

TARGET_SYSCONFDIR:=/etc/acdbdata/sdx_tavil

TARGET_CFLAGS += -DFEATURE_IPQ_OPENWRT

define Build/Prepare
	mkdir -p $(PKG_BUILD_DIR)/
	$(CP) $(LOCAL_SRC)/* $(PKG_BUILD_DIR)/
endef

define Build/InstallDev
	$(INSTALL_DIR) $(1)/usr/include/acdbdata/
	$(CP) $(PKG_BUILD_DIR)/qcom/kvh2xml.h $(1)/usr/include/acdbdata/
endef

define Package/acdbdata/install
	$(INSTALL_DIR) $(1)/$(TARGET_SYSCONFDIR)
	$(CP) $(PKG_BUILD_DIR)/$(ACDB_SRC_DIR)/* $(1)/$(TARGET_SYSCONFDIR)
endef

$(eval $(call BuildPackage,acdbdata))

