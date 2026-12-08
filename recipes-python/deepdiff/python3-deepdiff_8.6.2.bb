SUMMARY = "Deep Difference and Search of any Python object/data"
HOMEPAGE = "https://github.com/seperman/deepdiff"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=e198d0e743566d10838655404b7363c0"

inherit pypi python_flit_core
SRC_URI[sha256sum] = "186dcbd181e4d76cef11ab05f802d0056c5d6083c5a6748c1473e9d7481e183e"

RDEPENDS:${PN} += " \
    python3-orderly-set \
"
