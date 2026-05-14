inherit autotools systemd

LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

DESCRIPTION = "audio node rules"
LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

FILESPATH =+ "${WORKSPACE}/:${THISDIR}/${PN}:"

SRC_URI = "file://sdx_target/start_audio_le \
file://sdx_target/msm-audio-node.rules \
file://sdx_target/init_audio.service"

S = "${WORKDIR}"

SYSTEMD_SERVICE:${PN} = "init_audio.service"
do_compile[noexec] = "1"

do_install(){
	install -m 0555 ${S}/sdx_target/start_audio_le -D ${D}${sysconfdir}/initscripts/start_audio_le
	install -m 0644 ${S}/sdx_target/msm-audio-node.rules -D ${D}${sysconfdir}/udev/rules.d/msm-audio-node.rules
	install -m 0644 ${S}/sdx_target/init_audio.service -D ${D}${systemd_unitdir}/system/init_audio.service
}

FILES:${PN} += "${nonarch_base_libdir}/udev/rules.d"
FILES:${PN}:append = " ${sysconfdir}/udev/rules.d \
			${systemd_unitdir}/system \
			${sysconfdir}/initscripts"
