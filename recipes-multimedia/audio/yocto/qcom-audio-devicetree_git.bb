DESCRIPTION      = "QTI Audio devicetree"
LICENSE          = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

inherit module deploy

PR = "r0"

FILESPATH   =+ "${WORKSPACE}:"
SRC_URI = "file://vendor/qcom/opensource/audio-devicetree/"

S = "${WORKDIR}/vendor/qcom/opensource/audio-devicetree"

DTC := "${KBUILD_OUTPUT}/scripts/dtc/dtc"
KERNEL_INCLUDE := "${STAGING_KERNEL_DIR}/include/"
AUDIO_KERNEL_ROOT := "${STAGING_INCDIR}/audio-kernel"
EXTRA_OEMAKE += "DTC='${DTC}' KERNEL_INCLUDE='${KERNEL_INCLUDE}' AUDIO_KERNEL_ROOT='${AUDIO_KERNEL_ROOT}'"
EXTRA_OEMAKE += "M=${S}"
EXTRA_OEMAKE += "TARGET_SUPPORT=${BASEMACHINE}"

DEPENDS += "qcom-audio-kernel"

PARALLEL_MAKE = "-j1"
RM_WORK_EXCLUDE += "${PN}"

do_compile() {
    # Create stub OpenWRT include files so Makefile's include directives
    # (include $(TOPDIR)/rules.mk, include $(INCLUDE_DIR)/kernel.mk) resolve
    # harmlessly in the Yocto context. CC, DTC, and KERNEL_INCLUDE are already
    # provided via EXTRA_OEMAKE so the stubs need no content.
    install -d ${WORKDIR}/openwrt-stub/include
    touch ${WORKDIR}/openwrt-stub/rules.mk
    touch ${WORKDIR}/openwrt-stub/include/kernel.mk

    ${MAKE} -C ${S} ${EXTRA_OEMAKE} \
        TOPDIR=${WORKDIR}/openwrt-stub \
        INCLUDE_DIR=${WORKDIR}/openwrt-stub/include \
        ${BASEMACHINE}-audio
}

do_install() {
    :
}

do_deploy() {
    install -d ${DEPLOYDIR}/tech_dtbs
    install -m 0644 \
    ${WORKDIR}/vendor/qcom/opensource/audio-devicetree/*.dtbo \
    ${DEPLOYDIR}/tech_dtbs
}

addtask do_deploy after do_install
