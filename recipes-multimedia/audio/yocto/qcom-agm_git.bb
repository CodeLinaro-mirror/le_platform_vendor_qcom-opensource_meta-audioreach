SUMMARY = "AGM for AROSP"

LICENSE = "BSD-3-Clause & LGPL-2.1-only"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/BSD-3-Clause;md5=550794465ba0ec5312d6919e203a55f9 \
                    file://${COREBASE}/meta/files/common-licenses/LGPL-2.1-only;md5=1a6d268fd218675ffea8be556788b780"

inherit autotools pkgconfig systemd

FILESPATH =+ "${WORKSPACE}/:"
SRC_URI = "file://vendor/qcom/opensource/agm/"
SRC_URI += "file://${BASEMACHINE}/agm_binder_server.service"

S = "${UNPACKDIR}/vendor/qcom/opensource/agm"

SYSTEMD_SERVICE:${PN} += "agm_binder_server.service"

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"

FILES:${PN} += "${libdir}/*.so ${libdir}/pkgconfig/ ${systemd_unitdir}/system/* ${sysconfdir}/* ${bindir}/*"
FILES:${PN}-dev = "${libdir}/*.la ${includedir}"

do_install:append () {
    install -m 0644 ${UNPACKDIR}/${BASEMACHINE}/agm_binder_server.service -D ${D}${systemd_unitdir}/system/agm_binder_server.service
}

DEPENDS = "glib-2.0 qcom-kvh2xml tinyalsa tinycompress qcom-args expat binder"
EXTRA_OECONF += "--with-glib --with-syslog --with-ipc-swbinder=yes --with-telematics=yes"
