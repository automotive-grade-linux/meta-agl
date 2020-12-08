require ${@bb.utils.contains('DISTRO_FEATURES', 'appfw', 'packagegroup-agl-image-boot_appfw.inc', '', d)}
