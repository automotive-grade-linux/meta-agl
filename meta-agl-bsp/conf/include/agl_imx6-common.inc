# Caution: Hand-merge needed when original recipes are updated
#
# Selected lines from the following (and their included) files
#
# fslc-wayland.conf
# fsl-image-multimedia-full.bb
#
 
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

PPACKAGE_IMX_TO_REMOVE = ""
PACKAGE_IMX_TO_REMOVE_imxgpu2d = "clutter-1.0-examples"
PACKAGE_IMX_TO_REMOVE_imxgpu3d = ""

IMAGE_INSTALL_remove = "${PACKAGE_IMX_TO_REMOVE}"

IMAGE_INSTALL_append = " \
    packagegroup-fsl-gstreamer1.0-full \
"

# fix build error

SECURITY_CFLAGS_pn-devil = "${SECURITY_NO_PIE_CFLAGS}"

