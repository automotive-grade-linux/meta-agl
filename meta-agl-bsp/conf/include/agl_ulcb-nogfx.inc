DISTRO_FEATURES_append = " sota"

OSTREE_KERNEL = "Image"
IMAGE_BOOT_FILES_sota = "m3ulcb-ota-bootfiles/* Image-${DTB_SUFFIX}.dtb"
OSTREE_BOOTLOADER ?= "u-boot"

WKS_FILE = "singlepart-noloader.wks"
AGL_EXTRA_IMAGE_FSTYPES = "wic.xz wic.bmap wic.xz.sha256sum"
AGL_EXTRA_IMAGE_FSTYPES_sota = ""
IMAGE_FSTYPES_remove_sota = "wic wic.xz wic.bmap wic.xz.sha256sum"

RENESAS_DATADIR = "/usr"
