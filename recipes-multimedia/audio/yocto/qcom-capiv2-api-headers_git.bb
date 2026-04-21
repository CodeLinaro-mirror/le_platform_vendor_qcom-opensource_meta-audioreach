inherit autotools pkgconfig

DESCRIPTION = "capi-v2 headers installation"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=7a434440b651f4a472ca93716d01033a"


FILESPATH =+ "${WORKSPACE}/:"

SRC_URI = "file://audio/mm-audio-headers/capiv2_api"
S = "${WORKDIR}/audio/mm-audio-headers/capiv2_api"


do_compile[noexec] = "1"
ALLOW_EMPTY:${PN} = "1"

do_install:append:echo () {
    install -d ${D}${libdir}/pkgconfig
    install -d ${D}${includedir}/capiv2_headers

    cp -r ${S}/*.h ${D}${includedir}/capiv2_headers/
    cp -r ${B}/capiv2-api-headers.pc ${D}${libdir}/pkgconfig/
}
