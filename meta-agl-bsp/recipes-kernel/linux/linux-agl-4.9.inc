FILESEXTRAPATHS_prepend := "${THISDIR}/linux-4.9:"

#-------------------------------------------------------------------------
# smack patches for handling bluetooth

SRC_URI_append_with-lsm-smack = "\
       file://0004-Smack-Assign-smack_known_web-label-for-kernel-thread.patch \
       "

SRC_URI_append = "\
       file://0001-CAN-add-CAN-messages-filter.patch \
       "

KERNEL_MODULE_AUTOLOAD_append += " can"
