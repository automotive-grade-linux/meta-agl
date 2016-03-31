SUMMARY = "Linpack benchmark"
LICENSE = "Unknown"
LIC_FILES_CHKSUM = "file://linpack.c;md5=076f1fd8d313056103f98d4253862eae"

SRC_URI = " \
    file://linpack.c \
    file://linpack.c.patch;striplevel=0 \
"

S = "${WORKDIR}"

do_compile() {
    ${CC} -O -lm linpack.c -o linpack
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 linpack ${D}${bindir}
}
