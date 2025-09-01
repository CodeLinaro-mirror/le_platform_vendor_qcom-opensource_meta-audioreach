include $(TOPDIR)/rules.mk

PKG_NAME:=pal
PKG_RELEASE:=1
PKG_LICENSE:=BSD-3-Clause
PKG_FIXUP:=autoreconf

LOCAL_SRC ?= $(TOPDIR)/src/vendor/qcom/opensource/arpal-lx/

include $(INCLUDE_DIR)/package.mk

define Package/pal
  SECTION:=AUDIO
  CATEGORY:=AUDIO
  MAINTAINER:=QTI MM Audio
  TITLE:=PAL
  DEPENDS:= +args +libexpat +glib2 +core-include +audio-route
  DEPENDS+= +agm +tinyalsa +tinycompress
  DEPENDS+= +media-headers +capiv2-headers +acdbdata
  DEPENDS+= +audio-memlogger +audio-memlogger-headers
  DEPENDS+= +vui-dmgr +audio-listen +audio-feature-stats
endef

define Package/pal/description
	PAL
endef

CONFIGURE_ARGS += \
	--with-openwrt=yes \
	--with-glib \
	--with-cutils=yes

TARGET_CFLAGS += \
	-DCARD_STATE_UNSUPPORTED \
	-DHAPTICS_UNSUPPORTED \
	-DFEATURE_IPQ_OPENWRT \
	-DVUI_UNSUPPORTED \
	-DBLUETOOTH_FEATURES_DISABLED \
	-DAUDIO_FEATURE_STATS_UNSUPPORTED \
	-DSOUND_TRIGGER_FEATURES_DISABLED \
	-DVENDOR_SKU=\\\"sdx\\\" \
	-DSOUNDDOSE_UNSUPPORTED \
	-I$(STAGING_DIR)//usr/include \
	-I$(STAGING_DIR)/usr/include/ar-osal \
	-I$(STAGING_DIR)/usr/include/ar-gsl/api \
	-I$(STAGING_DIR)/usr/include/ar_gsl/inc \
	-I$(STAGING_DIR)/usr/include/spf/api/modules/ \
	-I$(STAGING_DIR)/usr/include/spf/api/apm/ \
	-I$(STAGING_DIR)/usr/include/spf/api/ \
	-I$(STAGING_DIR)/usr/include/spf/api/ar_utils/ \
	-I$(STAGING_DIR)/usr/include/spf/api/vcpm/ \
	-I$(STAGING_DIR)/usr/include/agm/public \
	-I$(STAGING_DIR)/usr/include/agm/private \
	-I$(STAGING_DIR)/usr/include/agm-sw-binder-client \
	-I$(STAGING_DIR)/usr/include/cutils \
	-I$(STAGING_DIR)/usr/include/vui-interface \
	-I$(STAGING_DIR)/usr/include/audio-listen/ \
	-I$(STAGING_DIR)/usr/include/vui-dmgr/ \
	-I$(STAGING_DIR)/usr/include/audio-feature-stats/ \
	-I$(STAGING_DIR)/usr/include/audio_memlogger/ \
	-I$(STAGING_DIR)/usr/include/audio_memlogger_headers/ \
	-I$(TOPDIR)/src/audio/mm-audio-headers/acdbdata/ \
	-I$(TOPDIR)/src/frameworks/audio_route/include/ \
	-I$(LOCAL_SRC)/plugins/codecs/ \
	-I$(STAGING_DIR)/usr/include/audio_route/ \
	-I$(STAGING_DIR)/usr/include/glib-2.0/ \
	-I$(STAGING_DIR)/usr/include/capiv2_headers/ \
	-I$(STAGING_DIR)/usr/include/audio-listen/ \
	-I$(STAGING_DIR)/usr/include/audio-feature-stats/ \
	-I$(STAGING_DIR)/usr/include/vui-interfaces/ \
	-I$(STAGING_DIR)/usr/include/vui-dmgr/ \
	-I$(STAGING_DIR)/usr/include/system/audio_android_q/

define Build/Prepare
	mkdir -p $(PKG_BUILD_DIR)/
	$(CP) $(LOCAL_SRC)/* $(PKG_BUILD_DIR)/
endef

define Build/InstallDev
	$(INSTALL_DIR) $(STAGING_DIR)
	mkdir -p $(1)/usr/include/pal/
	mkdir -p $(1)/usr/lib
	mkdir -p $(1)/etc
	$(CP) $(PKG_BUILD_DIR)/*.h $(1)/usr/include/pal/
	$(CP) $(PKG_BUILD_DIR)/inc/*.h $(1)/usr/include/pal/
	$(CP) $(PKG_BUILD_DIR)/device/inc/ $(1)/usr/include/pal/
	$(CP) $(PKG_BUILD_DIR)/resource_manager/inc/ $(1)/usr/include/pal/
	$(CP) $(PKG_BUILD_DIR)/session/inc/ $(1)/usr/include/pal/
	$(CP) $(PKG_BUILD_DIR)/stream/inc/ $(1)/usr/include/pal/
	$(CP) $(PKG_BUILD_DIR)/utils/inc/ $(1)/usr/include/pal/
	$(CP) $(PKG_BUILD_DIR)/plugins/*/inc/ $(1)/usr/include/pal/

	$(CP) $(PKG_BUILD_DIR)/.libs/libpal.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/*/*/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/*/*/*/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/*/*/*/*/*/*/.libs/*.so $(1)/usr/lib/

	$(if $(filter sdx85,$(BOARD)),$(CP) ./files/sdxkova/* $(1)/etc)
	$(if $(filter sdxecho,$(BOARD)),$(CP) ./files/sdxecho/* $(1)/etc)
endef

define Package/pal/install
	$(INSTALL_DIR) $(1)/usr/lib
	$(INSTALL_DIR) $(1)/etc

	$(CP) $(PKG_BUILD_DIR)/.libs/libpal.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/*/*/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/*/*/*/.libs/*.so $(1)/usr/lib/
	$(CP) $(PKG_BUILD_DIR)/*/*/*/*/*/*/.libs/*.so $(1)/usr/lib/

	$(if $(filter sdx85,$(BOARD)),$(CP) ./files/sdxkova/* $(1)/etc)
	$(if $(filter sdxecho,$(BOARD)),$(CP) ./files/sdxecho/* $(1)/etc)
endef

$(eval $(call BuildPackage,pal))
