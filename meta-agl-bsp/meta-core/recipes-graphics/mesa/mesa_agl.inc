SRC_URI += "file://0001-virgl-don-t-a-use-staging-when-a-resources-created-w.patch"

# The gallium-llvm is recommended as software 3D graphics renderer
GALLIUM_LLVM = "gallium-llvm"
PACKAGECONFIG:append:qemux86 = " gallium ${GALLIUM_LLVM}"
PACKAGECONFIG:append:qemux86-64 = " gallium ${GALLIUM_LLVM}"
PACKAGECONFIG:append:intel-corei7-64 = " gallium ${GALLIUM_LLVM}"
PACKAGECONFIG:append:qemuarm = " gallium ${GALLIUM_LLVM}"
PACKAGECONFIG:append:qemuarm64 = " gallium ${GALLIUM_LLVM}"

DRIDRIVERS:append:intel-corei7-64 = ",i965"

# svga driver does not build and also not necessary for non-x86 architectures
def remove_svga_for_nonx86_arch(target_arch, galliumdrivers):
    import re
    if re.match("x86_64$", target_arch) or re.match("x86$", target_arch):
        return galliumdrivers
    return galliumdrivers.replace(',svga','')

GALLIUMDRIVERS_LLVM := "${@remove_svga_for_nonx86_arch(d.getVar('TARGET_ARCH'), d.getVar('GALLIUMDRIVERS_LLVM'))}"
