require ccsp_common.inc

FILESEXTRAPATHS_prepend := "${THISDIR}/${PN}:"
CFLAGS_remove = " -DFEATURE_RDKB_INTER_DEVICE_MANAGER"
CFLAGS_append = " -D_PLATFORM_SDX_ "
DEPENDS += " glib-2.0 "
CFLAGS_append += " -Dstrlcpy=g_strlcpy -Dstrlcat=g_strlcat "

DEPENDS += "systemd"
LDFLAGS_append = " -lsystemd"
CFLAGS_append += " ${@bb.utils.contains('DISTRO_FEATURES', 'guest_wifi', ' -DGUEST_WIFI ', '', d)}"
CFLAGS_append = " ${@bb.utils.contains('DISTRO_FEATURES', 'syslog-ng', ' -D_SYSLOG_NG ', '', d)}"

SRC_URI += " \
    file://00001-qti-wanmanager_bringup.patch \
    file://00002-qti-WanManager_ethwan_v4_bringup.patch \
    file://00003-qti-WanManager_DNSProxy_bringup.patch \
    file://00004-qti-WanManager_v6_bringup_support.patch \
    file://00005-qti-WanManager_sysevent_get_wanifname.patch \
    file://00006-qti-WanManager_cellular_v6address_stabilize.patch \
    file://00007-qti-wanmanager_automated_usb_tethering.patch \
    file://00008-IPPT-changes-for-wan-manager.patch \
    file://00009-qti-WanManager-remove-ippt-ipa-ippass-calls.patch \
    file://00010-qti-Wanmanager-AddressReconf-brlan0-old-ipv6-not-deleting.patch \
    file://00011-qti-Wanmanager_handle_IPv6nei.patch \
    file://00012-qti-WanManager_address_reconf.patch \
    file://00013-qti-WanManager_cellular_mtu_fix.patch \
    file://00014-qti-WanManager_v6address_eth1_wan_accept_ra_pinfo.patch \
    file://00015-qti-Wanmanager-kill-6brd.patch \
    file://00016-qti-Wanmanager-eth1-auto-bringup-on-bind.patch \
    file://00017-qti-Wanmanager-RTSP-module-check.patch \
    file://00018-qti-WanManager-IPPT-Default-Route-Fix.patch \
    file://00019-qti-packet-stats-changes-for-wan-manager.patch \
    file://00020-qti-wanmanager_ECM-PerIP-Stats-Integration.patch \
    file://00021-qti-Wanmanager-DeviceMode-support.patch \
    file://00022-qti-Wanmanager-DNS_proxy_enable.patch \
    file://00023-qti-Wanmanager-eth1-bringup-delay.patch \
    file://00024-qti-wanmanager_usb_tether_interface_fix.patch \
    file://00025-qti-wanmanager-fix-for-ip-neighbor-table-showing-deprecated-ipv6-as-reachable.patch \
    file://00026-qti-Wanmanager-fix-usb-teardown-on-eth1-unplug.patch \
    file://00027-qti-Wanmanager-ippt-dummyip-status-fix.patch \
    file://00028-qti-wanmanager-Fix_for_zebra_update_issue.patch \
    file://00029-qti-Wanmanager-packet-stats-handling-for-WLAN-clients.patch \
    file://00030-qti-Wanmanager_lan_client_boot_kpi.patch \
    file://00031-qti-Wanmanager_IP_mode_issue_fix.patch \
    file://00032-qti-Wanmanager-timestamp_Fix.patch \
    file://00032-qti-Wanmanager_dhcpmanager_compile_fix.patch \
    file://00034-qti-Wanmanager_Cellular_bringup_with_no_DNS.patch \
    file://00035-qti-Wanmanager_ethwan_slaac_support.patch \
    file://00036-qti-Wanmanager-skip-eth1-bridge-add-when-vlan-enabled.patch \
    file://00037-qti-Wanmanager_RelayMode_support.patch \
    file://00038-qti-Wanmanager_cpu_utilization_fix.patch \
    file://00039-qti-wanmanager-ECM-eth-backhaul.patch \
    file://00040-qti-Wanmanager_VLAN_WAN_eth_accept_ra_fix.patch \
    file://00041-qti-Wanmanager-packet-stats-ipv4-mark-fix-and-firewall-chain-stats.patch \
    file://00042-qti-Wanmanager_cellular_bringup_delay_fix.patch \
    file://00043-qti-Wanmanager_IP.Mode-support-for-Eth-WAN-SLAAC.patch \
    file://00044-qti-Wanmanager-skip-dibbler-client-when-slaac.patch \
    file://00046-qti-Wanmanager-threads-optimization.patch \
    file://00047-qti-Wanmanager_eth1-lan-wan-bind-unbind-admin-down-handling.patch \
    file://00048-qti-Wanmanager_ipv6_only_mode_client_issue.patch \
"

LDFLAGS_append = " -L${STAGING_LIBDIR} -lglib-2.0 "
LDFLAGS_append = " ${@bb.utils.contains('DISTRO_FEATURES', 'RbusBuildFlagEnable', '-lrbus', '', d)}"

do_configure_prepend() {

        if ${@bb.utils.contains('DISTRO_FEATURES', 'rdkb_wan_manager', 'false', 'true', d)}; then

        (python ${STAGING_BINDIR_NATIVE}/dm_pack_code_gen.py ${S}/config/RdkWanManager.xml ${S}/source/WanManager/dm_pack_datamodel.c)

        fi

}

