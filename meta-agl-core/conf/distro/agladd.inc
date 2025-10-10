require conf/distro/include/no-static-libs.inc
require conf/distro/include/yocto-uninative.inc
require conf/distro/include/security_flags.inc

INHERIT += "create-spdx uninative"

TMPDIR = "${TOPDIR}/tmp"

BB_HASHSERVE ?= "auto"
BB_SIGNATURE_HANDLER = "OEEquivHash"

TCLIBCAPPEND = ""

SDK_VERSION = "${@d.getVar('DISTRO_VERSION').replace('snapshot-${METADATA_REVISION}', 'snapshot')}"
SDK_NAME = "${DISTRO}-${TCLIBC}-${SDKMACHINE}-${IMAGE_BASENAME}-${TUNE_PKGARCH}-${MACHINE}"

AGL_DEFAULT_DISTRO_FEATURES = "usrmerge largefile opengl wayland pam bluetooth bluez5 3g polkit"
DISTRO_FEATURES := "${DISTRO_FEATURES_DEFAULT} ${AGL_DEFAULT_DISTRO_FEATURES}"

# other - check if really required
# DISTRO_EXTRA_RDEPENDS = " packagegroup-core-boot"
# DISTRO_EXTRA_RRECOMMENDS = " kernel-module-af-packet "
# KERNEL_EXTRA_FEATURES = " features/debug/debug-kernel.scc"
# PREFERRED_VERSION_linux-yocto = "6.6%"
# PREFERRED_VERSION_linux-yocto-rt = "6.6%"

# specifics ... unlikely needed
# POKY_DEFAULT_EXTRA_RDEPENDS = "packagegroup-core-boot"
# POKY_DEFAULT_EXTRA_RRECOMMENDS = "kernel-module-af-packet"
# POKY_INIT_MANAGER = "sysvinit"
