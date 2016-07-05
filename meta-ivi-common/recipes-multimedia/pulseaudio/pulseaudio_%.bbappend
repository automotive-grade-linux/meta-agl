FILESEXTRAPATHS_append := ":${THISDIR}/${PN}"

SRC_URI_append = "\
    file://pulseaudio.service \
    "

inherit useradd systemd

GROUPADD_PARAM_${PN}-server_append = "; -r pulse-access"

SYSTEMD_PACKAGES = "${PN}-server"
SYSTEMD_SERVICE_${PN}-server = "pulseaudio.service"

do_install_append() {
    # Install systemd unit files
    if ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', 'true', 'false', d)}; then
        install -m 644 -p -D ${WORKDIR}/pulseaudio.service ${D}${systemd_system_unitdir}/pulseaudio.service
    fi
}
