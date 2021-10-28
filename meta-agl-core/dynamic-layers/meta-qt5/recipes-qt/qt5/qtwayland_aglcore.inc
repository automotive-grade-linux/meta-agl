FILESEXTRAPATHS:prepend := "${THISDIR}/qtwayland:"

SRC_URI_append := " ${@oe.utils.conditional('QT_MODULE_BRANCH', '5.14', 'file://0001-Fix-timer-leak-and-a-potential-race.patch', '', d)}"
