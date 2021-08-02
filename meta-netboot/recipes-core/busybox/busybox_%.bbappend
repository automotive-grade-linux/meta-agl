require ${@bb.utils.contains('NETBOOT_ENABLED', '1', 'busybox:netboot.inc', '', d)}
