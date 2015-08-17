DESCRIPTION = "A set of common packages required for In-Vehicle Infotainment system"

LICENSE = "MIT"

inherit packagegroup

PACKAGES = "\
    packagegroup-ivi-common-graphics \
    "

ALLOW_EMPTY_${PN} = "1"

RDEPENDS_${PN} += "\
    weston weston-examples \
    "
