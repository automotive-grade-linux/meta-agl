# Make sure NEON is enabled to potentially help performance
PACKAGECONFIG:append:rcar-gen3 = " arm-neon"
