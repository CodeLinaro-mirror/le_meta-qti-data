DEPENDS += "virtual/kernel"

# sa535m: build iptables against nftables (libnftnl) so the iptables/ip6tables
# binaries symlink to xtables-nft-multi instead of the legacy xtables backend.
PACKAGECONFIG:append:sa535m = " libnftnl"

# Upstream install-exec-hook links both iptables* and ip6tables* to xtables-legacy-multi.
# The recipe re-points only iptables/-save/-restore to nft; fix up ip6tables the same way.
do_install:append:sa535m() {
    if ${@bb.utils.contains('PACKAGECONFIG', 'libnftnl', 'true', 'false', d)} ; then
        ln -sf ${sbindir}/xtables-nft-multi ${D}${sbindir}/ip6tables
        ln -sf ${sbindir}/xtables-nft-multi ${D}${sbindir}/ip6tables-save
        ln -sf ${sbindir}/xtables-nft-multi ${D}${sbindir}/ip6tables-restore
    fi
}

FILESEXTRAPATHS:prepend:mdm := "${THISDIR}/files:"
SRC_URI:append:mdm = " \
        file://103-ubicom32-nattype_lib.patch \
"
#Leading space before cflag is compulsory. Otherwise it is getting added to existing flag.
CFLAGS:append:mdm = " -I${STAGING_KERNEL_BUILDDIR}/usr/include/linux/netfilter_ipv4"