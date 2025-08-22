SUMMARY = "QCOM Audio Package Group"

LICENSE = "BSD-3-Clause"

PACKAGE_ARCH = "${SOC_ARCH}"

inherit packagegroup

PROVIDES = "${PACKAGES}"

PACKAGES = "${PN}"


RDEPENDS:${PN}:append:qcom-custom-bsp = ' \
    tinyalsa \
    tinycompress \
    qcom-agm \
    qcom-args \
    qcom-audioroute \
    qcom-pal \
    qcom-acdbdata \
    qcom-audio-node \
    qcom-kvh2xml \
    audiodlkm \
    audiodevicetree \
    catf \
'
