# enable the layer
AGL_FEATURES:append = " agl-app-fw"

# we use agl-compositor-init to start the compositor as a systemd user service
# so it replaces weston-init which installs a system-level service
PREFERRED_RPROVIDER_weston-init = "agl-compositor-init"
