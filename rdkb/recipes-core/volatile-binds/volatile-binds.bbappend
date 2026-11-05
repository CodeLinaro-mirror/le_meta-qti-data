VOLATILE_BINDS_append = "\
/systemrw/dibbler /etc/dibbler\n\
"

do_compile:append () {
    if [ -e systemrw-dibbler.service ]; then
        sed -i \
            -e "s|ExecStart=/sbin/mount-copybind /systemrw/dibbler /etc/dibbler$|ExecStart=/sbin/mount-copybind /systemrw/dibbler /etc/dibbler dir|" \
            -e "s|ExecStop=/sbin/umount-copybind /etc/dibbler$|ExecStop=/sbin/umount-copybind /etc/dibbler dir|" \
            systemrw-dibbler.service
    fi
}
