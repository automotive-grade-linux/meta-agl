FILESEXTRAPATHS_prepend := "${THISDIR}/${BPN}:"

SRC_URI_append = " file://0001-kill-include-sys-types.h-before-checking-SYS_pidfd_s.patch \
                   file://0002-include-cleanup-pidfd-includes.patch \
                 "
