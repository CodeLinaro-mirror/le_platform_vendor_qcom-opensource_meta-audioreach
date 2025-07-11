inherit autotools pkgconfig

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://sva_intf/src/SVAInterface.cpp;beginline=31;endline=32;md5=c83ea7207cf32b515967896ac7a5f0bc"

DESCRIPTION = "VUI Interface plugin"

FILESPATH  =+ "${WORKSPACE}:"
SRC_URI    =  "file://audio/opensource/arpal-lx/plugins/vui_interface"

S = "${UNPACKDIR}/audio/opensource/arpal-lx/plugins/vui_interface"

DEPENDS = "qcom-pal-headers qcom-kvh2xml qcom-vui-interface-header qcom-args"

EXTRA_OECONF += " --with-glib"

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"
