SUMMARY = "AGM for AROSP"

LICENSE = "BSD-3-Clause & BSD-3-Clause-Clear & LGPL-2.1-only"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/BSD-3-Clause;md5=550794465ba0ec5312d6919e203a55f9 \
                    file://${COREBASE}/meta/files/common-licenses/LGPL-2.1-only;md5=1a6d268fd218675ffea8be556788b780"

inherit autotools pkgconfig

FILESPATH =+ "${WORKSPACE}/:${THISDIR}/${PN}"

SRC_URI = "file://vendor/qcom/opensource/agm/ \
file://sdx_target/card-defs.xml \
file://sdx_target/agm_server.service"

S = "${WORKDIR}/vendor/qcom/opensource/agm"

DEPENDS = "glib-2.0 expat binder audio-utils"
DEPENDS += "qcom-args qcom-kvh2xml qcom-audio-log-utils qcom-audio-memlogger"
DEPENDS += "tinyalsa tinycompress"

EXTRA_OECONF = "--with-glib --with-armemlog"
EXTRA_OECONF += "--with-no-ipc=no --with-ipc-dbus=no --with-ipc-swbinder=yes"

CFLAGS = '-D_FORTIFY_SOURCE=2 -DCARD_STATE_UNSUPPORTED -DCARD_DEF_FILE_NATIVE=\\"/etc/card-defs.xml\\"'
CFLAGS += '-I${STAGING_INCDIR} \
-I${STAGING_INCDIR}/ats \
-I${STAGING_INCDIR}/spf/api/modules/ \
-I${STAGING_INCDIR}/spf/api/apm/ \
-I${STAGING_INCDIR}/spf/api/ar_utils/ \
-I${STAGING_INCDIR}/spf/api/vcpm/ \
-I${STAGING_INCDIR}/ar-osal \
-I${STAGING_INCDIR}/ar-gsl/api \
-I${STAGING_INCDIR}/ar-gsl/inc \
-I${STAGING_INCDIR}/audio-log-utils \
-I${STAGING_INCDIR}/audio_memlogger_headers'

SYSTEMD_SERVICE:${PN} = "agm_server.service"
SYSTEMD_AUTO_ENABLE = "enable"

do_install_append(){
    install -d ${D}${libdir}/pkgconfig
    install -d ${D}${includedir}/sndparser
    install -d ${D}${includedir}/agm/public
    install -d ${D}${includedir}/agm/private
    install -d ${D}${includedir}/agm-sw-binder-server
    install -d ${D}${sysconfdir}
    install -d ${D}${systemd_unitdir}/system/multi-user.target.wants/

    cp -r ${S}/snd_parser/inc/*.h ${D}${includedir}/sndparser/
    cp -r ${S}/service/inc/private/* ${D}${includedir}/agm/private/
    cp -r ${S}/service/inc/public/*  ${D}${includedir}/agm/public/
    cp -r ${S}/ipc/SwBinders/agm_server/inc/*.h ${D}${includedir}/agm-sw-binder-server/

    cp -r ${B}/snd_parser/sndparser.pc ${D}${libdir}/pkgconfig/
    cp -r ${B}/service/agm.pc ${D}${libdir}/pkgconfig/
    cp -r ${B}/ipc/SwBinders/agm_server/agmserver.pc ${D}${libdir}/pkgconfig/
    cp -r ${B}/ipc/SwBinders/agm_client/agmclient.pc ${D}${libdir}/pkgconfig/
    cp -r ${B}/plugins/tinyalsa/agmplugin.pc ${D}${libdir}/pkgconfig/

    install -m 0755 ${WORKDIR}/sdx_target/card-defs.xml ${D}${sysconfdir}/
    install -m 0644 ${WORKDIR}/sdx_target/agm_server.service \
		-D ${D}${systemd_unitdir}/system/agm_server.service

    ln -sf ${systemd_unitdir}/system/agm_server.service \
		${D}${systemd_unitdir}/system/multi-user.target.wants/agm_server.service

}

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"

FILES:${PN} += "${libdir}/*.so ${libdir}/pkgconfig/ ${systemd_unitdir}/system/* ${sysconfdir}/* ${bindir}/*"
FILES:${PN}-dev = "${libdir}/*.la ${includedir}"
