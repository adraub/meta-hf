SUMMARY = "LeRobot: State-of-the-art Machine Learning for Real-World Robotics in PyTorch"
HOMEPAGE = "https://github.com/huggingface/lerobot"
LICENSE = "Apache-2.0 AND MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=733af4b435331309f29e08ecf75e1008"

inherit pypi python_setuptools_build_meta
SRC_URI[sha256sum] = "1fe5613ee2e336e76902348b85b3f691c7e9a0f27b9da2fa703291280a610fb2"

# cmake and setuptools are listed in upstream pyproject.toml only as build
# helpers for opencv-python-headless; on Yocto, python3-opencv is prebuilt
# by meta-oe's opencv recipe.
RDEPENDS:${PN} += " \
    python3-draccus \
    python3-einops \
    python3-filelock \
    python3-fsspec \
    python3-gymnasium \
    python3-huggingface-hub \
    python3-numpy \
    python3-opencv \
    python3-pillow \
    python3-pytorch \
    python3-requests \
    python3-safetensors \
    python3-termcolor \
    python3-torchvision \
    python3-tqdm \
"

PACKAGECONFIG ??= ""
PACKAGECONFIG[dataset] = ",,,python3-av python3-datasets python3-jsonlines python3-pandas python3-pyarrow python3-torchcodec"
PACKAGECONFIG[hardware] = ",,,python3-deepdiff python3-pynput python3-pyserial"
PACKAGECONFIG[viz] = ",,,python3-foxglove-sdk python3-rerun-sdk"
