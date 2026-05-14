SUMMARY = "AROSP"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=7a434440b651f4a472ca93716d01033a"


inherit autotools pkgconfig
FILESPATH =+ "${WORKSPACE}/:${THISDIR}/${PN}:"

SRC_URI = "file://audio/args/ \
           file://0001-args-gsl-conditional-adaptation-for-MDSP-PROC.patch"

S = "${WORKDIR}/audio/args"

DEPENDS = "glib-2.0 qcom-audio-kernel diag diag-router linux-kernel-qcom-headers"
EXTRA_OECONF = "--with-syslog --with-glib --without-dummy_diag \
                --with-audio_dma_support \
                --without-cutils --with-qcom \
                --without-ats_transport_tcp_ip"

CFLAGS = "-O1 -DMDSP_PROC \
          -I${STAGING_INCDIR}/audio-kernel/uapi/audio"

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"

PACKAGECONFIG ??= "qcom"
PACKAGECONFIG[qcom] = "--with-qcom, --without-qcom"

RRECOMMENDS:${PN} = "kernel-module-audio-pkt kernel-module-spf-core"

do_install_append(){
    install -d ${D}${libdir}/pkgconfig
    install -d ${D}${includedir}/acdb
    install -d ${D}${includedir}/ats
    install -d ${D}${includedir}/ar-util
    install -d ${D}${includedir}/ar-util/test
    install -d ${D}${includedir}/ar-osal
    install -d ${D}${includedir}/spf/api/apm
    install -d ${D}${includedir}/spf/api/asps
    install -d ${D}${includedir}/spf/api/ar_utils
    install -d ${D}${includedir}/spf/api/modules
    install -d ${D}${includedir}/spf/api/vcpm
    install -d ${D}${includedir}/ar-gsl/inc
    install -d ${D}${includedir}/ar-gsl/api
    install -d ${D}${includedir}/ar-gsl/hw_rsc_api
    install -d ${D}${includedir}/ar-gsl/rtc_api
    install -d ${D}${includedir}/gpr

    cp -r ${S}/acdb/inc/*.h ${D}${includedir}/acdb/
    cp -r ${S}/acdb/api/*.h ${D}${includedir}/acdb/

    cp -r ${S}/acdb/ats/inc/*.h ${D}${includedir}/ats/
    cp -r ${S}/acdb/ats/api/*.h ${D}${includedir}/ats/
    cp -r ${S}/acdb/ats/transports/diag/linux/actp/inc/*.h ${D}${includedir}/ats/
    cp -r ${S}/acdb/ats/transports/diag/linux/audtp/inc/*.h ${D}${includedir}/ats/
    cp -r ${S}/acdb/ats/online/common/inc/*.h ${D}${includedir}/ats/
    cp -r ${S}/acdb/ats/rtc/common/inc/*.h ${D}${includedir}/ats/
    cp -r ${S}/acdb/ats/fts/common/inc/*.h ${D}${includedir}/ats/
    cp -r ${S}/acdb/ats/mcs/common/api/*.h ${D}${includedir}/ats/
    cp -r ${S}/acdb/ats/mcs/common/inc/*.h ${D}${includedir}/ats/
    cp -r ${S}/acdb/ats/adie/common/inc/*.h ${D}${includedir}/ats/

    cp -r ${S}/acdb/ats/transports/tcpip/linux/inc/*.h ${D}${includedir}/ats/
    cp -r ${S}/ar_util/api/*.h ${D}${includedir}/ar-util/
    cp -r ${S}/ar_util/test/inc/*.h ${D}${includedir}/ar-util/test/
    cp -r ${S}/ar_osal/api/*.h ${D}${includedir}/ar-osal/
    cp -r ${S}/spf/api/apm/*.h ${D}${includedir}/spf/api/apm
    cp -r ${S}/spf/api/asps/*.h ${D}${includedir}/spf/api/asps
    cp -r ${S}/spf/api/ar_utils/*.h ${D}${includedir}/spf/api/ar_utils
    cp -r ${S}/spf/api/modules/*.h ${D}${includedir}/spf/api/modules
    cp -r ${S}/spf/api/vcpm/*.h ${D}${includedir}/spf/api/vcpm
    cp -r ${S}/gsl/inc/*.h ${D}${includedir}/ar-gsl/inc
    cp -r ${S}/gsl/api/*.h ${D}${includedir}/ar-gsl/api
    cp -r ${S}/gsl/hw_rsc_api/*.h ${D}${includedir}/ar-gsl/hw_rsc_api
    cp -r ${S}/gsl/rtc_api/*.h ${D}${includedir}/ar-gsl/rtc_api
    cp -r ${S}/gpr/api/*.h ${D}${includedir}/gpr/
    cp -r ${S}/gpr/core/inc/*.h ${D}${includedir}/gpr/
    cp -r ${S}/gpr/datalinks/gpr_lx/inc/*.h ${D}${includedir}/gpr/
    cp -r ${S}/gpr/ext/logging/inc/*.h ${D}${includedir}/gpr/
    cp -r ${S}/gpr/ext/dynamic_allocation/inc/*.h ${D}${includedir}/gpr/

    cp -r ${B}/spf/spf.pc ${D}${libdir}/pkgconfig/
    cp -r ${B}/acdb/acdb.pc ${D}${libdir}/pkgconfig/
    cp -r ${B}/ar_osal/ar_osal.pc ${D}${libdir}/pkgconfig/
    cp -r ${B}/ar_util/ar_util.pc ${D}${libdir}/pkgconfig/
    cp -r ${B}/gpr/gpr.pc ${D}${libdir}/pkgconfig/
    cp -r ${B}/gsl/gsl.pc ${D}${libdir}/pkgconfig/
    cp -r ${B}/acdb/ats/ats.pc ${D}${libdir}/pkgconfig/
}
