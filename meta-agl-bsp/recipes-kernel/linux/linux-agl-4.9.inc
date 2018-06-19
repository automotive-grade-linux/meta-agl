FILESEXTRAPATHS_prepend := "${THISDIR}/linux-4.9:"

#-------------------------------------------------------------------------
# smack patches for handling bluetooth

SRC_URI_append_with-lsm-smack = "\
       file://0004-Smack-Assign-smack_known_web-label-for-kernel-thread.patch \
       "
# patch for fixing dcan1 & dcan2 addresses

SRC_URI += " \
       file://fix_dcan_addresses.patch \
       "
