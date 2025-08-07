inherit autotools pkgconfig

DESCRIPTION = "capi-v2 headers installation"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/:"
SRC_URI = "file://vendor/qcom/proprietary/mm-audio-headers/capiv2_api/"

S = "${WORKDIR}/vendor/qcom/proprietary/mm-audio-headers/capiv2_api"
