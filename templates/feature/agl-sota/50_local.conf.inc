#see meta-updater/conf/distro/sota.conf.inc
INHERIT += "sota"

# Prelinking increases the size of downloads and causes build errors
USER_CLASSES_remove = "image-prelink"
