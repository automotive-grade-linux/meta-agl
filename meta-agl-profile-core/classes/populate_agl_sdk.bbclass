inherit populate_sdk

SDK_PACKAGING_FUNC = "create_shar;change_install_path"

#SDK_AGL_DEFAULTPATH is the default sdk install path

fakeroot change_install_path() {
    # substitute default sdk install path
    sed -i -e 's#^DEFAULT_INSTALL_DIR=.*#DEFAULT_INSTALL_DIR=${SDK_AGL_DEFAULTPATH}#g' \
           -e 's#^target_sdk_dir=.*#target_sdk_dir=${SDK_AGL_DEFAULTPATH}#g' \
        ${SDKDEPLOYDIR}/${TOOLCHAIN_OUTPUTNAME}.sh
}
