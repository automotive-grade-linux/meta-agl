DISTRO_FEATURES_append = " agl-medium-arm-compiler"

# Caution: Hand-merge needed when original recipes are updated
#
# Here we only have selected lines from the following (and
# their included) files
#
# fslc-wayland.conf
# fsl-image-multimedia-full.bb
#

# fix build error
SECURITY_CFLAGS_pn-devil = "${SECURITY_NO_PIE_CFLAGS}"

# since krogoth, u-boot-fslc does not seem to handle imx6qsabreauto correctly
PREFERRED_PROVIDER_u-boot = "u-boot-imx"
PREFERRED_PROVIDER_virtual/bootloader = "u-boot-imx"
PREFERRED_PROVIDER_u-boot-mxsboot-native = "u-boot-imx"

# wayland-ivi-extension requires weston >= 5.0.0
PREFERRED_VERSION_weston_mx6 = "5.0.0.imx"
PREFERRED_VERSION_wayland-protocols_mx6 = "1.16.imx"
# Setting up weston arguments
# required by meta-agl-profile-graphical/recipes-graphics/wayland/weston-init/weston.service.add
WESTONTTY = "7"

# FIXME: 
# MOST module fails using KERNEL_VERSION=4.9.67-fslc+g953c6e30c970 with errors:
# error: implicit declaration of function 'from_timer'; did you mean 'mod_timer'? [-Werror=implicit-function-declaration]
# error: implicit declaration of function 'timer_setup'; did you mean 'ether_setup'? [-Werror=implicit-function-declaration]
# 
# we can workaround it by disabling it.
# MOST_DRIVERS_mx6 = " "
# MOST_HVAC_mx6 = " "
