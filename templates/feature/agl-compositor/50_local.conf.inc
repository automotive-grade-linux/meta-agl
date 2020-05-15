DISTRO_FEATURES_append = " agl-compositor"

# note that these are for testing only, should be removed once the changes
# land in their respective repositories

# shell client
AGL_BRANCH_pn-homescreen = "sandbox/mvlad/agl-compositor"
SRCREV_pn-homescreen = "c1b3b05d436d270b0b6df6ef718309b1f0b82be3"
DEPENDS_append_pn-homescreen = " wayland-native wayland qtwayland qtwayland-native"

# normal apps
AGL_BRANCH_pn-launcher = "sandbox/mvlad/agl-compositor"
SRCREV_pn-launcher = "481495ce7f18597328599dbc20d2db10f799fac4"
DEPENDS_append_pn-launcher = " wayland-native wayland qtwayland qtwayland-native"
AGL_BRANCH_pn-hvac = "sandbox/mvlad/agl-compositor"
SRCREV_pn-hvac = "2afae8c55678cf070ee1a41137be48019ea4872c"
DEPENDS_append_pn-hvac = " libafb-helpers-qt"
AGL_BRANCH_pn-ondemandnavi = "sandbox/mvlad/agl-compositor"
SRCREV_pn-ondemandnavi = "10acae987db859bace7d2dcf4913a21073d65990"
AGL_BRANCH_pn-mediaplayer = "sandbox/mvlad/agl-compositor"
SRCREV_pn-mediaplayer = "4518cdde5ddb053a4759f7b50f038c53bc41a45e"
AGL_BRANCH_pn-alexa-viewer = "sandbox/mvlad/agl-compositor"
SRCREV_pn-alexa-viewer = "66a1daf99e54b98e37a2614d65cd5516de759273"
AGL_BRANCH_pn-onscreenapp = "sandbox/mvlad/agl-compositor"
SRCREV_pn-onscreenapp = "98dab0eebc3dc0f567be3f80ab129cbcc71738db"
AGL_BRANCH_pn-settings = "sandbox/mvlad/agl-compositor"
SRCREV_pn-settings = "ff650ab8c60a6cd218f4e981740ca41014cce7cc"

# other apps
AGL_BRANCH_pn-radio = "sandbox/mvlad/agl-compositor"
SRCREV_pn-radio = "1d542581205725de446376707dff7c31c61d04d8"
AGL_BRANCH_pn-dashboard = "sandbox/mvlad/agl-compositor"
SRCREV_pn-dashboard = "5ebe48a8a97b9cd4fc1db8cab561ee6c446d7094"
AGL_BRANCH_pn-taskmanager = "sandbox/mvlad/agl-compositor"
SRCREV_pn-taskmanager = "3f50c8950f4eb13820f7c8228d8fb1fc7b5a5c61"
AGL_BRANCH_pn-phone = "sandbox/mvlad/agl-compositor"
SRCREV_pn-phone = "58aeb7777451851e023df695d89460aab70146a8"
AGL_BRANCH_pn-poiapp = "sandbox/mvlad/agl-compositor"
SRCREV_pn-poiapp = "f7a0bc184e53ba5c756de079891d690eed0fc51e"
AGL_BRANCH_pn-mixer = "sandbox/mvlad/agl-compositor"
SRCREV_pn-mixer = "f54469d355b56194c4518e9522c0e3e0d79adeea"
AGL_BRANCH_pn-messaging = "sandbox/mvlad/agl-compositor"
SRCREV_pn-messaging = "603c1dcad3736b6b16a12f6449d68a8ae5f230f4"
