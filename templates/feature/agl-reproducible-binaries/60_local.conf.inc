# enable the flag
BUILD_REPRODUCIBLE_BINARIES = '1'

# Set the desired timestamps
export SOURCE_DATE_EPOCH = "1566501282"
REPRODUCIBLE_TIMESTAMP_ROOTFS = "1566501282"

# inherit the class
INHERIT += "reproducible_build"

