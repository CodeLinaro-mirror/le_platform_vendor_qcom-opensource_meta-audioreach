inherit autotools

DESCRIPTION = "audio node rules"
LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

SRC_URI = "file://audio-node.rules"
SRC_URI += "file://${BASEMACHINE}/"

do_compile[noexec] = "1"

S = "${WORKDIR}"

SYSTEMD_SERVICE:${PN} += "init_audio.service"

do_install() {
        install -m 0644 ${S}/audio-node.rules -D ${D}${nonarch_base_libdir}/udev/rules.d/audio-node.rules
		install -m 0644 ${S}/${BASEMACHINE}/init_audio.service -D ${D}${systemd_unitdir}/system/init_audio.service
		install -d ${D}/${systemd_unitdir}/system/sysinit.target.wants
		install -d ${D}${sysconfdir}/initscripts
		install -m 0555 ${WORKDIR}/${BASEMACHINE}/start_audio_le ${D}${sysconfdir}/initscripts
		ln -sf ${systemd_unitdir}/system/init_audio.service ${D}${systemd_unitdir}/system/sysinit.target.wants/init_audio.service

}

FILES:${PN}  += "${libdir}/systemd \
                 ${systemd_unitdir}/* \
                 ${nonarch_base_libdir}/udev/* \
                 ${sysconfdir}/initscripts/ \
                 /etc/initscripts/start_audio_le"
