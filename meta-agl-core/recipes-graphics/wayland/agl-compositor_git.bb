SUMMARY = "Reference Wayland compositor for AGL"
DESCRIPTION = "The AGL compositor is a reference Wayland server for Automotive \
Grade Linux, using libweston as a base to provide a graphical environment for \
the automotive environment."

require agl-compositor.inc

DEPENDS = " \
    wayland wayland-protocols wayland-native weston \
    ${@bb.utils.contains('AGL_FEATURES', 'waltham-remoting', 'waltham waltham-transmitter-plugin', '', d)} \
"

PACKAGECONFIG ?= ""
PACKAGECONFIG[policy-rba] = "-Dpolicy-default=rba,,librba,librba rba-config"
PACKAGECONFIG[policy-deny-all] = "-Dpolicy-default=deny-all,,"

inherit meson pkgconfig python3native


FILES_${PN} = " \
    ${bindir}/agl-compositor \
    ${bindir}/agl-screenshooter \
"

do_install_append() {
    rm -rf ${D}/${datadir}/${PN}/protocols/
    rm -rf ${D}/${datadir}/${PN}
}

RDEPENDS_${PN} += " ${@bb.utils.contains('AGL_FEATURES', 'waltham-remoting', 'waltham waltham-transmitter-plugin', '', d)}"
