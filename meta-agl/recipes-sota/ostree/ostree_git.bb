SUMMARY = "Tool for managing bootable, immutable, versioned filesystem trees"
LICENSE = "GPLv2+"
LIC_FILES_CHKSUM = "file://COPYING;md5=5f30f0716dfdd0d91eb439ebec522ec2"

SRC_URI = "gitsm://git.gnome.org/ostree.git;branch=master"
SRCREV="${AUTOREV}"

S = "${WORKDIR}/git"

DEPENDS += "attr libarchive glib-2.0 pkgconfig gpgme libgsystem fuse"

RDEPENDS_${PN} = "python libsystemd util-linux-libuuid util-linux-libblkid util-linux-libmount libsoup-2.4 libcap liblzma"

inherit autotools

EXTRA_OECONF = "--without-soup-gnome --with-libarchive --disable-documentation --disable-gtk-doc --disable-gtk-doc-html --disable-gtk-doc-pdf --disable-man"

FILES_${PN} += "${libdir}/ostree/ ${libdir}/ostbuild"

BBCLASSEXTEND = "native"

do_configure() {
 cd ${S}
 NOCONFIGURE=true ./autogen.sh
 oe_runconf
}

do_install_prepend() {
 cd ${S}
}
