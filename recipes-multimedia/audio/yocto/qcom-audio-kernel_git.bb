inherit module pkgconfig

DESCRIPTION = "QTI Audio drivers"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=801f80980d171dd6425610833a22dbe6"

PR = "r0"

FILESPATH =+ "${WORKSPACE}:"
SRC_URI = "file://vendor/qcom/opensource/audio-kernel/"

S = "${WORKDIR}/vendor/qcom/opensource/audio-kernel"

EXTRA_OEMAKE += "M="${S}"  \
		 TARGET_SUPPORT=${BASEMACHINE}"

FILES:${PN} += "${nonarch_base_libdir}/modules/audio/*"
FILES:${PN} += "${sysconfdir}/*"

do_install() {
    install -d ${D}${sysconfdir}/modprobe.d
    install -d ${D}${includedir}/audio-kernel/
    cp -r ${S}/include/* ${D}${includedir}/audio-kernel/
    install -d ${D}${nonarch_base_libdir}/modules/audio/asoc
    install -d ${D}${nonarch_base_libdir}/modules/audio/soc
    install -d ${D}${nonarch_base_libdir}/modules/audio/dsp
    install -d ${D}${nonarch_base_libdir}/modules/audio/ipc
    install -d ${D}${nonarch_base_libdir}/modules/audio/asoc/codecs
    install -d ${D}${nonarch_base_libdir}/modules/audio/asoc/codecs/wcd934x

    install -m 0755 ${S}/asoc/*.ko ${D}/${nonarch_base_libdir}/modules/audio/asoc/
    install -m 0755 ${S}/soc/*.ko ${D}/${nonarch_base_libdir}/modules/audio/soc/
    install -m 0755 ${S}/dsp/*.ko ${D}/${nonarch_base_libdir}/modules/audio/dsp/
    install -m 0755 ${S}/ipc/*.ko ${D}/${nonarch_base_libdir}/modules/audio/ipc/
    install -m 0755 ${S}/asoc/codecs/*.ko ${D}/${nonarch_base_libdir}/modules/audio/asoc/codecs/
    install -m 0755 ${S}/asoc/codecs/wcd934x/*.ko ${D}/${nonarch_base_libdir}/modules/audio/asoc/codecs/wcd934x/

    cat > ${D}${sysconfdir}/modprobe.d/disable-audio-autoload.conf << EOF
install spf-core-dlkm /bin/false
install audio-pkt-dlkm /bin/false
install audio-prm-dlkm /bin/false
install audpkt-ion-dlkm /bin/false
install gpr-dlkm /bin/false
install adsp-loader-dlkm /bin/false
install apr-dlkm /bin/false
install machine-dlkm /bin/false
install native-dlkm /bin/false
install pinctrl-wcd-dlkm /bin/false
install platform-dlkm /bin/false
install q6-dlkm /bin/false
install q6-notifier-dlkm /bin/false
install stub-dlkm /bin/false
install snd-event-dlkm /bin/false
install wcd-core-dlkm /bin/false
install mbhc-dlkm /bin/false
install wcd9xxx-dlkm /bin/false
install wcd934x-dlkm /bin/false
install wsa881x-dlkm /bin/false
install swr-dlkm /bin/false
install swr-ctrl-dlkm /bin/false
EOF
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
RPROVIDES:${PN} += "kernel-module-mbhc-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-wcd9xxx-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-wcd934x-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-wsa881x-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-swr-dlkm-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-swr-ctrl-dlkm-${KERNEL_VERSION}"
