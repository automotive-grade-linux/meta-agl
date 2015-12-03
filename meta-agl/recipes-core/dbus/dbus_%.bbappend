FILESEXTRAPATHS_append := ":${THISDIR}/${PN}"

SRC_URI_append = "file://dbus.service \
                  file://dbus.socket \
                  file://dbus_env.conf \
                 "

# ${systemd_unitdir} doesn't work correctly for 'systemctl [--user|--global] enable/disable'
#inherit systemd

do_install_append() {
    if ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', 'true', 'false', d)}; then
        install -p -D ${WORKDIR}/dbus.service ${D}/usr/lib/systemd/user/dbus.service
        install -p -D ${WORKDIR}/dbus.socket ${D}/usr/lib/systemd/user/dbus.socket
        install -p -D ${WORKDIR}/dbus_env.conf ${D}/usr/lib/systemd/system/user@.service.d/dbus_env.conf

        mkdir -p ${D}/etc/systemd/user/default.target.wants/
        ln -sf /usr/lib/systemd/user/dbus.socket ${D}/etc/systemd/user/default.target.wants/dbus.socket
    fi
}

FILES_${PN} += " \
    ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', '/usr/lib/systemd/user/dbus.*', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', '/usr/lib/systemd/system/user@.service.d/dbus_env.conf', '', d)} \
    "

