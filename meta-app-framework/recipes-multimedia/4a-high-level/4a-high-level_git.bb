SUMMARY     = "AGL Audio High"
DESCRIPTION = "AGL Audio High Level API"
HOMEPAGE    = "https://github.com/Audiokinetic-Automotive/afb-audiohighlevel.git"
SECTION     = "apps"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = "gitsm://github.com/Audiokinetic-Automotive/afb-audiohighlevel.git;protocol=https;branch=fulup-dev"
SRCREV = "${AUTOREV}"

PV = "0.1+git${SRCPV}"
S  = "${WORKDIR}/git"

inherit cmake aglwgt pkgconfig

DEPENDS_append = " alsa-lib json-c systemd af-binder glib-2.0"
