FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI += "file://00003-rbus-log-capture-preserve-journal-timestamps.patch \
            file://00004-rbus-log-capture-fix-fd-leak.patch \
"
