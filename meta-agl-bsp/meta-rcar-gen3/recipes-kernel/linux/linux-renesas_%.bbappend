FILESEXTRAPATHS_prepend := "${THISDIR}/files:"

require recipes-kernel/linux/linux-agl.inc

SRC_URI_append  = " file://namespace_fix.cfg \
    "

# Add ADSP patch to enable and add sound hardware abstraction
SRC_URI_append_ulcb = " \
    file://0004-ADSP-enable-and-add-sound-hardware-abstraction.patch \
"

# For Xen
SRC_URI_append = " \
    ${@bb.utils.contains('DISTRO_FEATURES','xen','file://xen-be.cfg','',d)} \
"
SRC_URI_append_m3ulcb = " \
    ${@bb.utils.contains('DISTRO_FEATURES','xen','file://r8a7796-m3ulcb-xen.dts;subdir=git/arch/${ARCH}/boot/dts/renesas','',d)} \
"
KERNEL_DEVICETREE_append_m3ulcb = " \
    ${@bb.utils.contains('DISTRO_FEATURES','xen','renesas/r8a7796-m3ulcb-xen.dtb','',d)} \
"