SUMMARY = "PyTorch Image Models."
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=7594ac8072ac2e8f089e7382bff353ce"

inherit pypi python_pdm
SRC_URI[sha256sum] = "f9d2e6f7132250779967ffbe79bfd9502aa45f10ea69eb1b4c73e9840cfd2041"

RDEPENDS:${PN} += " \
    python3-huggingface-hub \
    python3-pytorch \
    python3-pyyaml \
    python3-safetensors \
    python3-torchvision \
"

