FILESEXTRAPATHS_prepend := ":${THISDIR}/weston-ivi-shell:"

SRC_URI_append = " \
                  file://Backport-IVI-Shell-from-Weston-1.9.0-to-1.5.0.patch \
                  file://data.tar.gz \
                 "

EXTRA_OECONF_append = " --enable-ivi-shell"

do_compile_prepend() {
      cp -f ${WORKDIR}/data/* ${S}/data
}
