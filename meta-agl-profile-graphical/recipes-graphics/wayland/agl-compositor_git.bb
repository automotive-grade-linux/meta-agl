SUMMARY = "Reference Wayland compositor for AGL"
DESCRIPTION = "The AGL compositor is a reference Wayland server for Automotive \
Grade Linux, using libweston as a base to provide a graphical environment for \
the automotive environment."

HOMEPAGE = "https://gitlab.collabora.com/agl/agl-compositor"
BUGTRACKER = "https://gitlab.collabora.com/agl/agl-compositor"
SECTION = "x11"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://COPYING;md5=fac6abe0003c4d142ff8fa1f18316df0"

DEPENDS = "wayland wayland-protocols wayland-native weston"

SRC_URI = "git://gitlab.collabora.com/agl/agl-compositor.git;protocol=https;branch=${AGL_BRANCH}"
SRCREV = "a742183c1c94404b18a1074154256743ade12795"

PV = "0.0.10+git${SRCPV}"
S = "${WORKDIR}/git"

inherit meson pkgconfig python3native

FILES_${PN} = "${bindir}/agl-compositor"
