do_fixsota() {
}

do_fixsota_sota() {
  cp -f ${S}/configs/r8a77965_ulcb_defconfig ${S}/configs/${UBOOT_MACHINE}
}

addtask fixsota before do_compile after do_patch
