FILESEXTRAPATHS_prepend := "${THISDIR}/linux-yocto:"

# Extra configuration options for the QEMU kernel
SRC_URI += "\
	file://fanotify.cfg \
	file://uinput.cfg \
	file://hid.cfg \
"

BBVERSIONS = "3.14 3.19 4.1"
SRC_URI_append_3.14 = " file://0001-fanotify-fix-notification-of-groups-with-inode-mount.patch;apply=yes"
