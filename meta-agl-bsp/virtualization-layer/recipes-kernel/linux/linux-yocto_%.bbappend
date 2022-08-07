FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI:append:virtio-all = " \
    git://gerrit.automotivelinux.org/gerrit/src/agl-yocto-kernel-meta.git;protocol=https;type=kmeta;name=agl-meta;destsuffix=agl-kernel-meta;nobranch=1 \
    file://virtio-aarch64-${LINUX_KERNEL_TYPE}.scc \
"

SRCREV_agl-meta = "7a167f4a5dd3cf24101c19ab53c8b113a3248439"

COMPATIBLE_MACHINE:virtio-aarch64 = "virtio-aarch64"
