SUMMARY = "User information lookup program"
DESCRIPTION = "The finger displays information about the system users."
LICENSE = "BSD-4-Clause"

LIC_FILES_CHKSUM = "file://finger/finger.c;beginline=2;endline=34;md5=9ea07df69624b7757057a6d38dc34e82"

FILESEXTRAPATHS_prepend := "${THISDIR}/debian:"

# Pick up patches from debian
# http://ftp.jp.debian.org/debian/pool/main/b/bsd-finger/bsd-finger_0.17-15.debian.tar.bz2
SRC_URI = "${DEBIAN_MIRROR}/main/b/bsd-finger/bsd-finger_${PV}.orig.tar.bz2;name=archive \
           file://patches/01-legacy.patch \
           file://patches/02-518559-nsswitch-sources.patch \
           file://patches/03-468454-fingerd-ipv6.patch \
           file://patches/04-468454-finger-ipv6.patch \
           file://patches/05-547014-netgroup.patch \
           file://patches/06-572211-decrease-timeout.patch \
          "

SRC_URI[archive.md5sum] = "99ef35e79cad0d941d860a10498420fd"
SRC_URI[archive.sha256sum] = "28b34d605d23ea687d79e0fc48c035abe80f88d9c1547e7aa46796d1081c0363"

do_configure () {
        # Specify any needed configure commands here
        cat << EOF > MCONFIG
BINDIR=${bindir}/bin
SBINDIR=${bindir}/sbin
MANDIR=${mandir}
BINMODE=755
DAEMONMODE=755
MANMODE=644
PREFIX=${prefix}
EXECPREFIX=${prefix}/bin
INSTALLROOT=${D}
CC=${CC}
CFLAGS= -D_GNU_SOURCE ${CFLAGS}
LDFLAGS= ${LDFLAGS} -static
LIBS=
EOF
}

do_compile () {
        # You will almost certainly need to add additional arguments here
        oe_runmake
}

BINMODE = "0755"
MANMODE = "0644"

do_install () {
        install -d ${D}${bindir}
        install -d ${D}${mandir}/man1
        install -d ${D}${mandir}/man8

        install -m${BINMODE} ${S}/finger/finger ${D}${bindir}
        install -m${BINMODE} ${S}/fingerd/fingerd ${D}${bindir}
        install -m${MANMODE} ${S}/finger/finger.1 ${D}${mandir}/man1
        install -m${MANMODE} ${S}/fingerd/fingerd.8 ${D}${mandir}/man8
}
