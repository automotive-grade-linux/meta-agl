require ${@bb.utils.contains('DISTRO_FEATURES', 'appfw', 'packagegroup-agl-image-minimal_appfw.inc', '', d)}
