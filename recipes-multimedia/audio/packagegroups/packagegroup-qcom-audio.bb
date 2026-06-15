SUMMARY = "QCOM Audio Package Group"

LICENSE = "BSD-3-Clause"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

PROVIDES = "${PACKAGES}"

PACKAGES = "${PN}"

RDEPENDS:${PN}:append:echo = " \
    qcom-audio-kernel \
    qcom-audio-devicetree \
    qcom-args \
    qcom-agm \
    qcom-pal \
    tinyalsa \
    tinycompress \
    qcom-acdbdata \
    qcom-audio-node \
    qcom-audio-ftm \
    qcom-audio-feature-stats \
    qcom-audio-listen \
    qcom-audio-log-utils \
    qcom-audio-memlogger \
    qcom-vui-dmgr \
    qcom-capiv2-api-headers \
    qcom-kvh2xml \
"
