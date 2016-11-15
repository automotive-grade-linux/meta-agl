FILESEXTRAPATHS_prepend := "${THISDIR}/linux:"

# Enable support for TP-Link TL-W722N USB Wifi adapter
SRC_URI += "file://ath9k_htc.cfg \
            "
