inherit autotools-brokensep pkgconfig

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

DESCRIPTION = "Audio FTM"

FILESPATH   =+ "${WORKSPACE}:"
SRC_URI     =  "file://vendor/qcom/opensource/audio_ftm/"

S = "${WORKDIR}/vendor/qcom/opensource/audio_ftm"

DEPENDS = "tinyalsa glib-2.0 qcom-agm qcom-kvh2xml qcom-args"

EXTRA_OECONF += " --with-glib --with-cutils"

do_install:append:echo() {
    install -d -m 0755 ${D}${sysconfdir}/
    install -d ${D}${includedir}/audio-ftm

    install -m 0644 ${S}/ar/config/sdx_target/* ${D}${sysconfdir}/
    install ${S}/ar/inc/*.h ${D}${includedir}/audio-ftm
}

do_install:append:qcm6490() {
    mkdir -p -m 0755 ${D}${sysconfdir}/
    install -m 0644 ${S}/ar/config/qcm6490/* ${D}${sysconfdir}/
}

FILES:${PN}-dbg  = "${libdir}/.debug/* ${bindir}/.debug/*"
FILES:${PN}      = "${libdir}/*.so ${libdir}/*.so.* ${sysconfdir}/* ${bindir}/* ${libdir}/pkgconfig/*"
FILES:${PN}-dev  = "${libdir}/*.la ${includedir}"
