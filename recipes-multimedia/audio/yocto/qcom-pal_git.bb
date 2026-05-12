inherit autotools pkgconfig systemd

DESCRIPTION = "pal"
SECTION = "multimedia"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"


FILESPATH =+ "${WORKSPACE}/:${THISDIR}/${PN}:"

SRC_URI = "file://vendor/qcom/opensource/arpal-lx/ \
file://adsprpcd_audiopd.service \
file://sdx_target"

S = "${WORKDIR}/vendor/qcom/opensource/arpal-lx"

DEPENDS = "glib-2.0 expat audio-route liblog"
DEPENDS += "qcom-args qcom-agm qcom-kvh2xml qcom-audio-memlogger"
DEPENDS += "qcom-vui-dmgr qcom-audio-listen qcom-audio-feature-stats  qcom-capiv2-api-headers"
DEPENDS += "tinyalsa tinycompress"

EXTRA_OECONF = "--with-openwrt=yes --with-glib --with-cutils=yes"

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"

CPPFLAGS = '-DVENDOR_SKU=\\"sdx\\"'

CPPFLAGS += '-DCARD_STATE_UNSUPPORTED \
-DHAPTICS_UNSUPPORTED \
-DFEATURE_IPQ_OPENWRT \
-DVUI_UNSUPPORTED \
-DBLUETOOTH_FEATURES_DISABLED \
-DAUDIO_FEATURE_STATS_UNSUPPORTED \
-DSOUND_TRIGGER_FEATURES_DISABLED \
-DSOUNDDOSE_UNSUPPORTED \
-DUVVOICECUE_FEATURES_DISABLED'

#-DPAL_MEMLOG_UNSUPPORTED

CPPFLAGS += '-I${STAGING_INCDIR} \
-I${STAGING_INCDIR}/audio_route \
-I${STAGING_INCDIR}/ar-osal \
-I${STAGING_INCDIR}/ar-gsl/api \
-I${STAGING_INCDIR}/ar-gsl/inc \
-I${STAGING_INCDIR}/spf/api/ \
-I${STAGING_INCDIR}/spf/api/modules/ \
-I${STAGING_INCDIR}/spf/api/apm/ \
-I${STAGING_INCDIR}/spf/api/asps \
-I${STAGING_INCDIR}/spf/api/ar_utils/ \
-I${STAGING_INCDIR}/spf/api/vcpm/ \
-I${STAGING_INCDIR}/agm/public/ \
-I${STAGING_INCDIR}/agm/private/ \
-I${STAGING_INCDIR}/agm-sw-binder-server/ \
-I${STAGING_INCDIR}/capiv2_headers \
-I${STAGING_INCDIR}/vui-interface/ \
-I${STAGING_INCDIR}/audio-log-utils \
-I${STAGING_INCDIR}/audio-listen/ \
-I${STAGING_INCDIR}/audio-feature-stats/ \
-I${STAGING_INCDIR}/vui-dmgr/ \
-I${STAGING_INCDIR}/audio_memlogger \
-I${STAGING_INCDIR}/audio_memlogger_headers \
-I${S}/plugins/codecs'

do_install:append() {
    install -d ${D}${sysconfdir}
    install -d ${D}${includedir}/pal

    cp ${S}/*.h ${D}${includedir}/pal/
    cp ${S}/inc/*.h ${D}${includedir}/pal/
    cp ${S}/device/inc/*.h ${D}${includedir}/pal/
    cp ${S}/resource_manager/inc/*.h ${D}${includedir}/pal/
    cp ${S}/session/inc/*.h ${D}${includedir}/pal/
    cp ${S}/stream/inc/*.h ${D}${includedir}/pal/
    cp ${S}/utils/inc/*.h ${D}${includedir}/pal/
    cp ${S}/plugins/*/inc/*.h ${D}${includedir}/pal/

    install -m 0755 ${WORKDIR}/sdx_target/* ${D}${sysconfdir}/
}

FILES:${PN} += "${libdir}/*.so* ${sysconfdir}/* "
FILES:${PN}-dev = "${libdir}/*.la ${includedir} ${libdir}/pkgconfig/"