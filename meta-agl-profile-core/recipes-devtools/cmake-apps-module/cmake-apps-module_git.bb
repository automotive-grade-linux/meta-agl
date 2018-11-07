SUMMARY = "CMake module to ease development of apps"
DESCRIPTION = "This is a migration of former app-templates git submodule which let you \
ease the development of apps and widget building."
HOMEPAGE = "https://gerrit.automotivelinux.org/gerrit/#/admin/projects/src/cmake-apps-module"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"
SECTION = "apps"

SRC_URI = "git://gerrit.automotivelinux.org/gerrit/src/cmake-apps-module;protocol=https;branch=${AGL_BRANCH}"
SRCREV = "c38e3212cee645e28bc121bc50a61fe17e33832e"

PV = "${AGL_BRANCH}+git${SRCPV}"
S  = "${WORKDIR}/git"

inherit nativesdk cmake

FILES_${PN}_append = " ${datadir}/*/Modules/CMakeAfbTemplates.cmake \
	${datadir}/*/Modules/CMakeAfbTemplates/* \
	"

BBCLASSEXTEND = "native nativesdk"

