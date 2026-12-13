SUMMARY = "Pydantic based models for Sigstore's protobuf specifications"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=45674e482567aa99fe883d3270b11184"

PYPI_PACKAGE = "sigstore_models"

inherit pypi python_pep517
SRC_URI[sha256sum] = "c766c09470c2a7e8a4a333c893f07e2001c56a3ff1757b1a246119f53169a849"

PEP517_BUILD_OPTS += "--skip-dependency-check"

DEPENDS += "python3-uv-build-native"

RDEPENDS:${PN} += "\
    python3-pydantic \
    python3-typing-extensions \
    "


