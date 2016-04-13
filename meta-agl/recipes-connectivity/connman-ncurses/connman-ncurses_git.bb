SUMMARY = "A simple ncurses interface for connman"
DESCRIPTION = "A simple ncurses interface for connman"
HOMEPAGE = "https://gitlab.com/iotbzh/connman-json-client"

SECTION = "console/network"

DEPENDS = "dbus ncurses connman json-c"
RDEPENDS_${PN} = "dbus ncurses connman json-c"

LICENSE = "GPLv2"
LIC_FILES_CHKSUM = "file://LICENSE;md5=8c16666ae6c159876a0ba63099614381"

SRC_URI = "https://gitlab.com/iotbzh/connman-json-client.git;rev=ad4261a2f87c914667b1f6841c913f6b08d373e2"
SRC_URI[md5sum] = "3aefbfe943fda2effbb28f090d947d8a"
SRC_URI[sha256sum] = "d9d2eea30a44dca5bd859538bd6a34d7d314685b0ed5b47b30d7bfa198df211a"

inherit autotools pkgconfig

EXTRA_AUTORECONF += " -i"
EXTRA_OECONF += " --disable-optimization --enable-debug"

S = "${WORKDIR}/git"

do_install () {
    mkdir -p ${D}${bindir}
    install -Dm755 connman_ncurses ${D}${bindir}/${PN}
}

FILES_${PN} = "${bindir}/${PN}"
