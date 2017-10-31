SUMMARY = "AGL Audio packages"
DESCRIPTION = "The set of packages required by the AGL Audio"
LICENSE = "MIT"

inherit packagegroup

PACKAGES = "\
    packagegroup-agl-audio \
    "

ALLOW_EMPTY_${PN} = "1"

RDEPENDS_${PN} += "\
    4a-alsa-core \
    4a-hal-reference \
    agl-service-audio-4a \
"
