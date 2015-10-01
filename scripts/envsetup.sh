#!/bin/bash

. meta-agl/scripts/setup_mm_packages.sh

if [ -z $1 ]; then
        echo -e "Usage: source envsetup.sh <board/device> [build dir]"
        return -1
fi

case "$1" in
        "porter")
                copy_mm_packages $1
                if [ $? -ne 0 ]; then
                        echo Configuration failed.
                        return -1
                fi
                TEMPLATECONF=$PWD/conf/$1/
                ;;
        "emulator")
                TEMPLATECONF=$PWD/conf/$1/
                ;;
        *)
                echo "Invalid device, $1."
                return -1
                ;;
esac

export TEMPLATECONF

source poky/oe-init-build-env $2

if [ -n "$DL_DIR" ]; then
        BB_ENV_EXTRAWHITE="$BB_ENV_EXTRAWHITE DL_DIR"
fi

if [ -n "$SSTATE_DIR" ]; then
        BB_ENV_EXTRAWHITE="$BB_ENV_EXTRAWHITE SSTATE_DIR"
fi

export BB_ENV_EXTRAWHITE

