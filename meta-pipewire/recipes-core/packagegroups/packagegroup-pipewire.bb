SUMMARY = "PipeWire Media Server"
DESCRIPTION = "The set of packages required to use PipeWire in AGL"
LICENSE = "MIT & LGPL-2.1"

inherit packagegroup

PACKAGES = "\
    packagegroup-pipewire \
    "

RDEPENDS_${PN} += "\
    pipewire-0.3 \
    pipewire-0.3-modules-meta \
    pipewire-0.3-spa-plugins-meta \
    pipewire-0.3-alsa \
    gstreamer1.0-pipewire-0.3 \
    wireplumber \
    ${@bb.utils.contains('DISTRO_FEATURES', 'agl-devel', 'pipewire-0.3-tools pipewire-0.3-spa-tools', '', d)} \
"
