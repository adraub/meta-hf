SUMMARY = "An Opinionated Python RFC3161 Client"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=2ee41112a44fe7014dce33e26468ba93"

PYPI_PACKAGE = "rfc3161_client"

inherit pypi python_maturin cargo-update-recipe-crates pkgconfig
SRC_URI += "file://0001-Copy-cryptography-x509-source-from-python-cryptograp.patch"
SRC_URI[sha256sum] = "66997415086d2c6e5d57a2d315157b32a9c3f4f1312877ca8eb55e2e0ddf8ce4"

DEPENDS += "openssl openssl-native"

export OPENSSL_NO_VENDOR = "1"

# Map target triple for aarch64
export AARCH64_UNKNOWN_LINUX_GNU_OPENSSL_DIR = "${RECIPE_SYSROOT}/usr"
export AARCH64_UNKNOWN_LINUX_GNU_OPENSSL_INCLUDE_DIR = "${RECIPE_SYSROOT}/usr/include"
export AARCH64_UNKNOWN_LINUX_GNU_OPENSSL_LIB_DIR = "${RECIPE_SYSROOT}/usr/lib"

# Point host OpenSSL to native sysroot for build scripts
export X86_64_UNKNOWN_LINUX_GNU_OPENSSL_DIR = "${RECIPE_SYSROOT_NATIVE}/usr"
export X86_64_UNKNOWN_LINUX_GNU_OPENSSL_INCLUDE_DIR = "${RECIPE_SYSROOT_NATIVE}/usr/include"
export X86_64_UNKNOWN_LINUX_GNU_OPENSSL_LIB_DIR = "${RECIPE_SYSROOT_NATIVE}/usr/lib"

RDEPENDS:${PN} += "\
    python3-cryptography \
    "

include ${BPN}-crates.inc


