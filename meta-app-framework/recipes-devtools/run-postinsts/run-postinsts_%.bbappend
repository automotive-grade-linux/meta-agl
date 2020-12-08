require ${@bb.utils.contains('DISTRO_FEATURES', 'appfw', 'run-postinsts_appfw.inc', '', d)}
