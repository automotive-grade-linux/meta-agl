FILESEXTRAPATHS_prepend := "${THISDIR}/files:"
require recipes-extended/xen/xen.inc

DEPENDS += "u-boot-mkimage-native"

# Only for aarch64
COMPATIBLE_MACHINE = "(-)"
COMPATIBLE_MACHINE_aarch64 = "(.*)"

DEFAULT_PREFERENCE_aarch64 = "1"

PACKAGE_ARCH = "${MACHINE_ARCH}"

SRC_URI = " \
    https://downloads.xenproject.org/release/xen/${PV}/xen-${PV}.tar.gz \
    "

LIC_FILES_CHKSUM = "file://COPYING;md5=4295d895d4b5ce9d070263d52f030e49"

SRC_URI[md5sum] = "d3b13c4c785601be2f104eaddd7c6a00"
SRC_URI[sha256sum] = "c69ae21b2ddeaf25532a81a448fcc6a218bc56f93c8907b2d416b2d4339c0afe"

S = "${WORKDIR}/xen-${PV}"

# Uboot compatible image
do_deploy_append () {
    if [ -f ${D}/boot/xen ]; then
        uboot-mkimage -A arm64 -C none -T kernel -a 0x48080000 -e 0x48080000 -n "XEN" -d ${D}/boot/xen ${DEPLOYDIR}/xen-${MACHINE}.uImage
    fi
}

FILES_${PN}-pkgconfig += "\
    ${libdir}/pkgconfig \
    "

FILES_${PN}-xenmon += "\
    ${sbindir}/xenmon \
    "

FILES_${PN}-fsimage += "\
    ${libdir}/xenfsimage/*/fsimage.so \
    "

FILES_${PN}-libfsimage += "\
    ${libdir}/libxenfsimage.so.* \
    "

FILES_${PN}-libfsimage-dev += "\
    ${libdir}/libxenfsimage.so \
    "
    
PACKAGES_append = "\
    ${PN}-pkgconfig \
    "