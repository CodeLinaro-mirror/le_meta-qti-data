FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI:append:echo = "file://rx_packets_stat.patch"

PR = "r1"
