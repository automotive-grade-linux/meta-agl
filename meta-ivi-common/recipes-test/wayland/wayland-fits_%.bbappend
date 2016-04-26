# Disable GTK+ and EFL tests
PACKAGECONFIG = ""

# UInput driver is necessary on QEMU
RDEPENDS_${PN}_append_qemux86-64 = " kernel-module-uinput"

# Updating to latest version is necessary for Weston >= 1.9.0
SRCREV = "f108335e374772ae2818a30ae37fe6fcda81980f"
