FILESEXTRAPATHS_prepend := "${THISDIR}/${PN}:"

SRC_URI_append_virtio-all = " file://0001-waylandsink-Fix-xdg_shell-fullscreen-mode.patch"
