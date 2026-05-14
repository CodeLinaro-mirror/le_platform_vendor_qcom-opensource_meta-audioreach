include $(TOPDIR)/rules.mk

PKG_NAME:=agm
PKG_RELEASE:=1
PKG_LICENSE:=BSD-3-Clause
PKG_FIXUP:=autoreconf

LOCAL_SRC ?= $(TOPDIR)/src/vendor/qcom/opensource/agm/

include $(INCLUDE_DIR)/package.mk

define Package/agm
  SECTION:=AUDIO
  CATEGORY:=AUDIO
  MAINTAINER:=QTI MM Audio
  TITLE:=AGM
  DEPENDS:= +glib2 +binder +core-include +libcutils +libcutils
  DEPENDS+= +args +acdbdata +audio-memlogger  +audio-log-utils +audio-utils
  DEPENDS+= +tinyalsa +tinycompress
endef

define Package/agm/description
  AGM
endef

CONFIGURE_ARGS += --with-glib \
	--without-cutils \
	--with-armemlog \
	--with-no-ipc=no \
	--with-ipc-dbus=no \
	--with-ipc-swbinder=yes \
	--with-basemachine=sdxkova

TARGET_CFLAGS += \
	-DFEATURE_IPQ_OPENWRT \
	-DCARD_STATE_UNSUPPORTED \
	-DCARD_DEF_FILE_NATIVE=\\\"/etc/card-defs.xml\\\" \
	-I$(STAGING_DIR)/usr/include/ \
	-I$(STAGING_DIR)/usr/include/glib-2.0/ \
	-I$(STAGING_DIR)/usr/include/ats/ \
	-I$(STAGING_DIR)/usr/include/spf/api/modules/ \
	-I$(STAGING_DIR)/usr/include/spf/api/apm/ \
	-I$(STAGING_DIR)/usr/include/spf/api/ar_utils/ \
	-I$(STAGING_DIR)/usr/include/spf/api/vcpm/ \
	-I$(STAGING_DIR)/usr/include/ar-osal \
	-I$(STAGING_DIR)/usr/include/ar-gsl/api \
	-I$(STAGING_DIR)/usr/include/ar_gsl/inc \
	-I$(STAGING_DIR)/usr/include/audio-log-utils \
	-I$(STAGING_DIR)/usr/include/audio_memlogger \
	-I$(TOPDIR)/src/audio/mm-audio-headers/acdbdata \
	-I$(STAGING_DIR)/usr/include/audio_memlogger_headers


define Build/Prepare
	mkdir -p $(PKG_BUILD_DIR)/
	$(CP) $(LOCAL_SRC)/* $(PKG_BUILD_DIR)/
endef

AGM_IPC_DIR := $(PKG_BUILD_DIR)/ipc/SwBinders

define Build/InstallDev
	$(INSTALL_DIR) $(STAGING_DIR)
	mkdir -p $(1)/usr/share/pkgconfig
	mkdir -p $(1)/usr/lib/
	mkdir -p $(1)/usr/bin/
	mkdir -p $(1)/usr/include/sndparser/
	mkdir -p $(1)/usr/include/agm/public
	mkdir -p $(1)/usr/include/agm/private
	mkdir -p $(1)/usr/include/agm-sw-binder-server/

	$(CP) $(PKG_BUILD_DIR)/snd_parser/inc/*.h $(1)/usr/include/sndparser/
	$(CP) $(PKG_BUILD_DIR)/service/inc/private/* $(1)/usr/include/agm/private/
	$(CP) $(PKG_BUILD_DIR)/service/inc/public/*  $(1)/usr/include/agm/public/
	$(CP) $(PKG_BUILD_DIR)/snd_parser/.libs/libsndcardparser.so* $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/snd_parser/sndparser.pc $(1)/usr/share/pkgconfig

	$(CP) $(PKG_BUILD_DIR)/service/.libs/libagm.so* $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/service/agm.pc $(1)/usr/share/pkgconfig

	$(CP) $(AGM_IPC_DIR)/agm_server/inc/*.h $(1)/usr/include/agm-sw-binder-server/
	$(CP) $(AGM_IPC_DIR)/agm_server/.libs/libagmserverwrapper.so* $(1)/usr/lib/
	$(CP) $(AGM_IPC_DIR)/agm_server/.libs/libagmproxy.so* $(1)/usr/lib/
	$(INSTALL_BIN) $(AGM_IPC_DIR)/agm_server/.libs/agm_server $(1)/usr/bin/
	$(CP) $(AGM_IPC_DIR)/agm_server/agmserver.pc $(1)/usr/share/pkgconfig

	$(CP) $(AGM_IPC_DIR)/agm_client/.libs/libagmclientwrapper.so* $(1)/usr/lib/
	$(CP) $(AGM_IPC_DIR)/agm_client/agmclient.pc $(1)/usr/share/pkgconfig

	$(CP) $(PKG_BUILD_DIR)/plugins/tinyalsa/.libs/*.so* $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/plugins/tinyalsa/agmplugin.pc $(1)/usr/share/pkgconfig
endef

define Package/agm/install
	$(INSTALL_DIR) $(1)/usr/lib
	$(INSTALL_DIR) $(1)/usr/bin
	$(INSTALL_DIR) $(1)/etc/
	$(INSTALL_DIR) $(1)/etc/init.d
	$(INSTALL_DIR) $(1)/etc/capabilities

	$(CP) $(PKG_BUILD_DIR)/service/.libs/libagm.so* $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/plugins/tinyalsa/.libs/*.so* $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/snd_parser/.libs/libsndcardparser.so* $(1)/usr/lib/
	$(CP) $(AGM_IPC_DIR)/agm_server/.libs/libagmproxy.so* $(1)/usr/lib/
	$(CP) $(AGM_IPC_DIR)/agm_server/.libs/libagmserverwrapper.so* $(1)/usr/lib/
	$(CP) $(AGM_IPC_DIR)/agm_client/.libs/libagmclientwrapper.so* $(1)/usr/lib/
	$(INSTALL_BIN) $(AGM_IPC_DIR)/agm_server/.libs/agm_server $(1)/usr/bin/

	$(INSTALL_DATA) ./files/card-defs.xml $(1)/etc/
	$(INSTALL_BIN) ./files/agm_server.init $(1)/etc/init.d
	$(INSTALL_DATA) ./files/agm_server.json $(1)/etc/capabilities
endef

$(eval $(call BuildPackage,agm))
