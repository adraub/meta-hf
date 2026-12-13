SUMMARY = "An Opinionated Python RFC3161 Client"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=2ee41112a44fe7014dce33e26468ba93"

PYPI_PACKAGE = "rfc3161_client"

inherit pypi python_maturin cargo-update-recipe-crates pkgconfig
SRC_URI += " \
    git://github.com/pyca/cryptography.git;protocol=https;nobranch=1;tag=50.0.1;name=cryptography-x509;destsuffix=cryptography \
"
SRC_URI[sha256sum] = "66997415086d2c6e5d57a2d315157b32a9c3f4f1312877ca8eb55e2e0ddf8ce4"
SRCREV_cryptography-x509 = "ffde75a2b594822c740a2e4748b56c00548302bf"

# cargo_common_do_patch_paths points [patch."https://github.com/pyca/cryptography.git"]
# to the unpacked repo root (${UNPACKDIR}/cryptography), which is a virtual Cargo
# workspace manifest. Point it to the cryptography-x509 workspace member instead.
fix_cryptography_x509_cargo_patch() {
    sed -i 's|path = "${UNPACKDIR}/cryptography"|path = "${UNPACKDIR}/cryptography/src/rust/cryptography-x509"|' ${CARGO_HOME}/config.toml
}
do_configure[postfuncs] += "fix_cryptography_x509_cargo_patch"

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


