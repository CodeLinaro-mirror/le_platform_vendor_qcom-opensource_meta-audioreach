inherit autotools pkgconfig

SUMMARY = "Qualcomm Audio Memlogger"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM += "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/:"

SRC_URI = "file://audio/audio-utils/audio_memlogger/"
S = "${WORKDIR}/audio/audio-utils/audio_memlogger"

DEPENDS = "qcom-args expat"

do_install_append(){
    bbnote "Verifying do_compile_append ran for qcom_audio_memlogger"
    install -d ${D}${libdir}/pkgconfig
    install -d ${D}${includedir}/audio_memlogger_headers

    cp -r ${S}/armemlog/inc/*.h ${D}${includedir}/audio_memlogger_headers/
    cp -r ${B}/audio_memlogger.pc ${D}${libdir}/pkgconfig/
}

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"

