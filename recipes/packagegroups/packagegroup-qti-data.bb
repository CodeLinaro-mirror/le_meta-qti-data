SUMMARY = "DATA open source package groups"
LICENSE = "BSD-3-Clause"
PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

PROVIDES = "${PACKAGES}"

PACKAGES = ' \
    ${MLPREFIX}packagegroup-qti-data \
    '

# The following packages are optional and can be added if needed:
# datarmnet-ext, aquantia, iproute2-tc, tcpdump, iproute2
# dnsmasq, bridge-utils, conntrack-tools, data-ipa-cfg-mgr

RDEPENDS:packagegroup-qti-data = ' \
    dataipa \
    datarmnet \
    datarmnet-ext \
    aquantia \
    iproute2-tc \
    tcpdump \
    iproute2 \
    iptables \
    dnsmasq \
    bridge-utils \
    conntrack-tools \
    nftables \
    eth-sdk-dlkm \
    data-ipa-cfg-mgr \
    qca-nss-ecm \
    mosquitto \
    phytool \
    '
RDEPENDS:packagegroup-qti-data:append:echo = "data-devicetree qca-nss-sfe miniupnpd rtsp-alg usp-pa"
RDEPENDS:packagegroup-qti-data:remove:echo = "aquantia tcpdump iproute2 dnsmasq bridge-utils data-ipa-cfg-mgr"
# sa535m enables ECM, so data-ipa-cfg-mgr is not required
RDEPENDS:packagegroup-qti-data:remove:sa535m = "data-ipa-cfg-mgr mosquitto"
RDEPENDS:packagegroup-qti-data:append:sa535m = " data-devicetree hostap"
RDEPENDS:packagegroup-qti-data:append:echo = " ipa-qos-hal"
# Runtime IP log anonymization level (kernel side)
RDEPENDS:packagegroup-qti-data:append:anonymize-ip-addr = " qc-anonymize"
RDEPENDS:packagegroup-qti-data:append:sa535m = " ipa-qos-hal"
