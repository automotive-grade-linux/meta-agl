SUMMARY     = "AGL Audio High"
DESCRIPTION = "AGL Audio High Level API"
HOMEPAGE    = "https://gerrit.automotivelinux.org/gerrit/#/admin/projects/apps/agl-service-audio-4a"
SECTION     = "apps"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = "gitsm://gerrit.automotivelinux.org/gerrit/apps/agl-service-audio-4a;protocol=https;branch=${AGL_BRANCH} \
           file://afm-api-ws-ahl-4a.socket \
           file://afm-service-agl-service-audio-4a.service \
           "

SRCREV = "${AUTOREV}"

PV = "0.1"
S  = "${WORKDIR}/git"

inherit afb-system-cmake

DEPENDS += "glib-2.0"

do_install_append () {
    #Use a systemd service  file for debug 
    install -d ${D}/${systemd_user_unitdir}
    install -m 0755 ${WORKDIR}/afm-service-agl-service-audio-4a.service  ${D}/${systemd_user_unitdir}/afm-service-agl-service-audio-4a.service
    install -m 0755 ${WORKDIR}/afm-api-ws-ahl-4a.socket ${D}/${systemd_user_unitdir}/afm-api-ws-ahl-4a.socket
    
    install -d ${D}/${systemd_user_unitdir}/default.target.wants
    install -d ${D}/${systemd_user_unitdir}/sockets.target.wants
    
    ln -sf ../afm-service-agl-service-audio-4a.service ${D}/${systemd_user_unitdir}/default.target.wants
    ln -sf ../afm-api-ws-ahl-4a.socket ${D}/${systemd_user_unitdir}/sockets.target.wants
}

FILES_${PN}-dev += "${INSTALL_PREFIX}/${PN}/htdocs"

FILES_${PN} += "${INSTALL_PREFIX}/${PN}/*"
FILES_${PN} += "${systemd_user_unitdir}/*"
