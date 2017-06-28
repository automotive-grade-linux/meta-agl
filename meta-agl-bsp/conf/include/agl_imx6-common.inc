# Caution: Hand-merge needed when original recipes are updated
 
#### BEGIN fslc-wayland.conf
# FSLC Distro for Wayland without X11.

#### BEGIN conf/distro/include/fslc-base.inc
####require conf/distro/poky.conf
require conf/distro/poky-agl.conf

####DISTRO = "fslc-base"
####DISTRO_NAME = "FSLC Distro Base"
####SDK_VENDOR = "-fslcsdk"

####MAINTAINER = "FSL Community Team <meta-freescale@yoctoproject.org>"

####TARGET_VENDOR = "-fslc"

####DISTROOVERRIDES = "fslc"

# This function changes the default tune for machines which are based on armv7a
# to use common tune value
def arm_tune_handler(d):
    features = d.getVar('TUNE_FEATURES', True).split()
    if 'armv7a' in features or 'armv7ve' in features:
        tune = 'armv7athf'
        if 'bigendian' in features:
            tune += 'b'
        if 'vfpv3' in features:
            tune += '-vfpv3'
        if 'vfpv3d16' in features:
            tune += '-vfpv3d16'
        if 'neon' in features:
            tune += '-neon'
        if 'vfpv4' in features:
            tune += '-vfpv4'
    else:
        tune = d.getVar('DEFAULTTUNE', True)
    return tune

DEFAULTTUNE_fslc := "${@arm_tune_handler(d)}"

DISTRO_ARM_INSTRUCTION ?= "thumb"
DISTRO_ARM_INSTRUCTION_armv5 ?= "arm"
ARM_INSTRUCTION_SET_fslc ??= "${DISTRO_ARM_INSTRUCTION}"

# Log information on images and packages
INHERIT += "buildhistory"
BUILDHISTORY_COMMIT = "1"

# Use bluez5 as default.
DISTRO_FEATURES_append = " bluez5"
#### END conf/distro/include/fslc-base.inc

####DISTRO = "fslc-wayland"
####DISTRO_NAME = "FSLC Wayland"

# Remove conflicting backends
DISTRO_FEATURES_remove = "directfb x11 "
DISTRO_FEATURES_append = " wayland"

#### END fslc-wayland.conf

# BEGIN fsl-image-multimedia-full.bb

IMAGE_INSTALL_append = " \
    packagegroup-fsl-tools-gpu \
    packagegroup-fsl-gstreamer1.0 \
    packagegroup-imx-tools-audio \
    ${@bb.utils.contains('DISTRO_FEATURES', 'wayland', \
                         'weston weston-init weston-examples \
                          gtk+3-demo clutter-1.0-examples', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'x11 wayland', \
                         'weston-xwayland xterm', '', d)} \
"

PACKAGE_IMX_TO_REMOVE = ""
PACKAGE_IMX_TO_REMOVE_imxgpu2d = "clutter-1.0-examples"
PACKAGE_IMX_TO_REMOVE_imxgpu3d = ""

IMAGE_INSTALL_remove = "${PACKAGE_IMX_TO_REMOVE}"


IMAGE_INSTALL_append = " \
    packagegroup-fsl-gstreamer1.0-full \
"

# END fsl-image-multimedia-full.bb

SECURITY_CFLAGS_pn-devil = "${SECURITY_NO_PIE_CFLAGS}"

