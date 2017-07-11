SUMMARY     = "Low level CAN generator"
DESCRIPTION = "Generator used to customize low level CAN service with customs signals"
HOMEPAGE    = "https://gerrit.automotivelinux.org/gerrit/#/admin/projects/src/low-level-can-generator"
SECTION     = "src"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM ="file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

inherit cmake pkgconfig
BBCLASSEXTEND =+ "nativesdk"
DEPENDS_append = " af-main"

SRC_URI = "gitsm://gerrit.automotivelinux.org/gerrit/src/low-level-can-generator;protocol=https"
SRCREV = "92f95384ce4b4a198b1fea93272201421f7b9a39"

PV = "4.0+git${SRCPV}"
S  = "${WORKDIR}/git"

FILES_${PN} = " ${bindir}/can-config-generator"

