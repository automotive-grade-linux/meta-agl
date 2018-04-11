DESCRIPTION = "Waltham is a network IPC library designed to resemble Wayland both protocol and protocol-API wise"
HOMEPAGE = "https://github.com/waltham/waltham"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://waltham-transmitter/COPYING;md5=d79ee9e66bb0f95d3386a7acae780b70"

DEPENDS += "libdrm virtual/kernel wayland waltham weston gstreamer1.0 gstreamer"


SRC_URI = "git://gerrit.automotivelinux.org/gerrit/p/src/weston-ivi-plugins.git;protocol=https;branch=${AGL_BRANCH};subpath=waltham-transmitter/waltham-renderer"
SRCREV = "d38b138897558aa5ddd3baf654c4511d3c135428"
S = "${WORKDIR}/git"

WALTHAM_PIPELINE ?= "pipeline_example_general.cfg"
WALTHAM_RECIEVER_IP ?= "192.168.1.2"
WALTHAM_RECEIVER_PORT ?= "3440"

inherit cmake pkgconfig

do_install_append () {
   install -d ${D}/etc/xdg/weston/
   install ${S}/${WALTHAM_PIPELINE} ${D}/etc/xdg/weston/pipeline.cfg
   sed -i -e "s#YOUR_RECIEVER_IP#${WALTHAM_RECEIVER_IP}#g" ${D}/etc/xdg/weston/pipeline.cfg
   sed -i -e "s#YOUR_RECIEVER_PORT#${WALTHAM_RECEIVER_PORT}#g" ${D}/etc/xdg/weston/pipeline.cfg
}

FILES_${PN} += "/etc/xdg/weston/*.cfg"

FILES_${PN}-dbg += "${libdir}/weston/.dbg/*"
FILES_${PN}-dbg += "{libdir}/libweston-2/.dbg/*"