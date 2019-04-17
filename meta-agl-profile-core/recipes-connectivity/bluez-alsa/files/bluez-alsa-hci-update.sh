#!/bin/bash

action=$1
device=$2

function info() {
	logger -t $(basename $BASH_SOURCE) "$@"
}

function action_add() {
	info "action_add $device"

	info "restarting bluez-alsa"
	systemctl restart bluez-alsa.service
}

function action_remove() {
	info "action_remove $device"

	info "stopping bluez-alsa"
	systemctl stop bluez-alsa.service
}

# the following vars are available in environment:
# ACTION=add
# USEC_INITIALIZED=7520758235
# SUBSYSTEM=bluetooth
# SEQNUM=4007
# DEVPATH=/devices/platform/soc/ee0a0100.usb/usb2/2-1/2-1.3/2-1.3:1.0/bluetooth/hci0
# .MM_USBIFNUM=00
# PWD=/
# SYSTEMD_ALIAS=/sys/subsystem/bluetooth/devices/hci0
# TAGS=:systemd:
# DEVTYPE=host
# SHLVL=1
# SYSTEMD_WANTS=bluetooth.target

info "$action $DEVTYPE $device"

# bt links are also notified with devtype = 'link'
[[ "$DEVTYPE" != "host" ]] && exit 0

case $action in
	add)
		action_add
		;;
	remove)
		action_remove
		;;
	*)
		;;
esac

