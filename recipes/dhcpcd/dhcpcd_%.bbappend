FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI += "\
file://dhcpcd_iface_info.patch"
SRC_URI += "file://dhcpcd@.service"

EXTRA_OECONF:append = " --includedir=${STAGING_INCDIR} --bindir=${prefix}/sbin --sbindir=${exec_prefix}/sbin --disable-ipv6 --libexecdir=${libdir}/${BPN}"

DBDIR = "${localstatedir}/run/db"

do_install:append(){
if ${@bb.utils.contains('DISTRO_FEATURES', 'systemd', 'true', 'false', d)}; then
   install -d ${D}${systemd_unitdir}/system/
   install -m 0644 ${WORKDIR}/dhcpcd@.service -D ${D}${systemd_unitdir}/system/dhcpcd@.service
   rm -f ${D}${systemd_unitdir}/system/dhcpcd.service
   rm -rf ${D}${localstatedir}/run
fi
}

FILES:${PN} += "/usr/etc*"
FILES:${PN} += "/data/*"
FILES:${PN} += "${systemd_unitdir}/system/*"
FILES:${PN} += "/lib/*"
SYSTEMD_SERVICE:${PN} = "dhcpcd@.service"
