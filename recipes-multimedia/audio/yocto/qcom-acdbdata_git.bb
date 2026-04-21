inherit autotools pkgconfig

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

DESCRIPTION = "Audio Calibration Library"

FILESPATH   =+ "${WORKSPACE}/:"

SRC_URI = "file://vendor/qcom/opensource/audioreach-conf/"
S = "${WORKDIR}/vendor/qcom/opensource/audioreach-conf"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install:echo() {
    install -d -m 0777 ${D}${sysconfdir}/acdbdata
    install -d -m 0755 ${D}${sysconfdir}/acdbdata/sdx_tavil
    install -m 0644 ${S}/qcom/mbb/sdx_target/acdbdata/acdb_cal.acdb \
        ${D}${sysconfdir}/acdbdata/sdx_tavil/acdb_cal.acdb
    install -m 0644 ${S}/qcom/mbb/sdx_target/acdbdata/workspaceFile.qwsp \
        ${D}${sysconfdir}/acdbdata/sdx_tavil/workspaceFile.qwsp
}

DEPENDS = "qcom-kvh2xml"
SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"
