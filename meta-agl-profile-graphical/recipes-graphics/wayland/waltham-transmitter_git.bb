DESCRIPTION = "Waltham is a network IPC library designed to resemble Wayland both protocol and protocol-API wise"
HOMEPAGE = "https://github.com/waltham/waltham"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://waltham-transmitter/COPYING;md5=d79ee9e66bb0f95d3386a7acae780b70"

SRCREV = "${AUTOREV}"
SRC_URI = "https://gerrit.automotivelinux.org/gerrit/p/src/weston-ivi-plugins.git \
	   file://0001-waltham-transmitter-initial-commit-of-waltham-transm.patch \
          "

S = "${WORKDIR}/git"

SRC_URI[md5sum] = "1819db75d41e607beb5520fafc3f542a"
SRC_URI[sha256sum] = "364f377f065d89ba44fd7efa10eec5cdb5108b892aaee5271c145ba10101b4c0"

inherit autotools pkgconfig
inherit cmake

DEPENDS += "libdrm virtual/kernel wayland waltham weston gstreamer1.0 gstreamer"

FILES_${PN} += "*"

FILES_${PN}-dbg += "${libdir}/weston/.dbg/*"
FILES_${PN}-dbg += "{libdir}/libweston-2/.dbg/*"