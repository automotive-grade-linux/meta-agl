SUMMARY = "rba"
SECTION = "libs"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# LICENSE = "CLOSED"

PACKAGES = "${PN}"
PROVIDES = "${PN}"

FILES_${PN} += "${libdir}/librba.so ${libdir}/pkgconfig/librba.pc ${includedir}/*"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"

SRC_URI = "git://gerrit.automotivelinux.org/gerrit/staging/rba;protocol=https;branch=master"
SRCREV = "4f4d44074e40d7161a50aa95d50004d369f1bf7b"

S = "${WORKDIR}/git"
inherit pkgconfig cmake

# TARGET_CC_ARCH += "${LDFLAGS}"

do_install() {
	install -d ${D}${libdir}
	install -m 0755 ${WORKDIR}/git/lib/librba.so ${D}${libdir}
	install -d ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/include/rba/* ${D}${includedir}

	install -d ${D}${libdir}/pkgconfig
	install -m 0755 ${WORKDIR}/build/librba.pc ${D}${libdir}/pkgconfig/
}
