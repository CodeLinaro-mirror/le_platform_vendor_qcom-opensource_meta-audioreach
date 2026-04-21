inherit autotools pkgconfig

DESCRIPTION = "kvh2xml header"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/:"


SRC_URI = "file://vendor/qcom/opensource/audioreach-conf/qcom/"
S = "${WORKDIR}/vendor/qcom/opensource/audioreach-conf/qcom"

do_compile[noexec] = "1"
do_configure[noexec] = "1"

do_install:echo() {
    install -d ${D}${includedir}
    install -m 0644 ${S}/kvh2xml.h ${D}${includedir}/kvh2xml.h
    install -d ${D}${libdir}/pkgconfig
    sed -e "s|@prefix@|${prefix}|g" \
        -e "s|@exec_prefix@|${exec_prefix}|g" \
        -e "s|@libdir@|${libdir}|g" \
        -e "s|@includedir@|${includedir}|g" \
        -e "s|@VERSION@|1.0.0|g" \
        ${S}/kvh2xml.pc.in > ${D}${libdir}/pkgconfig/kvh2xml.pc
}

ALLOW_EMPTY:${PN} = "1"
