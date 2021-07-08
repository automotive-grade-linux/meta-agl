require agl-compositor.inc

do_install_append() {
	rm -rf ${D}/${bindir}/
}

FILES_${PN} = "${datadir}/agl-compositor/protocols/agl-shell.xml \
		${datadir}/agl-compositor/protocols/agl-shell-desktop.xml"
