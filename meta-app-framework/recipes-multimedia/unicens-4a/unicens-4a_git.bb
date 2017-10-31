SUMMARY     = "Most Unicens Binding"
DESCRIPTION = "Most Unicens Binding for AGL Audio-4A architecture"
HOMEPAGE    = "https://github.com/fulup-bzh/unicens-4a.git"
SECTION     = "apps"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = "gitsm://github.com/fulup-bzh/unicens-4a.git;protocol=https;branch=master"
SRCREV = "${AUTOREV}"

PV = "0.1+git${SRCPV}"
S  = "${WORKDIR}/git"

DEPENDS_append = " "

inherit cmake pkgconfig
