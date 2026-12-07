FILESEXTRAPATHS_prepend := "${THISDIR}/${PN}:"
SRC_URI += " \
             file://00001-qti-ccsp-common-library-coredump-fix.patch \
             file://00002-qti-ccsp-common-library_fix-rbus-handle-null-deref.patch \
"

do_install:append:class-target () {
    sed -i "s/^After=CcspCrSsp.service$/After=CcspCrSsp.service utopia.service/" ${D}${systemd_unitdir}/system/PsmSsp.service
    sed -i "s/^After=PsmSsp.service$/After=PsmSsp.service utopia.service/" ${D}${systemd_unitdir}/system/CcspPandMSsp.service
    sed -i 's/-ne 5 ]/-ne 125 ]/; s/sleep 5$/usleep 200000/' ${D}/usr/ccsp/utopiaInitCheck.sh
}
