inherit module
DESCRIPTION = "QTI runtime IP log anonymization level (kernel module)"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/GPL-2.0-only;md5=801f80980d171dd6425610833a22dbe6"

PR = "r0"

FILESPATH =+ "${WORKSPACE}/data-kernel/drivers:"
SRC_URI = "file://qc-anonymize"
S = "${UNPACKDIR}/qc-anonymize"

# module_do_install stages Module.symvers in ${includedir}/${BPN}/.
# Add the header next to it so kernel consumers (e.g. gsb) can use:
#   QC_ANONYMIZE_INC=${RECIPE_SYSROOT}${includedir}/qc-anonymize
do_install:append() {
    install -d ${D}${includedir}/qc-anonymize
    install -m 0644 ${S}/qc_anonymize.h ${D}${includedir}/qc-anonymize/
}

# Load early; featflagd (qcff) also runs "modprobe qc_anonymize".
KERNEL_MODULE_AUTOLOAD += "qc_anonymize"
