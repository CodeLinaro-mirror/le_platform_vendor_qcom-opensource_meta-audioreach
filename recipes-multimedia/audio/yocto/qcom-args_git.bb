SUMMARY = "AROSP"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

inherit autotools pkgconfig

FILESPATH =+ "${WORKSPACE}/:"
SRC_URI = "file://vendor/qcom/opensource/args/"

S = "${UNPACKDIR}/vendor/qcom/opensource/args"

DEPENDS = "glib-2.0 virtual/kernel diag diag-router audiodlkm"

RDEPENDS:${PN} = "glib-2.0 diag diag-router"

EXTRA_OECONF += " --with-syslog --with-glib --with-dummy_diag=no --with-ats_transport_tcp_ip=no --with-audio_dma_support --with-modem_ssr_support ac_cv_func_strlcpy=yes"

CFLAGS += "-DMDSP_PROC"
CFLAGS += " \
    -I${RECIPE_SYSROOT}/usr/include/audio-kernel/uapi/audio \
    -I${RECIPE_SYSROOT}${includedir}/audio-kernel \
    -I${RECIPE_SYSROOT}${includedir} \
    -I${RECIPE_SYSROOT}/usr/include/diag \
"

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"

PACKAGECONFIG ??= "qcom"
PACKAGECONFIG[qcom] = "--with-qcom, --without-qcom"

RRECOMMENDS:${PN} = " \
   kernel-module-audio-pkt \
   kernel-module-spf-core"
