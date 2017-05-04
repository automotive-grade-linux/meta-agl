# Work around dependency issue in meta-rcar3-gen3 that causes link
# failures in qtbase.  Adding the depends to gles-user-module would
# be more in line with OpenEmbedded best practice, but cannot work
# due to wayland-kms needing bits from gles-user-module to compile.
# Splitting the gles-user-module recipe to fix the circular dependency
# does not look feasible.
DEPENDS += "${@bb.utils.contains('DISTRO_FEATURES', 'wayland', 'libgbm wayland-kms', '', d)}"
