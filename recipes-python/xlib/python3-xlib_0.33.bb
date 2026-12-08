SUMMARY = "Python X Library"
HOMEPAGE = "https://github.com/python-xlib/python-xlib"
LICENSE = "LGPL-2.1-or-later"
LIC_FILES_CHKSUM = "file://LICENSE;md5=8975de00e0aab10867abf36434958a28"

PYPI_PACKAGE = "python-xlib"
PYPI_PACKAGE_SDIST = "python-xlib"

inherit pypi python_setuptools_build_meta
SRC_URI += "file://0001-setup.py-remove-pkg_resources-and-setup_requires.patch"
SRC_URI[sha256sum] = "55af7906a2c75ce6cb280a584776080602444f75815a7aff4d287bb2d7018b32"

RDEPENDS:${PN} += " \
    python3-six \
"
