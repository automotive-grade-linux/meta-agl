require ${@bb.utils.contains('DISTRO_FEATURES', 'appfw', 'dbus_appfw.inc', '', d)}
