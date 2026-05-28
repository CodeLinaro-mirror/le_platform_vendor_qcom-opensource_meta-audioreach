inherit module pkgconfig

DESCRIPTION = "QTI Audio drivers"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=801f80980d171dd6425610833a22dbe6"

PR = "r0"

FILESPATH =+ "${WORKSPACE}:"
SRC_URI = "file://vendor/qcom/opensource/audio-kernel/"

S = "${UNPACKDIR}/vendor/qcom/opensource/audio-kernel"

AUDIO_INCS = "-I${S} -I${S}/include -I${S}/include/uapi -I${S}/include/uapi/audio"
EXTRA_OEMAKE += "TARGET_SUPPORT=${BASEMACHINE}"
EXTRA_OEMAKE += "EXTRA_CFLAGS='${AUDIO_INCS}'"

FILES:${PN} += "${nonarch_base_libdir}/modules/${KERNEL_VERSION}/extra/*"
FILES:${PN} += "${sysconfdir}/*"

do_install() {
    install -d ${D}${includedir}/audio-kernel/
    cp -r ${S}/include/* ${D}${includedir}/audio-kernel/
    install -d ${D}${nonarch_base_libdir}/modules/${KERNEL_VERSION}/extra/*
    for i in $(find ${UNPACKDIR}/vendor/qcom/opensource/audio-kernel/. -name "*.ko"); do
    install -m 0755 ${i} ${D}/${nonarch_base_libdir}/modules/${KERNEL_VERSION}/extra/*
    done
    rm -fr ${D}/${nonarch_base_libdir}/modules/${KERNEL_VERSION}/extra/*/asoc
    rm -fr ${D}/${nonarch_base_libdir}/modules/${KERNEL_VERSION}/extra/*dsp
    rm -fr ${D}/${nonarch_base_libdir}/modules/${KERNEL_VERSION}/extra/*ipc
    rm -fr ${D}/${nonarch_base_libdir}/modules/${KERNEL_VERSION}/extra/*soc
}
# The inherit of module.bbclass will automatically name module packages with
# kernel-module-" prefix as required by the oe-core build environment. Also it
# replaces '_' with '-' in the module name.

RPROVIDES:${PN} += "kernel-module-spf-core-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-audio-pkt-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-audio-prm-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-audpkt-ion-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-gpr-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-adsp-loader-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-apr-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-machine-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-native-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-pinctrl-wcd-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-platform-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-q6-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-q6-notifier-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-stub-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-snd-event-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-wcd-core-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-msm-cdc-pinctrl-dlkm-${KERNEL_VERSION}"

FILES:${PN}-dev += "${includedir}/audio-kernel"
