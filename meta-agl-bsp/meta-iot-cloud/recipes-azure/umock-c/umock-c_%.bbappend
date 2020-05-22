do_install_pn-umock-c_append() {

    mkdir -p ${D}/usr/share/umock-c
    echo "installed" > ${D}/usr/share/umock-c/dummy
}