FILESEXTRAPATHS_prepend := "${THISDIR}/${PN}:"
require ccsp_common.inc
DEPENDS_append = " breakpad-wrapper"

EXTRA_OEMAKE_append = " LIBS='-lbreakpadwrapper'"
SRC_URI += " \
             file://00001-qti_DHCPManager_perf_build_fix.patch \
             file://00002-qti_DHCPManager_CPU_Usage_Fix.patch \
             file://00003-qti_DHCPManager_memory_leak_check.patch \
"
