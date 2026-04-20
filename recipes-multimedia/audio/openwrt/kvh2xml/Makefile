include $(TOPDIR)/rules.mk

PKG_NAME:=kvh2xml
PKG_RELEASE:=1
PKG_LICENSE:=BSD-3-Clause-Clear
PKG_FIXUP:=autoreconf

LOCAL_SRC:=$(TOPDIR)/src/vendor/qcom/opensource/audioreach-conf/qcom

include $(INCLUDE_DIR)/package.mk

define Package/kvh2xml
  SECTION:=AUDIO
  CATEGORY:=AUDIO
  MAINTAINER:=QTI MM Audio
  TITLE:=kvh2xml
endef

define Package/kvh2xml/description
  kvh2xml
endef

define Build/Prepare
	mkdir -p $(PKG_BUILD_DIR)/
	$(CP) $(LOCAL_SRC)/* $(PKG_BUILD_DIR)/
endef

define Build/InstallDev
	mkdir -p  $(1)/usr/include/kvh2xml/
	mkdir -p  $(1)/usr/share/pkgconfig
	$(CP) $(PKG_BUILD_DIR)/kvh2xml.h $(1)/usr/include/kvh2xml/

	sed -e "s|@prefix@|${prefix}|g" \
	    -e "s|@exec_prefix@|${exec_prefix}|g" \
	    -e "s|@libdir@|${libdir}|g" \
	    -e "s|@includedir@|${includedir}|g" \
	    -e "s|@VERSION@|1.0.0|g" \
	    $(PKG_BUILD_DIR)/kvh2xml.pc.in > $(1)/usr/share/pkgconfig/kvh2xml.pc
endef

define Package/kvh2xml/install
	mkdir -p  $(1)/usr/include/kvh2xml/
	mkdir -p  $(1)/usr/share/pkgconfig
	$(CP) $(PKG_BUILD_DIR)/kvh2xml.h $(1)/usr/include/kvh2xml/

	sed -e "s|@prefix@|${prefix}|g" \
	    -e "s|@exec_prefix@|${exec_prefix}|g" \
	    -e "s|@libdir@|${libdir}|g" \
	    -e "s|@includedir@|${includedir}|g" \
	    -e "s|@VERSION@|1.0.0|g" \
	    $(PKG_BUILD_DIR)/kvh2xml.pc.in > $(1)/usr/share/pkgconfig/kvh2xml.pc
endef

$(eval $(call BuildPackage,kvh2xml))
