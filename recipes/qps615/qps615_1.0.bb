inherit linux-kernel-base deploy

inherit systemd

DESCRIPTION = "TOSHIBA QPS615 driver"

LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=801f80980d171dd6425610833a22dbe6"

RDEPENDS:${PN}:append:kalama = "qps615-firmware kmod"

DEPENDS = "virtual/kernel linux-msm-headers ${@bb.utils.contains('DDK_BUILD', 'true', '', 'rsync-native', d)}"

SRC_URI += "file://qps615.service"

FILESPATH:prepend := "${WORKSPACE}:"
SRC_URI:append:kalama = " file://data-eth/drivers/qps615/src/"
SRC_URI:append:kera   = " file://data-eth/drivers/qps615/src/"

KERNEL_VERSION = "${@get_kernelversion_file("${STAGING_KERNEL_BUILDDIR}")}"
S = "${UNPACKDIR}"
QPS615_MODULE_OUT = "${WORKDIR}/qps615-modules-out"

do_compile[lockfiles] = "${TMPDIR}/kernel-ext-module.lock"

do_compile:kalama() {
    cd ${WORKSPACE}/kernel-${PREFERRED_VERSION_linux-msm}/kernel_platform  && \
    BUILD_CONFIG=${KERNEL_BUILD_CONFIG} \
    EXT_MODULES=../../data-eth/drivers/qps615/src \
    ROOTDIR=${WORKSPACE}/ \
    ENABLE_DDK_BUILD=${DDK_BUILD} \
    TARGET_BOARD_PLATFORM=${TARGET_BOARD_PLATFORM} \
    VARIANT=${KERNEL_DEFCONFIG_VARIANT} \
    MODULE_OUT=${QPS615_MODULE_OUT} \
    OUT_DIR=${KERNEL_OUT_PATH}/ \
    ./build/build_module.sh
}

do_install:kalama() {
   install -d ${D}${base_libdir}/modules/${KERNEL_VERSION}
   for module_name in tc956x_pcie_eth ptp pps_core; do
     install -m 0644 ${QPS615_MODULE_OUT}/$module_name.ko ${D}${base_libdir}/modules/${KERNEL_VERSION}/$module_name.ko
   done  
   install -d ${D}${systemd_unitdir}/system/
   install -d ${D}${systemd_unitdir}/system/multi-user.target.wants/
   install -m 0644 ${UNPACKDIR}/qps615.service -D ${D}${systemd_unitdir}/system/qps615.service
   ln -sf -r ${D}${systemd_unitdir}/system/qps615.service \
	${D}${systemd_unitdir}/system/multi-user.target.wants/qps615.service
}

do_module_signing() {
    :
}

do_module_signing:kalama() {
   module_sig_hash=$(sed -n 's/^CONFIG_MODULE_SIG_HASH="\([^"]*\)"/\1/p' \
       ${KERNEL_PREBUILT_DISTDIR}/.config)
   test -n "$module_sig_hash"
   install -d ${WORKDIR}/signing-runtime/bin
   install -m 0755 ${QPS615_MODULE_OUT}/sign-file \
       ${WORKDIR}/signing-runtime/bin/sign-file
   ln -sfn ${KERNEL_PLATFORM_PATH}/prebuilts \
       ${WORKDIR}/signing-runtime/prebuilts
   for module_name in tc956x_pcie_eth ptp pps_core; do
       module_path=${PKGDEST}/${PN}${base_libdir}/modules/${KERNEL_VERSION}/$module_name.ko
       ${WORKDIR}/signing-runtime/bin/sign-file "$module_sig_hash" \
           ${KERNEL_PREBUILT_DISTDIR}/signing_key.pem \
           ${KERNEL_PREBUILT_DISTDIR}/signing_key.pem "$module_path"
   done
}
addtask module_signing after do_package before do_package_write_ipk

do_compile:kera() {
    cd ${KERNEL_PLATFORM_PATH}
    BUILD_CONFIG=${KERNEL_BUILD_CONFIG} \
    CONFIG_QPS615=y \
    EXT_MODULES=../../data-eth \
    ROOTDIR=${WORKSPACE}/ \
    MODULE_OUT=${WORKDIR}/../src/data-eth-modules-out \
    OUT_DIR=${KERNEL_OUT_PATH} \
    VARIANT=${KERNEL_DEFCONFIG_VARIANT} \
    TARGET_BOARD_PLATFORM=${TARGET_BOARD_PLATFORM} \
    ./build/build_module.sh
}
export LD_LIBRARY_PATH = "${KERNEL_OUT_PATH}dist"

do_install:kera() {
   # Strip debug symbols
   ${STRIP} --strip-debug ${WORKDIR}/../src/data-eth-modules-out/drivers/qps615/src/tc956x_pcie_eth.ko

   install -d ${D}${base_libdir}/modules/${KERNEL_VERSION}
   install -m 0644 ${WORKDIR}/../src/data-eth-modules-out/drivers/qps615/src/tc956x_pcie_eth.ko -D ${D}${base_libdir}/modules/${KERNEL_VERSION}/tc956x_pcie_eth.ko
   install -d ${D}${systemd_unitdir}/system
   install -d ${D}${systemd_unitdir}/system/multi-user.target.wants
   install -m 0644 ${UNPACKDIR}/qps615.service -D ${D}${systemd_unitdir}/system/qps615.service
   ln -sf -r ${D}${systemd_unitdir}/system/qps615.service \
	${D}${systemd_unitdir}/system/multi-user.target.wants/qps615.service
}

do_deploy() {
    install -d ${DEPLOYDIR}/kernel_modules
    for module_name in tc956x_pcie_eth ptp pps_core; do
        install -m 0644 ${QPS615_MODULE_OUT}/$module_name.ko \
            ${DEPLOYDIR}/kernel_modules/$module_name.ko
    done

    if [ -f ${WORKDIR}/data-eth-modules-out/drivers/qps615/src/tc956x_pcie_eth.ko ]; then
        cp -rp ${WORKDIR}/data-eth-modules-out/drivers/qps615/src/tc956x_pcie_eth.ko ${DEPLOYDIR}/kernel_modules
    fi
}
addtask do_deploy after do_install before do_package

pkg_postinst:${PN}:append:kalama() {
    if [ -z "$D" ]; then
        depmod -a ${KERNEL_VERSION}
    fi
}

FILES:${PN} += "${sysconfdir}/*"
FILES:${PN} += "${base_libdir}/modules/${KERNEL_VERSION}/*"
FILES:${PN}+="${systemd_unitdir}/system/qps615.service"
FILES:${PN}+="${systemd_unitdir}/system/multi-user.target.wants/qps615.service"
