SUMMARY = "A standard API for reinforcement learning and a diverse set of reference environments (formerly Gym)."
HOMEPAGE = "https://farama.org"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ba4319e0c24f35335bc6b4f6fc0df890"

inherit pypi python_setuptools_build_meta
SRC_URI[sha256sum] = "9754f630a32abfdbb76386abe1bc1e706c982db2d62dfa119c9952eb2de7697d"

RDEPENDS:${PN} += " \
    python3-cloudpickle \
    python3-farama-notifications \
    python3-numpy \
    python3-typing-extensions \
"
