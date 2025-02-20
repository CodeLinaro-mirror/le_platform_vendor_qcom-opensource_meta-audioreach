inherit autotools pkgconfig

DESCRIPTION = "capi-v2 headers installation"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM += "file://capiv2_api/capi_v2.h;beginline=30;endline=31;md5=cd3bda22acdbce80accc82bc10e1da57"

FILESPATH =+ "${WORKSPACE}/:"
SRC_URI = "file://audio/opensource/mm-audio-headers/capiv2_api"

S = "${WORKDIR}/audio/opensource/mm-audio-headers/capiv2_api"

do_compile[noexec] = "1"

ALLOW_EMPTY:${PN} = "1"

