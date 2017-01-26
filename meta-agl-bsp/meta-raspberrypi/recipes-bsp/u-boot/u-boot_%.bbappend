#This patch is not complacente with u-boot 2016.11 from:
# meta-sota/recipes-bsp/u-boot/u-boot_2016.11.bb
#Version of u-boot from yocto 2.2 Morty is 2016.03 from:
# meta/recipes-bsp/u-boot/u-boot_2016.03.bb
SRC_URI_remove_sota = "file://0003-Include-lowlevel_init.o-for-rpi2.patch"

