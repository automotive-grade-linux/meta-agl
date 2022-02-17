SUMMARY = "PipeWire Media Server Base"
DESCRIPTION = "The set of packages required to use PipeWire in AGL with the Daemon"
LICENSE = "MIT"

inherit packagegroup

PACKAGES = "\
    packagegroup-pipewire-base \
    "

RDEPENDS:${PN} += "\
    pipewire-spa-plugins-alsa \
    pipewire-spa-plugins-audioconvert \
    pipewire-spa-plugins-audiomixer \
    pipewire-spa-plugins-audiotestsrc \
    pipewire-spa-plugins-control \
    pipewire-spa-plugins-volume \
    pipewire-spa-plugins-support \
    pipewire-modules-client-device \
    pipewire-modules-adapter \
    pipewire-modules-metadata \
    pipewire-modules-session-manager \
    wireplumber \
    ${@bb.utils.contains('DISTRO_FEATURES', 'agl-devel', 'pipewire-tools pipewire-spa-tools alsa-utils', '', d)} \
    pipewire-alsa \
"
