require conf/include/afb-system.inc

DEPENDS += "alsa-lib json-c systemd af-binder"
inherit cmake pkgconfig

EXTRA_OECMAKE_append = " -DCMAKE_INSTALL_PREFIX=${INSTALL_PREFIX}"
