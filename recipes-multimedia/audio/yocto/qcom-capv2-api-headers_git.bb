inherit autotools pkgconfig

DESCRIPTION = "capi-v2 headers installation"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM += "file://capi_v2.h;beginline=5;endline=7;md5=06bf0e8eb0de4341e9e02a94e9ae5930"

FILESPATH =+ "${WORKSPACE}/:"
SRC_URI = "file://audio/opensource/mm-audio-headers/capiv2_api"

S = "${UNPACKDIR}/audio/opensource/mm-audio-headers/capiv2_api"

#do_compile[noexec] = "1"

#ALLOW_EMPTY:${PN} = "1"

