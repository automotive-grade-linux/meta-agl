WESTONTTY ??= "1"
WESTONUSER ??= "display"
WESTONGROUP ??= "display"
WESTONARGS ?= "--idle-time=4294967"
WESTONLAUNCHARGS ??= "--tty /dev/tty${WESTONTTY} --user ${WESTONUSER}"
XDG_RUNTIME_DIR ??= "/run/platform/${WESTONUSER}"
WESTONSTART ??= "/usr/bin/weston --idle-time=4294967 --tty=${WESTONTTY}"

WESTONSTART_append = "${@bb.utils.contains("IMAGE_FEATURES", "debug-tweaks", " --log=${XDG_RUNTIME_DIR}/weston.log", "",d)}" 
