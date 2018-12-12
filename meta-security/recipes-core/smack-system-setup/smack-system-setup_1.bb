DESCRIPTION = "setup of a system using smack"
LICENSE = "GPLv2"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/GPL-2.0;md5=801f80980d171dd6425610833a22dbe6"

SRC_URI = "\
  file://55-udev-smack-default.rules \
  file://systemd-journald.service.conf \
  file://systemd-tmpfiles-setup.service.conf \
  file://tmp.mount.conf \
"

RDEPENDS_${PN}_append_with-lsm-smack = " smack"

put_file() {
    install -Dm0644 ${WORKDIR}/$1 ${D}$2
}

put_sysd_smack() {
    put_file $1.conf ${systemd_unitdir}/system/$1.d/smack.conf
}

put_udev_rule() {
    put_file $1 ${sysconfdir}/udev/rules.d/$1
}

do_install_append_with-lsm-smack() {
    put_sysd_smack systemd-tmpfiles-setup.service
    put_sysd_smack systemd-journald.service
    put_sysd_smack tmp.mount
    put_udev_rule  55-udev-smack-default.rules
}

FILES_${PN} += "${systemd_unitdir}"
