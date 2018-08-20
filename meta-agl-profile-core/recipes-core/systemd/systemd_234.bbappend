FILESEXTRAPATHS_prepend := "${THISDIR}/${PN}:"

SRC_URI += "\
    file://0001-Switch-Smack-label-earlier.patch \
"

##################################################
# Fix for SPEC-1670: 
# Error: Transaction check error:
# file /usr/share/polkit-1/rules.d conflicts between attempted installs of systemd-1:234-r0.armv7vehf_neon_vfpv4 and polkit-0.113-r0.armv7vehf_neon_vfpv4
# 
# udisks2 depends on polkit systemd.bb conflicts with polkit.bb on
# installation.  We assume not to use polkit for systemd here.
# 
# If polkit would be needed in systemd,
# then check 
# http://lists.openembedded.org/pipermail/openembedded-core/2017-September/142231.html
# ###################################################
PACKAGECONFIG_remove = "polkit"
