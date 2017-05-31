SUMMARY = "devmon media automounting script"
HOMEPAGE = "https://raw.githubusercontent.com/IgnorantGuru/udevil/master/src/devmon"

LICENSE = "GPLv3"
LIC_FILES_CHKSUM = "file://${WORKDIR}/devmon;beginline=6;endline=6;md5=eb5f34eb27c7ec03fbd7289b3f72f01b"

RDEPENDS_${PN} = "bash"

SRC_URI = "file://devmon \
           ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', 'file://devmon.service', '', d)} \
          "

inherit systemd

do_install() {
    mkdir -p ${D}${sbindir}
    install -m 0755 ${WORKDIR}/devmon ${D}/${sbindir}/devmon

    mkdir -p ${D}${systemd_user_unitdir}
    install -m 0644 ${WORKDIR}/devmon.service ${D}${systemd_user_unitdir}/devmon.service

    mkdir -p ${D}/etc/systemd/user/default.target.wants
    ln -sf ${systemd_user_unitdir}/devmon.service ${D}/etc/systemd/user/default.target.wants/devmon.service
}

FILES_${PN} += " \
    ${sbindir}/devmon \
    ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', '${systemd_user_unitdir}/devmon.service', '', d)} \
    "
