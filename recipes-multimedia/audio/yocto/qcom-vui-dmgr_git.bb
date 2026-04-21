inherit autotools pkgconfig systemd

DESCRIPTION = "vui-dmgr"
SECTION = "multimedia"

LICENSE = "BSD-3-Clause"

LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

FILESPATH =+ "${WORKSPACE}/:"
SRC_URI  = "file://audio/mm-audio-headers/vui-dmgr/"

S = "${WORKDIR}/audio/mm-audio-headers/vui-dmgr"

do_compile[noexec] = "1"
ALLOW_EMPTY:${PN} = "1"

do_install:append () {
    install -d ${D}${includedir}/vui-dmgr
    cp -r ${S}/*.h ${D}${includedir}/vui-dmgr/
}

