SUMMARY = "Remote file distribution client and server program"
DESCRIPTION = "Rdist  is an open source program to maintain identical copies of files over multiple hosts. It preserves the owner, group, mode, and mtime of files and can update programs that are executing."
HOMEPAGE = "http://www.magnicomp.com/rdist/"
LICENSE = "BSD-4-Clause"
LIC_FILES_CHKSUM = "file://Copyright;md5=3f47ec9f64b11c8192ee05a66b5c2755"

FILESEXTRAPATHS_prepend := "${THISDIR}/debian:"

# Pick up patches from debian
# http://ftp.jp.debian.org/debian/pool/main/r/rdist/rdist_6.1.5-18.debian.tar.bz2
SRC_URI = "${DEBIAN_MIRROR}/main/r/rdist/rdist_${PV}.orig.tar.bz2;name=archive \
           file://patches/01-debian_legacy.patch \
           file://patches/02-24165-recognise_ELF_binaries.patch \
           file://patches/04-58264-pass_on_the_full_environment.patch \
           file://patches/05-82768-temporary_file.patch \
           file://patches/06-126527-missing_prototypes.patch \
           file://patches/07-build_with_bison.patch \
           file://patches/08-250965-rdist_symlinks.patch \
           file://patches/09-367409-fix_nodescend_option_behaviour.patch \
           file://patches/10-415149-build_on_GNU_kFreeBSD.patch \
           file://patches/11-fedora-links.patch \
           file://patches/12-fedora-hardlink.patch \
           file://patches/13-fedora-lfs.patch \
           file://patches/14-fedora-cleanup.patch \
           file://patches/15-fedora-svr4.patch \
           file://patches/16-fedora-ssh.patch \
           file://patches/18-fedora-stat64.patch \
           file://patches/19-fedora-fix-msgsndnotify-loop.patch \
          "

SRC_URI[archive.md5sum] = "9d6daadcc2d3536a3dd92bdd2639cfa3"
SRC_URI[archive.sha256sum] = "ee46d46c912cf4a7652a43744cde23ad05c23718fc97357a8d4f4c5c138ce7aa"

do_configure () {
        # Specify any needed configure commands here
        :
}

do_compile () {
        # You will almost certainly need to add additional arguments here
        oe_runmake
}

do_install () {
        install -d ${D}${bindir}
        install -d ${D}${mandir}/man1
        install -d ${D}${mandir}/man8

        # This is a guess; additional arguments may be required
        oe_runmake BASEDIR=${D} install install.man
}
