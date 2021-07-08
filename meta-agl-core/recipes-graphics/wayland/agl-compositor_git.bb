require agl-compositor.inc

FILES_${PN} = " \
               ${bindir}/agl-compositor \
               ${bindir}/agl-screenshooter \
              "

do_install_append() {
	rm -rf ${D}/${datadir}/${PN}/protocols/
	rm -rf ${D}/${datadir}/${PN}
}
