SUMMARY     = "Simple Sample HAL"
DESCRIPTION = "Simple Sample HAL for AGL Advance Audio Architecture"
HOMEPAGE    = "https://github.com/fulup-bzh/hal-sample-4a.git"
SECTION     = "apps"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = "gitsm://github.com/fulup-bzh/hal-sample-4a.git;protocol=https;branch=master"

SRC_URI_append = " file://asound.conf.template"

SRCREV = "${AUTOREV}"

PV = "0.1+git${SRCPV}"
S  = "${WORKDIR}/git"

DEPENDS_append = " alsa-lib json-c systemd af-binder"

inherit cmake pkgconfig

INSTALL_PREFIX = "${prefix}"
EXTRA_OECMAKE_append = " -DCMAKE_INSTALL_PREFIX=${INSTALL_PREFIX}"

AUDIO_DEV_NAME ?= "Speakers"
AUDIO_DEV_NAME_ID ?= "usb-audio"

EXTRA_OECMAKE_m3ulcb_append = " -DHAL_RCAR-M3=1"
AUDIO_DEV_NAME_m3ulcb ?= "M3-Speakers"
AUDIO_DEV_NAME_ID_m3ulcb ?= "rsnddai0ak4613h"

do_install_append () {
    install -d ${D}/${sysconfdir}
    install -m 0755 ${WORKDIR}/asound.conf.template ${D}/${sysconfdir}/asound.conf
    sed -i "s|@AUDIO_DEV_NAME@|${AUDIO_DEV_NAME}|g" ${D}/${sysconfdir}/asound.conf
    sed -i "s|@AUDIO_DEV_NAME_ID@|${AUDIO_DEV_NAME_ID}|g" ${D}/${sysconfdir}/asound.conf
}

FILES_${PN}-dev += "${INSTALL_PREFIX}/afb-aaaa/htdocs"
FILES_${PN} += "${INSTALL_PREFIX}/afb-aaaa"	
FILES_${PN} += "${INSTALL_PREFIX}/lib"
