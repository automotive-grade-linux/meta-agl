#!/bin/bash

GFX_ZIP_1="R-Car_Gen3_Series_Evaluation_Software_Package_for_Linux-weston2-20170904.zip"
GFX_ZIP_2="R-Car_Gen3_Series_Evaluation_Software_Package_of_Linux_Drivers-weston2-20170904.zip"
OPENCL_VERSION="Yocto223_OCL_20171129"
OPENCL_ZIP="${OPENCL_VERSION}.zip"

COPY_SCRIPT="$METADIR/meta-renesas-rcar-gen3/meta-rcar-gen3/docs/sample/copyscript/copy_evaproprietary_softwares.sh"

test -f ${XDG_CONFIG_HOME:-~/.config}/user-dirs.dirs && source ${XDG_CONFIG_HOME:-~/.config}/user-dirs.dirs
DOWNLOAD_DIR=${XDG_DOWNLOAD_DIR:-$HOME/Downloads}
EXTRACT_DIR=$METADIR/binary-tmp

stdout_in_terminal=1
[[ -t 1 ]] && stdout_in_terminal=1
function color {
	[[ $stdout_in_terminal == 0 ]] && return
	for k in $*; do
		case $k in
			bold) tput bold;;
			none) tput sgr0;;
			*) tput setaf $k;;
		esac
        if [[ $? != 0 ]]; then
            echo "tput: terminal doesn't support color settings, continuing" >&2
            true
        fi
	done
}
color_green=$(color bold 2)
color_yellow=$(color bold 3)
color_red=$(color bold 1)
color_none=$(color none)

function error() {
	echo "${color_red}$@${color_none}" >&2
}

function log() {
	echo "$@" >&2
}

function copy_mm_packages() {
    ZIPS="$GFX_ZIP_1 $GFX_ZIP_2"
    if [ $MACHINE = h3ulcb -o $MACHINE = h3-salvator-x ]; then
        ZIPS="$ZIPS $OPENCL_ZIP"
    fi
    for zip in $ZIPS; do
        FULL_PATH="$DOWNLOAD_DIR/$zip"
        if [ ! -f $FULL_PATH ]; then
            error "ERROR: FILE \""$FULL_PATH"\" DOES NOT EXIST"
            log   "The graphics and multimedia acceleration packages for "
            log   "the R-Car Gen3 board BSP can be downloaded from:"
            log   " <https://www.renesas.com/en-us/solutions/automotive/rcar-demoboard-2.html>"
            log   " <https://www.renesas.com/en-us/solutions/automotive/rcar-opencl.html>"
            log
            error  "These files from there should be stored in your"
            error  "'$DOWNLOAD_DIR' directory:"
            error  "  $ZIPS"
            return 1
        fi

        mkdir -p $EXTRACT_DIR
        cp --update $FULL_PATH $EXTRACT_DIR
    done

    if [ -f $COPY_SCRIPT ]; then
        cd $METADIR/meta-renesas-rcar-gen3/
        $COPY_SCRIPT -d -f $EXTRACT_DIR
        cd ..
    else
        log   "scripts to copy drivers for Gen3 not found."
        return 1
    fi
}
