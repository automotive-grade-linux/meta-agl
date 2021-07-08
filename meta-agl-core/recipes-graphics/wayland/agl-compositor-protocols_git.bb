SUMMARY = "Reference Wayland compositor protocols (only) for AGL"
DESCRIPTION = "The AGL compositor is a reference Wayland server for Automotive \
Grade Linux, using libweston as a base to provide a graphical environment for \
the automotive environment. This provides the protocol files only."

require agl-compositor.inc

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d ${D}/${datadir}/agl-compositor/protocols
    ls -alh ${S}/protocol
    ls -alh ${D}/${datadir}/agl-compositor
    install -m 0644 ${S}/protocol/agl-shell.xml ${D}/${datadir}/agl-compositor/protocols/agl-shell.xml
    install -m 0644 ${S}/protocol/agl-shell-desktop.xml ${D}/${datadir}/agl-compositor/protocols/agl-shell-desktop.xml
}

FILES_${PN}-dev = " \
    ${datadir}/agl-compositor/protocols/agl-shell.xml \
    ${datadir}/agl-compositor/protocols/agl-shell-desktop.xml \
"
