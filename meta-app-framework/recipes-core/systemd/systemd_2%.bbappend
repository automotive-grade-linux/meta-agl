require ${@bb.utils.contains('DISTRO_FEATURES', 'appfw', 'systemd_appfw.inc', '', d)}
