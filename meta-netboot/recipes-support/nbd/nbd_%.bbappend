require ${@bb.utils.contains('NETBOOT_ENABLED', '1', 'nbd:netboot.inc', '', d)}
