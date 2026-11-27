FILESEXTRAPATHS_prepend := "${THISDIR}/${PN}:"

SRC_URI += " \
    file://00001-rdk-logger_timestamp_Fix.patch \
    file://00002-rdk-logger-RTMESSAGE-direct-file-logging.patch;patchdir=${WORKDIR} \
"
