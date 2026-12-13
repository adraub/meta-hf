SUMMARY = "Download compute kernels."
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${UNPACKDIR}/LICENSE;md5=86d3f3a95c324c9479bd8986968f4327"

inherit pypi cargo python_maturin cargo-update-recipe-crates
SRC_URI[sha256sum] = "780883a7094c3c41004f8ef3865d2b0b1a9f1edd6df77dfd92b832948bf49d40"
SRC_URI += "file://LICENSE"

RDEPENDS:${PN} = "\
    python3-huggingface-hub \
    python3-pyyaml \
    python3-sigstore \
    python3-tomli \
    python3-tomlkit \
    python3-typing-extensions \
"

# Include the generated Rust crate dependencies
include ${BPN}-crates.inc
