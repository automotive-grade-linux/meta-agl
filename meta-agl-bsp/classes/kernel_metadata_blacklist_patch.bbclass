#This is a fix to solve patch conflict
#It's allow to remove a patch before the task "do_patch"
#Some patch file (e.g. from .scc file) can't be remove from a yocto recipes.

do_blacklist_patch() {
	set +e;
	meta_dir=$(kgit --meta);
	for patch in ${BLACKLIST_PATCH};do
		rm -f ${S}/${meta_dir}/patches/${patch};
		sed -i "\@${patch}@d" ${S}/${meta_dir}/meta-series;
		sed -i "\@${patch}@d" ${S}/${meta_dir}/patch.queue;
	done;
}

addtask do_blacklist_patch after do_kernel_metadata do_kernel_checkout before do_patch kernel_version_sanity_check
