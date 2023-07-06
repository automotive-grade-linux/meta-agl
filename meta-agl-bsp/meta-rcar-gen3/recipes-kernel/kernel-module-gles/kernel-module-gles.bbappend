require checksum_control.inc

module_do_install:append() {
    # Fix module installation location so it ends up in the kernel-module-gles
    # package as desired.
    mv ${D}/${nonarch_base_libdir}/modules/${KERNEL_VERSION}/${KERNEL_VERSION}/* ${D}${nonarch_base_libdir}/modules/${KERNEL_VERSION}/
    rm -rf ${D}${nonarch_base_libdir}/modules/${KERNEL_VERSION}/${KERNEL_VERSION}/
}

module_do_compile:prepend() {
    cd ${S}/build/linux/config/compilers
    cp aarch64-linux-gnu.mk ${TARGET_SYS}.mk
}
