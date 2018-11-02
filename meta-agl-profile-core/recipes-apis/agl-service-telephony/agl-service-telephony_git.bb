SUMMARY     = "Telephony Service Binding"
DESCRIPTION = "AGL Telephony Service Binding"
HOMEPAGE    = "https://gerrit.automotivelinux.org/gerrit/#/admin/projects/apps/agl-service-telephony"
SECTION     = "apps"

LICENSE     = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ae6497158920d9524cf208c09cc4c984"

SRC_URI = "gitsm://gerrit.automotivelinux.org/gerrit/apps/agl-service-telephony;protocol=https"
SRCREV  = "4a780082fa5aa993ec2c38cb1d3d92ea5b069950"

PV = "1.0+git${SRCREV}"
S  = "${WORKDIR}/git"

DEPENDS = "json-c glib-2.0"
RDEPENDS_${PN} = "ofono agl-service-bluetooth-pbap"

inherit cmake aglwgt pkgconfig
