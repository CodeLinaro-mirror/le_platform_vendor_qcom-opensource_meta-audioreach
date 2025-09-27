inherit autotools pkgconfig

DESCRIPTION = "vui-interface header"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM += "file://VoiceUIInterface.h;beginline=9;endline=11;md5=6e81219b9da09d37472d59042b06a623"

FILESPATH =+ "${WORKSPACE}/:"
SRC_URI = "file://audio/opensource/arpal-lx/plugins/vui_interface/api/vui-interface/"

S = "${UNPACKDIR}/audio/opensource/arpal-lx/plugins/vui_interface/api/vui-interface"

do_compile[noexec] = "1"

ALLOW_EMPTY:${PN} = "1"
