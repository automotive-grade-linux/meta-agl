FILESEXTRAPATHS_prepend := "${THISDIR}/files:"

DEPENDS += "u-boot-mkimage-native"

PACKAGE_ARCH = "${MACHINE_ARCH}"

XEN_REL = "4.13.0"

XEN_BRANCH = "stable-4.13"

# Tag RELEASE-4.13.0
SRCREV = "a2e84d8e42c9e878fff17b738d8e5c5d83888f31"

SRC_URI_remove = " \
	       file://xen-disable-sse-before-inlines.patch \
	       file://0001-python-pygrub-pass-DISTUTILS-env-vars-as-setup.py-ar.patch \
	       "
# The license file was completed to add CC-BY 4.0 for the docs
LIC_FILES_CHKSUM = "file://COPYING;md5=4295d895d4b5ce9d070263d52f030e49"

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
