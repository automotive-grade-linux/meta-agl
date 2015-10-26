# Disable everything but the media-export plugin, add the lms plugin
PACKAGECONFIG = "media-export lms"
PACKAGECONFIG[lms] = "--enable-lms-plugin,--disable-lms-plugin,sqlite3"

# LightMediaScanner plugin patches
SRC_URI += "file://0001-plugins-Add-LightMediascanner-plugin.patch \
            file://0002-lms-plugin-include-MusicRoot-container-not-Artists-c.patch \
            file://0003-lms-plugin-do-not-skip-files-with-absent-mimetypes.patch \
            file://0004-lms-plugin-add-missing-fields-to-video-object.patch \
            file://0005-lms-fix-dates-to-videos.patch \
            file://0006-lms-add-dates-and-genres-to-music-files.patch \
            file://0007-lms-add-dtime-0-condition-to-all-queries-involving-f.patch \
            file://0008-lms-drop-obsolete-dependencies.patch \
            file://0009-lms-get-db-path-over-dbus-from-LMS.patch \
            file://0010-lms-plugin-add-trackable-container-support-based-on-.patch \
            file://0011-Switch-from-MediaExport-to-LightMediaScanner-in-the-.patch \
            file://0012-Set-TRACK_CHANGES-capability-for-LMS-plugin.patch \
            file://0013-lms-fix-database-error-code-issue.patch \
            file://0014-lms-add-C-source-files.patch \
            "
