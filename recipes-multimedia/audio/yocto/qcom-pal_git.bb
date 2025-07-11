inherit autotools pkgconfig systemd

DESCRIPTION = "pal"
SECTION = "multimedia"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM += "file://Pal.cpp;beginline=31;endline=32;md5=5352735f69fcae102651eae3705fccc1 \
                     file://inc/PalDefs.h;beginline=30;endline=31;md5=5139d3b7406dc3acb86795bb2ac91c28"

FILESPATH =+ "${WORKSPACE}/:"
SRC_URI  = "file://audio/opensource/arpal-lx/ \
            file://adsprpcd_audiopd.service"

S = "${UNPACKDIR}/audio/opensource/arpal-lx"

DEPENDS = "tinyalsa tinycompress qcom-agm qcom-kvh2xml qcom-audioroute dspservices-headers qcom-pal-headers qcom-capv2-api-headers"

EXTRA_OECONF += " --with-glib --with-syslog --with-qli ac_cv_func_strlcpy=yes"

SYSTEMD_SERVICE:${PN} += "adsprpcd_audiopd.service"

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"

do_install:append () {
    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/adsprpcd_audiopd.service ${D}${systemd_system_unitdir}
    install -d ${D}${systemd_system_unitdir}/multi-user.target.wants/
    ln -sf ${systemd_system_unitdir}/adsprpcd_audiopd.service \
           ${D}${systemd_system_unitdir}/multi-user.target.wants/adsprpcd_audiopd.service
}

FILES:${PN} += "${libdir}/*.so ${libdir}/pkgconfig/ ${systemd_unitdir}/system/* ${sysconfdir}/* ${bindir}/*"
FILES:${PN}-dev = "${libdir}/*.la ${includedir}"
