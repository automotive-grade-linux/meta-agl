SUMMARY = "AGL Login manager"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/COPYING.MIT;md5=3da9cfbcb788c80a0384361b4de20420"

require include/agl-graphical.inc

SRC_URI += " \
    file://agl-user_tmpfiles.conf \
    file://user-config.service \
    file://user-config.path \
"

do_install_append() {
    install -d ${D}${sysconfdir}/tmpfiles.d
    install -Dm755 ${WORKDIR}/agl-user_tmpfiles.conf ${D}/${libdir}/tmpfiles.d/agl-user.conf

    install -d ${D}${systemd_user_unitdir}
    install -d ${D}${sysconfdir}/systemd/user/default.target.wants
    install -m 0644 ${WORKDIR}/user-config.service ${D}${systemd_user_unitdir}
    install -m 0644 ${WORKDIR}/user-config.path ${D}${systemd_user_unitdir}

    install -d ${D}${sysconfdir}/systemd/system/multi-user.target.wants/
    ln -sf ${systemd_system_unitdir}/user@.service ${D}${sysconfdir}/systemd/system/multi-user.target.wants/user@1000.service
    ln -sf ${systemd_system_unitdir}/user@.service ${D}${sysconfdir}/systemd/system/multi-user.target.wants/user@1001.service
    
    install -d ${D}${sysconfdir}/systemd/user/default.target.wants
    ln -sf ${systemd_user_unitdir}/user-config.path ${D}${sysconfdir}/systemd/user/default.target.wants
    
    sed -e 's,@DISPLAY_XDG_RUNTIME_DIR@,${XDG_RUNTIME_DIR},g' \
        -i ${D}${systemd_user_unitdir}/user-config.service
    sed -e 's,@DISPLAY_XDG_RUNTIME_DIR@,${XDG_RUNTIME_DIR},g' \
        -i ${D}${systemd_user_unitdir}/user-config.path
}


FILES_${PN} += "${libdir}/tmpfiles.d/*.conf"

FILES_${PN} += "${systemd_user_unitdir}/*"
FILES_${PN} += "${sysconfdir}/systemd/user/default.target.wants/*"
FILES_${PN} += "${sysconfdir}/systemd/system/multi-user.target.wants/*"
