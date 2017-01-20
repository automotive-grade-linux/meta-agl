SUMMARY = "A basic system of AGL distribution of IVI profile"
require recipes-core/images/agl-image-minimal.bb

inherit buildhistory

IMAGE_FEATURES += "splash package-management ssh-server-dropbear"

BUILDHISTORY_COMMIT = "1"

IMAGE_INSTALL_append = "\
    packagegroup-agl-ivi \
    packagegroup-ivi-common-core \
    "
