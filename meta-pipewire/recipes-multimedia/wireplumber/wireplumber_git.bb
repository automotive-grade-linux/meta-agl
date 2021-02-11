SUMMARY     = "Session / Policy Manager for PipeWire"
HOMEPAGE    = "https://gitlab.freedesktop.org/pipewire/wireplumber"
BUGTRACKER  = "https://gitlab.freedesktop.org/pipewire/wireplumber/issues"
AUTHOR      = "George Kiagiadakis <george.kiagiadakis@collabora.com>"
SECTION     = "multimedia"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;beginline=3;md5=e8ad01a5182f2c1b3a2640e9ea268264"

inherit meson pkgconfig systemd

DEPENDS = "glib-2.0 glib-2.0-native pipewire-0.3 lua"

SRC_URI = "\
    git://gitlab.freedesktop.org/pipewire/wireplumber.git;protocol=https;branch=master \
    file://50-alsa-rules-agl.lua \
    file://50-endpoint-rules-agl.lua \
"
SRCREV = "9f50117fa7921698e9db9a5c59d2b347d7d108dc"

PV = "0.3.60.2+git${SRCPV}"
S  = "${WORKDIR}/git"

WPAPI="0.4"

# use shared lua from the system instead of the static bundled one
EXTRA_OEMESON += "-Dsystem-lua=true"

# introspection in practice is only used for generating API docs
# API docs are available on the website and we don't need to build them
# (plus they depend on hotdoc which is not available here)
EXTRA_OEMESON += "-Dintrospection=disabled -Ddoc=disabled"

PACKAGECONFIG = "\
    ${@bb.utils.filter('DISTRO_FEATURES', 'systemd', d)} \
"

PACKAGECONFIG[systemd] = "-Dsystemd=enabled -Dsystemd-system-service=true -Dsystemd-user-service=false,-Dsystemd=disabled -Dsystemd-system-service=false -Dsystemd-user-service=false,systemd"

do_configure_prepend() {
    # relax meson version requirement
    # we only need 0.54 when building with -Dsystem-lua=false
    sed "s/meson_version : '>= 0.54.0'/meson_version : '>= 0.51.0'/" ${WORKDIR}/git/meson.build > ${WORKDIR}/git/tmp.build
    mv -f ${WORKDIR}/git/tmp.build ${WORKDIR}/git/meson.build
}

do_install_append() {
    config_dir="${D}${sysconfdir}/wireplumber/config.lua.d/"

    # install agl-specific config
    install -m 0644 ${WORKDIR}/50-alsa-rules-agl.lua ${config_dir}
    install -m 0644 ${WORKDIR}/50-endpoint-rules-agl.lua ${config_dir}

    # and remove upstream config that we don't want
    rm -f ${config_dir}/90-enable-video.lua
    rm -f ${config_dir}/90-access-flatpak.lua
    rm -f ${config_dir}/30-v4l2-monitor.lua
}

PACKAGES =+ "\
    lib${PN}-${WPAPI} \
"

SYSTEMD_SERVICE_${PN} = "wireplumber.service"
FILES_${PN} = "\
    ${bindir}/wireplumber \
    ${bindir}/wpctl \
    ${libdir}/wireplumber-${WPAPI}/* \
    ${datadir}/wireplumber/* \
    ${sysconfdir}/wireplumber/* \
    ${systemd_system_unitdir}/* \
"
CONFFILES_${PN} += "\
    ${sysconfdir}/wireplumber/* \
"
RPROVIDES_${PN} += "virtual/pipewire-sessionmanager"

FILES_lib${PN}-${WPAPI} = "\
    ${libdir}/libwireplumber-*.so.* \
"
