require recipes-kernel/linux/linux-agl.inc

FILESEXTRAPATHS:prepend := "${THISDIR}/${BPN}:"

AGL_KCONFIG_FRAGMENTS += "can-bus.cfg"
