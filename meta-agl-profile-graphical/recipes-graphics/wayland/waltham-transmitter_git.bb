DESCRIPTION = "Waltham is a network IPC library designed to resemble Wayland both protocol and protocol-API wise"
HOMEPAGE = "https://github.com/waltham/waltham"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://waltham-transmitter/COPYING;md5=d79ee9e66bb0f95d3386a7acae780b70"

SRCREV = "${AUTOREV}"
SRC_URI = "ssh://wmizuno@gerrit.automotivelinux.org:29418/src/weston-ivi-plugins.git \
          "

S = "${WORKDIR}/git"

SRC_URI[md5sum] = "f1e84f6901f355113fb9328433faef15"
SRC_URI[sha256sum] = "ba68233c4cf16cebbfa31399ee9dfcf183de36f5183677cfb26fa7e360634b33"

inherit autotools pkgconfig
inherit cmake

DEPENDS += "libdrm virtual/kernel wayland waltham weston gstreamer1.0 gstreamer"

FILES_${PN} += "*"

FILES_${PN}-dbg += "${libdir}/weston/.dbg/*"
FILES_${PN}-dbg += "{libdir}/libweston-2/.dbg/*"