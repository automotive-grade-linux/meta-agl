SUMMARY = "hvacplugin"

LICENSE = "GPLv2+"
LIC_FILES_CHKSUM = "file://COPYING;md5=751419260aa954499f7abaabaa882bbe"

FILESEXTRAPATHS_append := ":${THISDIR}/hvacplugin"

SRC_URI = "file://COPYING \
           file://README \
           file://CMakeLists.txt \
           file://hvacplugin.cpp \
           file://hvacplugin.h \
           file://hvacplugin \
          "

DEPENDS = "glib-2.0 json-c automotive-message-broker"
RDEPENDS_{PN} = "automotive-message-broker"

inherit cmake pkgconfig

EXTRA_OECMAKE += "-DPLUGIN_INSTALL_PATH=${libdir}/automotive-message-broker"

do_configure_prepend() {
       cp ${WORKDIR}/COPYING ${S}
       cp ${WORKDIR}/README ${S}
       cp ${WORKDIR}/CMakeLists.txt ${S}
       cp ${WORKDIR}/hvacplugin.cpp ${S}
       cp ${WORKDIR}/hvacplugin.h ${S}
       cp ${WORKDIR}/hvacplugin ${S}
}

do_install_append() {
       install -Dm 0644 ${WORKDIR}/hvacplugin ${D}/${sysconfdir}/ambd/plugins.d/hvacplugin
}

FILES_${PN} += "${libdir}/automotive-message-broker/*.so"
FILES_${PN}-dbg += "${libdir}/automotive-message-broker/.debug"

