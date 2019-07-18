FILESEXTRAPATHS_prepend := "${THISDIR}/files:"

DEPENDS += "u-boot-mkimage-native"

XEN_REL="unstable"

XEN_BRANCH = "master"

SRCREV = "38eeb3864de40aa568c48f9f26271c141c62b50b"

SRC_URI_remove = " \
	       file://xen-disable-sse-before-inlines.patch \
	       file://0001-python-pygrub-pass-DISTUTILS-env-vars-as-setup.py-ar.patch \
	       "

SRC_URI_append = " \
	       file://xen-arm-Make-sure-vunmap-unmap-aligned-address.patch \
	       file://xen-arm-Do-not-debug-print-failed-walk-page-table.patch \
	       "

DEFAULT_PREFERENCE = "1"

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
