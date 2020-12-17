SUMMARY = "RBA"
DESCRIPTION = "Rule Based Arbitrator decides which of the content to display \
when a large number of contents to be displayed on the cockpit display device \
(CID, meter, HUD, etc.) occur simultaneously under a certain rule (arbitration)"

SECTION = "libs"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=13afa517927767fe9b7a65818a02bd8f"

INHIBIT_PACKAGE_DEBUG_SPLIT = "1"

SRC_URI = "git://gerrit.automotivelinux.org/gerrit/staging/rba;protocol=https;branch=master"
SRCREV = "4f4d44074e40d7161a50aa95d50004d369f1bf7b"

S = "${WORKDIR}/git"

inherit pkgconfig cmake

do_install() {
        install -d ${D}${libdir}
        install -m 0755 ${WORKDIR}/git/lib/librba.so ${D}${libdir}
        install -d ${D}${includedir}
        install -m 0755 ${WORKDIR}/git/include/rba/* ${D}${includedir}

        install -d ${D}${libdir}/pkgconfig
        install -m 0755 ${WORKDIR}/build/librba.pc ${D}${libdir}/pkgconfig/
}

FILES_${PN} = "${libdir}/librba.so"
FILES_${PN}-dev = "${libdir}/pkgconfig/librba.pc \
                   ${includedir}/ \
                  "
INSANE_SKIP_${PN}-dev += "dev-elf"
