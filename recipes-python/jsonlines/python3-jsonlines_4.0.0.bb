SUMMARY = "Library with helpers for the jsonlines file format"
HOMEPAGE = "https://github.com/wbolster/jsonlines"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE.rst;md5=47d680878f198692f31336bbb559af3e"

inherit pypi python_setuptools_build_meta
SRC_URI[sha256sum] = "0c6d2c09117550c089995247f605ae4cf77dd1533041d366351f6f298822ea74"

RDEPENDS:${PN} += " \
    python3-attrs \
"
