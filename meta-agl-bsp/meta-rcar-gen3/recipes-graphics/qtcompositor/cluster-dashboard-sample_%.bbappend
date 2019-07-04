FILESEXTRAPATHS_prepend := "${THISDIR}/${PN}:"

SRC_URI_append = " \
    file://kms.conf \
"

do_install_append() {
    install -d ${D}/etc
    install -m 644 ${WORKDIR}/kms.conf ${D}/etc
}
