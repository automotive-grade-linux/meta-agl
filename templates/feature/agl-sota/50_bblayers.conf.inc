BBLAYERS =+ " \
	${METADIR}/external/meta-updater \
	${@bb.utils.contains('MACHINE', "qemux86-64", "${METADIR}/external/meta-updater-qemux86-64", "", d)} \
	${METADIR}/external/meta-openembedded/meta-filesystems \
	${METADIR}/external/meta-openembedded/meta-python \
	"

