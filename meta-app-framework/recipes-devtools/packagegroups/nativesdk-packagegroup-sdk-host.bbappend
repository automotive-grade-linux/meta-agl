require ${@bb.utils.contains('DISTRO_FEATURES', 'appfw', 'nativesdk-packagegroup-sdk-host_appfw.inc', '', d)}
