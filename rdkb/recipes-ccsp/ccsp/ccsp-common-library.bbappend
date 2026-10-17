FILESEXTRAPATHS_prepend := "${THISDIR}/${PN}:"
SRC_URI += " \
             file://00001-qti-ccsp-common-library-coredump-fix.patch \
             file://00002-qti-ccsp-common-library_fix-rbus-handle-null-deref.patch \
"
