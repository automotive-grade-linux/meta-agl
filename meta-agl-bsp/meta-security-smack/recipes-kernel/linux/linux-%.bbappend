# TI(meta-ti) and Qualcomm(meta-qcom) require to set KERNEL_CONFIG_FRAGMENTS.
SMACK_KERNEL_CONFIG_FRAGMENTS_no = ""
SMACK_KERNEL_CONFIG_FRAGMENTS_yes = " ${WORKDIR}/smack.cfg ${WORKDIR}/smack-default-lsm.cfg"
KERNEL_CONFIG_FRAGMENTS_append_smack = "${SMACK_KERNEL_CONFIG_FRAGMENTS_${IS_KERNEL_RECIPE}}"
