SUMMARY = "A video and audio decoder for PyTorch"
HOMEPAGE = "https://github.com/meta-pytorch/torchcodec"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=462d3a8d65113444c5e25ef58821aebe"

DEPENDS = " \
    ffmpeg \
    ninja-native \
    python3-cmake-native \
    python3-pytorch \
    python3-pytorch-native \
    python3-scikit-build-core-native \
"

inherit pkgconfig cmake python_setuptools_build_meta python3native

SRC_URI = "git://github.com/meta-pytorch/torchcodec.git;protocol=https;nobranch=1;tag=v${PV}"
SRCREV = "6902b223f2f08b8af41a7f65b9f7a8b15d634234"

export BUILD_VERSION = "${PV}"
export I_CONFIRM_THIS_IS_NOT_A_LICENSE_VIOLATION = "1"
export ENABLE_CUDA = "0"
export TORCHCODEC_DISABLE_COMPILE_WARNING_AS_ERROR = "ON"
export TORCHCODEC_BUILD_IMAGE = "OFF"

CXXFLAGS += " \
    -I${STAGING_INCDIR}/${PYTHON_DIR} \
    -I${STAGING_INCDIR}/torch/csrc/api/include \
"

export CMAKE_ARGS = " \
    -DCMAKE_TOOLCHAIN_FILE=${WORKDIR}/toolchain.cmake \
    -DCMAKE_MAKE_PROGRAM=${STAGING_BINDIR_NATIVE}/ninja \
    -DPKG_CONFIG_EXECUTABLE=${STAGING_BINDIR_NATIVE}/pkg-config \
    -DPython_HOST_EXECUTABLE=${STAGING_BINDIR_NATIVE}/python3-native/python3 \
    -DPython_EXECUTABLE=${STAGING_BINDIR_NATIVE}/python3-native/python3 \
    -DPython3_EXECUTABLE=${STAGING_BINDIR_NATIVE}/python3-native/python3 \
    -DTorch_DIR=${RECIPE_SYSROOT}${PYTHON_SITEPACKAGES_DIR}/torch/share/cmake/Torch \
"

OECMAKE_C_COMPILER:prepend = "${STAGING_BINDIR_TOOLCHAIN}/"
OECMAKE_CXX_COMPILER:prepend = "${STAGING_BINDIR_TOOLCHAIN}/"

do_compile:prepend() {
    sed -i 's: ${STAGING_DIR_NATIVE} : :' ${WORKDIR}/toolchain.cmake
}

RDEPENDS:${PN} += " \
    ffmpeg \
    python3-pytorch \
"

SKIP_FILEDEPS:${PN} = "1"
