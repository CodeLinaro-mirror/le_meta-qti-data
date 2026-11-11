inherit autotools-brokensep module
DESCRIPTION = "Generic Software Bridge Driver"
LICENSE = "GPL-2.0"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=801f80980d171dd6425610833a22dbe6"

PR = "r0"

FILESPATH =+ "${WORKSPACE}/data-kernel/drivers:"
SRC_URI = "file://generic-sw-bridge"
S = "${UNPACKDIR}/generic-sw-bridge/"

do_install() {
    module_do_install
}

# Runtime IP log anonymization (see qc-anonymize), set when
# ANONYMIZE_IP_ADDR = "1" (meta-qti-bsp echo-base.conf).
# The gsb Makefile enables FEATURE_ANONYMIZE_IP_ADDR and adds the
# qc_anonymize Module.symvers to KBUILD_EXTRA_SYMBOLS when
# QC_ANONYMIZE_INC is set.
DEPENDS:append:anonymize-ip-addr = " qc-anonymize"
EXTRA_OEMAKE:append:anonymize-ip-addr = " QC_ANONYMIZE_INC=${RECIPE_SYSROOT}${includedir}/qc-anonymize"
