# AWS needs a remote display setup
PACKAGECONFIG:append = " rdp"

# the key tools need to be on-target (for now)
RDEPENDS:${PN} += " freerdp"

# sample keys
AGL_FREERDP_DEFAULT_KEYS ?= "agl-freerdp-sample-server-key"
AGL_FREERDP_DEPENDENCY ?= "${AGL_FREERDP_DEFAULT_KEYS}"
RDEPENDS:${PN}:append:agl-rdp = " ${AGL_FREERDP_DEPENDENCY} "

FILESEXTRAPATHS:prepend:agl-rdp := "${THISDIR}/files:"

SRC_URI:append:agl-rdp = " file://server.crt file://server.key "

PACKAGES:append:agl-rdp = " agl-freerdp-sample-server-key "
FILES:agl-freerdp-sample-server-key:agl-rdp = "/etc/xdg/weston/server.crt /etc/xdg/weston/server.key"

do_install:append:agl-rdp () {

    install -d ${D}/etc/xdg/weston
    install -m 0644 ${WORKDIR}/server.crt ${D}/etc/xdg/weston/server.crt
    install -m 0644 ${WORKDIR}/server.key ${D}/etc/xdg/weston/server.key

}