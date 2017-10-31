SUMMARY     = "Low Level Alsa Binding"
DESCRIPTION = "Low Level Alsa Binding for (4A) AGL Audio Advanced Agent"
HOMEPAGE    = "https://gerrit.automotivelinux.org/gerrit/#/admin/projects/src/4a-alsa-core"
SECTION     = "apps"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = "gitsm://gerrit.automotivelinux.org/gerrit/src/4a-alsa-core;protocol=https;branch=master"
SRCREV = "${AUTOREV}"

PV = "0.1+git${SRCPV}"
S  = "${WORKDIR}/git"

DEPENDS_append = " alsa-lib json-c systemd af-binder"

inherit cmake pkgconfig

INSTALL_PREFIX = "${prefix}"

EXTRA_OECMAKE = "-DCMAKE_INSTALL_PREFIX=${INSTALL_PREFIX}"

FILES_${PN}-dev += "${INSTALL_PREFIX}/4a-alsa-core/htdocs"

FILES_${PN} += "${INSTALL_PREFIX}/4a-alsa-core"
FILES_${PN} += "${INSTALL_PREFIX}/lib"
