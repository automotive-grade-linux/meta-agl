FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI:append:jh7110 = " file://agl-compositor-visionfive2.env "

COMBINE_MULTIPLE_FILE_SOURCES:append:jh7110 = " agl-compositor-visionfive2.env"
