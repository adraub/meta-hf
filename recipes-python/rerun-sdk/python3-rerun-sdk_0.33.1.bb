SUMMARY = "The Rerun Logging SDK"
HOMEPAGE = "https://www.rerun.io"
LICENSE = "MIT OR Apache-2.0"
LIC_FILES_CHKSUM = " \
    file://../LICENSE-MIT;md5=1c8a53147be1afc2cb244de414926445 \
    file://../LICENSE-APACHE;md5=8f7bb094c7232b058c7e9f2e431f389c \
"

SRC_URI = " \
    git://github.com/rerun-io/rerun.git;protocol=https;nobranch=1 \
    file://0001-Cargo.lock-bump-ethnum-to-1.5.3.patch;patchdir=.. \
"
SRCREV = "e65c8641a9d10196bf4402b73f5c96b7d8ace02f"

S = "${UNPACKDIR}/${BP}/rerun_py"
CARGO_LOCK_SRC_DIR = "${UNPACKDIR}/${BP}"

inherit cargo python_maturin cargo-update-recipe-crates pkgconfig

DEPENDS += " \
    protobuf-native \
"

export PROTOC = "${STAGING_BINDIR_NATIVE}/protoc"
export RERUN_ALLOW_MISSING_BIN = "1"

RDEPENDS:${PN} += " \
    python3-attrs \
    python3-numpy \
    python3-pillow \
    python3-psutil \
    python3-pyarrow \
    python3-typing-extensions \
"

include ${BPN}-crates.inc
