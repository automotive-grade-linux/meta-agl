do_install_append() {
    #gps device
    sed -i -e 's@GPS_DEVICES=""@GPS_DEVICES="/dev/ttySC2"@' ${D}${sysconfdir}/default/gpsd.default
}
