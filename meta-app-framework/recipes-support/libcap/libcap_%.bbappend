require ${@bb.utils.contains('DISTRO_FEATURES', 'appfw', 'libcap_appfw.inc', '', d)}
