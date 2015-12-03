# Disable everything but the roygalty-free formats
PACKAGECONFIG = "ogg flac wave m3u pls jpeg png"

FILESEXTRAPATHS_prepend := "${THISDIR}/files:"

SRC_URI += "file://lightmediascanner.service"

# ${systemd_unitdir} doesn't work correctly for 'systemctl [--user|--global] enable/disable'
#inherit systemd

do_install_append() {
       # Install LMS systemd service
       if ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', 'true', 'false', d)}; then
              install -p -D ${WORKDIR}/lightmediascanner.service ${D}/usr/lib/systemd/user/lightmediascanner.service
              mkdir -p ${D}/etc/systemd/user/default.target.wants/
              ln -sf /usr/lib/systemd/user/lightmediascanner.service ${D}/etc/systemd/user/dbus-org.lightmediascanner.service
              ln -sf /usr/lib/systemd/user/lightmediascanner.service ${D}/etc/systemd/user/default.target.wants/lightmediascanner.service
       fi
}

FILES_${PN} += " \
    ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', '/usr/lib/systemd/user/*', '', d)} \
    "
