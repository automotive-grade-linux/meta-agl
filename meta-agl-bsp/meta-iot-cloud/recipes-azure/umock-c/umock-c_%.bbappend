do_install_append() {

    mkdir -p ${D}/usr/share/umock-c
    echo "installed" > ${D}/usr/share/umock-c/dummy
}