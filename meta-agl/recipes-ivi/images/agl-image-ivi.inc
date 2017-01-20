require recipes-core/images/agl-image-minimal.inc

IMAGE_FEATURES += "splash package-management ssh-server-dropbear"

IMAGE_INSTALL_append = "\
    packagegroup-agl-ivi \
    packagegroup-ivi-common-core \
    "
