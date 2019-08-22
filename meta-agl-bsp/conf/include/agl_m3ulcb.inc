require conf/include/agl_ulcb.inc
SOC_FAMILY = "r8a7796"
BOARD_NAME = "m3ulcb"

DTB_SUFFIX = "r8a7796-m3ulcb"

DISTRO_FEATURES_append = " xen"
IMAGE_INSTALL_append = " xen-base"