DESCRIPTION      = "QTI Audio devicetree"
LICENSE          = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

inherit module deploy

PR = "r0"

FILESPATH   =+ "${WORKSPACE}:"
SRC_URI = "file://vendor/qcom/opensource/audio-devicetree/"

S = "${UNPACKDIR}/vendor/qcom/opensource/audio-devicetree"

DTC := "${KBUILD_OUTPUT}/scripts/dtc/dtc"
KERNEL_INCLUDE := "${STAGING_KERNEL_DIR}/include/"
EXTRA_OEMAKE += "DTC='${DTC}' KERNEL_INCLUDE='${KERNEL_INCLUDE}'"
EXTRA_OEMAKE += "TARGET_SUPPORT=${BASEMACHINE}"

PARALLEL_MAKE = "-j1"
RM_WORK_EXCLUDE += "${PN}"

do_compile() {
    oe_runmake ${EXTRA_OEMAKE} sa535m-audio
}

do_install() {
    :
}

do_deploy() {
    install -d ${DEPLOYDIR}/tech_dtbs
    install -m 0644 \
    ${UNPACKDIR}/vendor/qcom/opensource/audio-devicetree/*.dtbo \
    ${DEPLOYDIR}/tech_dtbs
}

addtask do_deploy after do_install
