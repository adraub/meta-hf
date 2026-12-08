SUMMARY = "Notifications for all Farama Foundation maintained libraries."
HOMEPAGE = "https://github.com/Farama-Foundation/Farama-Notifications"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=8c2c6a28381e9b8f1c51189c1f5fc638"

inherit pypi python_setuptools_build_meta
SRC_URI[sha256sum] = "b19acac4bb41d76e59e03394b5dd165f4761c86fa327f56307a35cbee3b60158"

DEPENDS += "python3-wheel-native"