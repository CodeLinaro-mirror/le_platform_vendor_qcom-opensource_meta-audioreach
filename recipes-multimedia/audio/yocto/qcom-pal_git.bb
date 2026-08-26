inherit autotools pkgconfig systemd

DESCRIPTION = "pal"
SECTION = "multimedia"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

FILESPATH =+ "${WORKSPACE}/:"

ADSPRPCD_AUDIOPD_SERVICE ?= "adsprpcd_audiopd.service"
ADSPRPCD_AUDIOPD_SERVICE:sa535m = ""

SRC_URI  = "file://vendor/qcom/opensource/arpal-lx/ \
            ${@'file://%s' % d.getVar('ADSPRPCD_AUDIOPD_SERVICE') if d.getVar('ADSPRPCD_AUDIOPD_SERVICE') else ''}"

S = "${UNPACKDIR}/vendor/qcom/opensource/arpal-lx"

DEPENDS = "liblog tinyalsa tinycompress qcom-agm qcom-kvh2xml qcom-audioroute qcom-pal-headers"

EXTRA_OECONF += " --with-glib --with-syslog=yes ac_cv_func_strlcpy=yes --with-telematics=yes --with-cutils=yes --with-agm_ipc=yes"

SYSTEMD_SERVICE:${PN} += "${ADSPRPCD_AUDIOPD_SERVICE}"

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"

do_install:append () {
    if [ -n "${ADSPRPCD_AUDIOPD_SERVICE}" ]; then
        install -d ${D}${systemd_system_unitdir}
        install -m 0644 ${UNPACKDIR}/${ADSPRPCD_AUDIOPD_SERVICE} ${D}${systemd_system_unitdir}
    fi
}

FILES:${PN} += "${libdir}/*.so ${libdir}/pkgconfig/ ${systemd_unitdir}/system/* ${sysconfdir}/* ${bindir}/*"
FILES:${PN}-dev = "${libdir}/*.la ${includedir}"
