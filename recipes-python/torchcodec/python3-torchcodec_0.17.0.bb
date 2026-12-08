SUMMARY = "A video decoder for PyTorch"
HOMEPAGE = "https://github.com/pytorch/torchcodec"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=462d3a8d65113444c5e25ef58821aebe"

SRC_URI = "git://github.com/pytorch/torchcodec.git;protocol=https;nobranch=1"
SRCREV = "d9dc54238e173000bc3969eb3959777026ff9ae8"

inherit python_setuptools_build_meta pkgconfig

PACKAGECONFIG ??= "jpeg png"
PACKAGECONFIG[jpeg] = "-DTORCHCODEC_BUILD_JPEG=ON,-DTORCHCODEC_BUILD_JPEG=OFF,jpeg"
PACKAGECONFIG[png] = "-DTORCHCODEC_BUILD_PNG=ON,-DTORCHCODEC_BUILD_PNG=OFF,libpng"
PACKAGECONFIG[webp] = "-DTORCHCODEC_BUILD_WEBP=ON,-DTORCHCODEC_BUILD_WEBP=OFF,libwebp"

export BUILD_VERSION = "${PV}"
export ENABLE_CUDA = ""
export TORCHCODEC_DISABLE_COMPILE_WARNING_AS_ERROR = "ON"
export TORCHCODEC_BUILD_IMAGE = "OFF"
export I_CONFIRM_THIS_IS_NOT_A_LICENSE_VIOLATION = "1"

export CMAKE_ARGS = " \
    -DCMAKE_SYSTEM_NAME=Linux \
    -DCMAKE_SYSTEM_PROCESSOR=${TARGET_ARCH} \
    -DCMAKE_FIND_ROOT_PATH=${STAGING_DIR_TARGET} \
    -DCMAKE_FIND_ROOT_PATH_MODE_PROGRAM=NEVER \
    -DCMAKE_FIND_ROOT_PATH_MODE_LIBRARY=ONLY \
    -DCMAKE_FIND_ROOT_PATH_MODE_INCLUDE=ONLY \
    -DCMAKE_FIND_ROOT_PATH_MODE_PACKAGE=ONLY \
    -DTorch_DIR=${STAGING_DIR_TARGET}${PYTHON_SITEPACKAGES_DIR}/torch/share/cmake/Torch \
    ${PACKAGECONFIG_CONFARGS} \
"

DEPENDS += " \
    cmake-native \
    ffmpeg \
    gflags \
    ninja-native \
    python3-pybind11 \
    python3-pybind11-native \
    python3-pytorch \
    python3-scikit-build-core-native \
"

RDEPENDS:${PN} += " \
    ffmpeg \
    python3-pytorch \
"

# Fixes QA Issue: libtorchcodec_pybind_ops.so
# contained in package python3-torchcodec requires libtorch.so,
# but no providers found in RDEPENDS:python3-torchcodec? [file-rdeps]
SKIP_FILEDEPS:${PN} = '1'
