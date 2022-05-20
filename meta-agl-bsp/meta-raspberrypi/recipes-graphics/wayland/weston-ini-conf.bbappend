FILESEXTRAPATHS:prepend:raspberrypi4 := "${THISDIR}/${PN}:"

SRC_URI:append:raspberrypi4 = " file://dsi.cfg \
			       file://hdmi-a-2.cfg \
"

WESTON_FRAGMENTS:append:raspberrypi4 = " hdmi-a-2"
