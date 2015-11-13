SUMMARY = "automotive message broker"
DESCRIPTION = "Automotive-message-broker abstracts the details of the network \
away from applications and provides a standard API for applications to easily \
get the required information"

HOMEPAGE = "https://github.com/otcshare/automotive-message-broker/wiki"
LICENSE = "LGPL-2.1"
LIC_FILES_CHKSUM = "file://COPYING;md5=b42382de5d854b9bb598acf2e8827de3"

inherit cmake systemd
include cmake_qt5.inc

PV = "0.12+git${SRCPV}"

DEPENDS = "glib-2.0 util-linux sqlite3 boost json-c libtool gpsd"
DEPENDS += "${@bb.utils.contains('BBFILE_COLLECTIONS', 'qt5-layer', 'qtbase qtdeclarative', '', d)}"
RDEPENDS_${PN} = "python-misc python-json"

SRC_URI = "git://github.com/otcshare/automotive-message-broker.git"
SRCREV = "ac3fe53327a13afc571efe079a31a0472ea285a3"

SRC_URI += "file://amb_allow_sessionbus.patch \
            file://ambd.service \
            "

SYSTEMD_PACKAGES = "${PN}"
SYSTEMD_SERVICE_${PN} = "ambd.service"

S = "${WORKDIR}/git"

# amb detects icecc in cmake and would override the 
# compiler selection of yocto. This breaks the build
# if icecc is installed on the host.
# -> Disable the detection in cmake.
EXTRA_OECMAKE += " -Denable_icecc=OFF -Dgpsd_plugin=ON \
                   ${@bb.utils.contains('BBFILE_COLLECTIONS', 'qt5-layer', '-Dqtmainloop=ON -Dqt_bindings=ON', '', d)} \
                 "

do_install_append() {
    mv ${D}/usr/include/amb/* ${D}/usr/include

    install -d ${D}${systemd_unitdir}/system/
    install -m 0644 ${WORKDIR}/ambd.service ${D}${systemd_unitdir}/system
}

FILES_${PN} += " ${systemd_unitdir}/ambd.service ${libdir}/libamb-plugins-common.so ${@bb.utils.contains('BBFILE_COLLECTIONS', 'qt5-layer', '${libdir}/libamb-qt.so  ${libdir}/qt5', '', d)} "
FILES_${PN}-dev = "${includedir} ${libdir}/libamb.so ${libdir}/pkgconfig" 
FILES_${PN}-dbg += "${@bb.utils.contains('BBFILE_COLLECTIONS', 'qt5-layer', '${libdir}/qt5/qml/amb/.debug', '', d)} "
