SUMMARY = "AGL Login manager"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/COPYING.MIT;md5=3da9cfbcb788c80a0384361b4de20420"

require include/agl-graphical.inc

SRC_URI += " \
    file://user-config.service \
    file://user-config.path \
    file://agl-user-session.pamd \
    file://agl-user-session@.service \
"

LOGIN_USER_UID ??="1000 1001"

do_install_append() {

    install -d ${D}${sysconfdir}/pam.d/
    install -m 0644 ${WORKDIR}/agl-user-session.pamd ${D}${sysconfdir}/pam.d/agl-user-session
    
    install -d ${D}${systemd_user_unitdir}
    install -d ${D}${libdir}/systemd/user/default.target.wants
    install -m 0644 ${WORKDIR}/user-config.service ${D}${systemd_user_unitdir}
    install -m 0644 ${WORKDIR}/user-config.path ${D}${systemd_user_unitdir}

    install -d ${D}${systemd_unitdir}/system/
    install -d ${D}${systemd_unitdir}/system/multi-user.target.wants/
    install -m 0644 ${WORKDIR}/agl-user-session@.service ${D}${systemd_unitdir}/system/
    
    for USER_UID in ${LOGIN_USER_UID};do
        ln -sf ${systemd_system_unitdir}/agl-user-session@.service ${D}${systemd_unitdir}/system/multi-user.target.wants/agl-user-session@${USER_UID}.service;
    done
    
    install -d ${D}${sysconfdir}/systemd/user/default.target.wants
    ln -sf ${systemd_user_unitdir}/user-config.path ${D}${libdir}/systemd/user/default.target.wants

    sed -e 's,@DISPLAY_XDG_RUNTIME_DIR@,${XDG_RUNTIME_DIR},g' \
        -i ${D}${systemd_user_unitdir}/user-config.service
    sed -e 's,@DISPLAY_XDG_RUNTIME_DIR@,${XDG_RUNTIME_DIR},g' \
        -i ${D}${systemd_user_unitdir}/user-config.path
}

FILES_${PN} += "${sysconfdir}/pam.d/agl-user-session"
FILES_${PN} += "${systemd_user_unitdir}/*"
FILES_${PN} += "${libdir}/systemd/user/default.target.wants/*"
FILES_${PN} += "${systemd_unitdir}/system/agl-user-session@.service"
FILES_${PN} += "${systemd_unitdir}/system/multi-user.target.wants/*"
