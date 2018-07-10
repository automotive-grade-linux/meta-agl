
# Enabling ptest in image ...

OVERRIDES .= ":agl-ptest"
EXTRA_OECMAKE = " -DCMAKE_BUILD_TYPE=DEBUG"
DISTRO_FEATURES_append = " ptest"
EXTRA_IMAGE_FEATURES_append = " ptest-pkgs"

# / ptest
