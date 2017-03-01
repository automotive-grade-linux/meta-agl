SOC_FAMILY = "r8a7796"

IMAGE_INSTALL_append = " \
	weston-bin \
"

# Mask graphic Pkgs
BBMASK = "gles-user-module|kernel-module-gles|wayland-kms|libgbm"
# Mask MMP recipes
BBMASK .= "|kernel-module-uvcs-drv|omx-user-module"

# Disable optee in meta-linaro layer
BBMASK .= "|meta-linaro/meta-optee/recipes-security/optee"

BBMASK .= "|meta-renesas-rcar-gen3/meta-rcar-gen3/recipes-forward-port/"
