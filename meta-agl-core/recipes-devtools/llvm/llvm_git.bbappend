def get_llvm_target_arch(bb, d):
    return get_llvm_arch(bb, d, 'TARGET_ARCH')

LLVM_TARGETS_TO_BUILD := "AMDGPU;AArch64;ARM;BPF;Mips;PowerPC;RISCV;X86"
LLVM_TARGETS_TO_BUILD:append = ";${@get_llvm_host_arch(bb, d)};${@get_llvm_target_arch(bb, d)}"
