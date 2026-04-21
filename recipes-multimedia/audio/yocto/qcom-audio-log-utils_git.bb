inherit autotools pkgconfig

SUMMARY = "Qualcomm Audio Log Utils"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM += "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/:"

SRC_URI = "file://audio/audio-utils/audio-log-utils/"
S = "${WORKDIR}/audio/audio-utils/audio-log-utils"

DEPENDS = "expat liblog libcutils libutils glib-2.0"

do_install_append(){
    bbnote "Verifying do_compile_append ran for audio_log_utils"
    install -d ${D}${includedir}/audio-log-utils

    cp -r ${S}/inc/*.h ${D}${includedir}/audio-log-utils/
}


SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"

