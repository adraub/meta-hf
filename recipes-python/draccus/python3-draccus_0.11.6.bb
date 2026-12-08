SUMMARY = "A slightly opinionated framework for simple dataclass-based configurations based on Pyrallis."
HOMEPAGE = "https://github.com/dlwh/draccus"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=a33a3869ed35870f93bc9ac958417b48"

inherit pypi python_setuptools_build_meta
SRC_URI[sha256sum] = "d134f576a1f4febd93c6b200df7f92e5febffe9efdc0a5f381bf50c2e0568a39"

RDEPENDS:${PN} += " \
    python3-mergedeep \
    python3-pyyaml \
    python3-toml \
    python3-typing-inspect \
"
