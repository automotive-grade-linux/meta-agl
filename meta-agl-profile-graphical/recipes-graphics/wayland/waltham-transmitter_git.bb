DESCRIPTION = "Waltham is a network IPC library designed to resemble Wayland both protocol and protocol-API wise"
HOMEPAGE = "https://github.com/waltham/waltham"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://waltham-transmitter/COPYING;md5=f21c9af4de068fb53b83f0b37d262ec3"

SRC_URI = "git://gerrit.automotivelinux.org/gerrit/p/src/weston-ivi-plugins.git;protocol=https;branch=${AGL_BRANCH}"
# use a fixed revision
SRCREV = "e8652d4bf9b2b541de643dcb741eb61b84b600ea"

S = "${WORKDIR}/git/"

inherit pkgconfig cmake

DEPENDS += "libdrm virtual/kernel wayland waltham weston gstreamer1.0 gstreamer"

FILES_${PN} += "*"

FILES_${PN}-dbg += "${libdir}/weston/.dbg/*"
FILES_${PN}-dbg += "{libdir}/libweston-2/.dbg/*"