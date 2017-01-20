SUMMARY = "A very basic Wayland image with a terminal"

require recipes-core/images/agl-image-minimal.inc

IMAGE_FEATURES += "splash package-management ssh-server-dropbear"

LICENSE = "MIT"

inherit distro_features_check

REQUIRED_DISTRO_FEATURES = "wayland"

CORE_IMAGE_BASE_INSTALL += "weston weston-examples"
