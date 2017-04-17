FILESEXTRAPATHS_prepend := "${THISDIR}/linux:"
SRC_URI_append_smack = " file://audit.cfg"

# TI(meta-ti) and Qualcomm(meta-qcom) require to set KERNEL_CONFIG_FRAGMENTS.
KERNEL_CONFIG_FRAGMENTS_append_smack = " ${WORKDIR}/audit.cfg"
