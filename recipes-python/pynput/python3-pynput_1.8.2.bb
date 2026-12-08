SUMMARY = "Monitor and control user input devices"
HOMEPAGE = "https://github.com/moses-palmer/pynput"
LICENSE = "LGPL-3.0-only"
LIC_FILES_CHKSUM = "file://COPYING.LGPL;md5=842cde07e591755fb3bb3a498c6ed3f0"

inherit pypi python_setuptools_build_meta
SRC_URI += "file://0001-setup.py-remove-setup_requires.patch"
SRC_URI[sha256sum] = "f493c87157cd3861b4468f7f896857051762f44ed26f1b641e7cc5840a457087"

RDEPENDS:${PN} += " \
    python3-evdev \
    python3-six \
    python3-xlib \
"

# Excluded recipes:
# python3-enum34: py3.4 backport
# python3-pyobjc-framework-applicationservices & python3-pyobjc-framework-quartz are MacOS only
