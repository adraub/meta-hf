SUMMARY = "Foxglove Python SDK"
HOMEPAGE = "https://github.com/foxglove/foxglove-sdk"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://pyproject.toml;beginline=7;endline=7;md5=29c91c89ee62891477a1476375143bef"

PYPI_PACKAGE = "foxglove_sdk"
UPSTREAM_CHECK_PYPI_PACKAGE = "foxglove-sdk"

inherit pypi cargo python_maturin cargo-update-recipe-crates pkgconfig
SRC_URI[sha256sum] = "32f1066401c37538d478b4a8ecaaae4e9dd019f9f75d3ef47494bfe7d4273dee"

DEPENDS += " \
    cmake-native \
    protobuf-native \
"

export PROTOC = "${STAGING_BINDIR_NATIVE}/protoc"

include ${BPN}-crates.inc
