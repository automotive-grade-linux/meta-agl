require ${@bb.utils.contains('DISTRO_FEATURES', 'appfw', '${PN}_appfw.inc', '', d)}
