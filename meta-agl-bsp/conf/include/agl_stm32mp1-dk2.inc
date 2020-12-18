include agl_stm32mp1-common.inc

# For DK2 wifi support
#MACHINE_FEATURES_append = " bcm4343"

# Add our own over-ride for use in a few recipes where there is
# conflicting Vivante vs etnaviv configuration.
MACHINEOVERRIDES .= ":etnaviv"

# Knock out Vivante overrides
#MACHINEOVERRIDES_EXTENDER_mx8mq_forcevariable = ""
#PREFERRED_VERSION_weston_mx8 = "8.0.0"
#PREFERRED_VERSION_wayland-protocols_mx8 = "1.20"
#PREFERRED_VERSION_libdrm_mx8 = "2.4.100"

CORE_IMAGE_EXTRA_INSTALL += "libdrm-etnaviv"

