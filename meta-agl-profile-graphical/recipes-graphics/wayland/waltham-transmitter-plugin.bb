DESCRIPTION = "Waltham transmitter is a weston plug-in that adds support for remote input"
HOMEPAGE = "https://gerrit.automotivelinux.org/gerrit/src/waltham-transmitter-plugin.git"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://COPYING;md5=f21c9af4de068fb53b83f0b37d262ec3"

DEPENDS += "wayland wayland-native waltham weston"

SRC_URI = "git://gerrit.automotivelinux.org/gerrit/src/waltham-transmitter-plugin.git;protocol=https;branch=sandbox/mvlad/waltham-remoting"
SRCREV = "baca2b5801efd92b351da3059001635f6bb55709"

S = "${WORKDIR}/git/"

inherit meson pkgconfig python3native

FILES_${PN} += "${libdir}/*"
FILES_${PN} += "${bindir}/*"
