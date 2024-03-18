do_install:append () {

    # remove firmware file that is not packaged in the kernel 
    rm -rf ${D}/lib/firmware/r8a779f0_ufs.bin
    rm -rf ${D}/lib/firmware
    rm -rf ${D}/lib

}

