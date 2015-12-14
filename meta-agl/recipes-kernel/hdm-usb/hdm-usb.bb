DESCRIPTION = "Build off-tree kernel module hdm-usb of MOST driver"
LICENSE = "GPLv2"
LIC_FILES_CHKSUM = "file://COPYING;md5=12f884d2ae1ff87c09e5b7ccc2c4ca7e \
		    file://hdm_usb.c;md5=ff660625252cda55e5bc409632fc8a78 \
		   "

inherit module

PR = "r0"
PV = "0.1"

SRC_URI = "file://Makefile \
           file://../../aim-network/files/networking.h \
           file://hdm_usb.c \
           file://COPYING \
          "

S = "${WORKDIR}"

# The inherit of module.bbclass will automatically name module packages with
# "kernel-module-" prefix as required by the oe-core build environment.
