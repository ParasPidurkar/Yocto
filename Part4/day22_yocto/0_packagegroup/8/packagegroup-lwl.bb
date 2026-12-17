Example of Package Group
------------------------

packagegroup-custom.bb:

DESCRIPTION = "My Custom Package Groups"

     inherit packagegroup

     PACKAGES = "\
         ${PN}-apps \
         ${PN}-tools \
         "

     RDEPENDS_${PN}-apps = "\
         dropbear \
         portmap \
         psplash"

     RDEPENDS_${PN}-tools = "\
         oprofile \
         oprofileui-server \
         lttng-tools"

     RRECOMMENDS_${PN}-tools = "\
         kernel-module-oprofile"

two package group packages are created with their dependencies and their recommended package dependencies listed: packagegroup-custom-apps, and packagegroup-custom-tools.

To build an image using these package group packages, you need to add packagegroup-custom-apps and/or packagegroup-custom-tools to IMAGE_INSTALL.
