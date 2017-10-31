SUMMARY     = "Low Level Alsa Binding"
DESCRIPTION = "Low Level Alsa Binding for (4A) AGL Audio Advanced Agent"
HOMEPAGE    = "https://github.com/fulup-bzh/alsa-4a.git"
SECTION     = "apps"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = "gitsm://github.com/fulup-bzh/alsa-4a.git;protocol=https;branch=master"
SRCREV = "${AUTOREV}"

PV = "0.1+git${SRCPV}"
S  = "${WORKDIR}/git"

DEPENDS_append = " alsa-lib json-c systemd af-binder"

inherit cmake pkgconfig

INSTALL_PREFIX = "/opt"

EXTRA_OECMAKE = "-DCMAKE_INSTALL_PREFIX=${INSTALL_PREFIX}"

FILES_${PN} += "${INSTALL_PREFIX}/4a-alsa-core"
FILES_${PN} += "${INSTALL_PREFIX}/lib"
