
FILES_${PN} = " \
    ${libdir}/${PN}-core.so.* \
    ${libdir}/${PN}-bt.so.* \
    ${libdir}/${PN}-hvac.so.* \
    ${libdir}/${PN}-map.so.* \
    ${libdir}/${PN}-mplayer.so.* \
    ${libdir}/${PN}-navi.so.* \
    ${libdir}/${PN}-nw.so.* \
    ${libdir}/${PN}-pbap.so.* \
    ${libdir}/${PN}-phone.so.* \
    ${libdir}/${PN}-radio.so.* \
    ${libdir}/${PN}-signalc.so.* \
    ${libdir}/${PN}-voice.so.* \
    ${libdir}/${PN}-voicemeta.so.* \
    ${libdir}/${PN}-weather.so.*"

FILES_${PN}-dbg = "\
    ${libdir}/.debug \
    ${libdir}/pkgconfig/qtappfw-*"

FILES_${PN}-dev = "\
    ${includedir} \
    ${includedir}/qtappfw-*/* \
    ${libdir}/${PN}-*.so "

