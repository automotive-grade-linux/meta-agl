FILESEXTRAPATHS_prepend := "${THISDIR}/${PN}:"

PACKAGE_ARCH = "${MACHINE_ARCH}" 

SRC_URI += " \
        file://0004-Change-Max-Device-Count-To-16.patch \
        "
