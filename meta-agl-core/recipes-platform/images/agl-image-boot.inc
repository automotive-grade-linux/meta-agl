IMAGE_LINGUAS = " "

# If AGL_DEFAULT_IMAGE_FSTYPES is set, reset IMAGE_FSTYPES to its
# value to avoid issues with _append or _remove declarations against
# IMAGE_FSTYPES.  Note that this snippet needs to be before
# (core-)image.bbclass inclusion to take effect.
python __anonymous () {
    agl_fstypes = d.getVar("AGL_DEFAULT_IMAGE_FSTYPES")
    if agl_fstypes:
        d.setVar("IMAGE_FSTYPES", agl_fstypes)
        agl_extra_fstypes = d.getVar("AGL_EXTRA_IMAGE_FSTYPES")
        if agl_extra_fstypes:
            d.appendVar("IMAGE_FSTYPES", " " + agl_extra_fstypes)
}

inherit core-image

IMAGE_INSTALL = "${CORE_IMAGE_EXTRA_INSTALL}"

IMAGE_ROOTFS_SIZE ?= "8192"
