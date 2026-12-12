SUMMARY = "k-bit optimizers and matrix multiplication routines for PyTorch"
DESCRIPTION = "bitsandbytes enables accessible large language models via k-bit quantization for PyTorch."
HOMEPAGE = "https://github.com/bitsandbytes-foundation/bitsandbytes"
SECTION = "devel/python"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=901f6cd9846257b3a9c69dbd0a49caf1"

SRC_URI = "git://github.com/bitsandbytes-foundation/bitsandbytes.git;protocol=https;branch=main;tag=${PV}"
SRCREV = "29e6264c971d7da0f1737466eab600a4d7e8ce49"

inherit cmake python_setuptools_build_meta

DEPENDS += " \
    python3-scikit-build-core-native \
    python3-trove-classifiers-native \
"

# Default to CPU backend; override via PACKAGECONFIG in a .bbappend for CUDA/HIP.
PACKAGECONFIG ??= "cpu openmp"
PACKAGECONFIG[cpu] = "-DCOMPUTE_BACKEND=cpu,,,"
PACKAGECONFIG[cuda] = "-DCOMPUTE_BACKEND=cuda,,cuda-toolkit,"
PACKAGECONFIG[hip] = "-DCOMPUTE_BACKEND=hip,,,"
PACKAGECONFIG[openmp] = ",,gcc-runtime,libgomp"

EXTRA_OECMAKE += " \
    -DCMAKE_BUILD_TYPE=Release \
"

# CMake builds libbitsandbytes_*.so directly into ${S}/bitsandbytes/.
# We run Yocto's cross-compiling cmake class first, then build the Python wheel
# with BNB_SKIP_CMAKE=1 so setuptools packages the prebuilt shared library without
# invoking a second host-side CMake build.
do_configure() {
    cmake_do_configure
}

do_compile() {
    cmake_do_compile
    export BNB_SKIP_CMAKE=1
    python_pep517_do_compile
}

do_install() {
    python_pep517_do_install
}

# bitsandbytes loads libbitsandbytes_*.so via ctypes at runtime; keep unversioned .so in ${PN}.
FILES:${PN} += "${PYTHON_SITEPACKAGES_DIR}/bitsandbytes/libbitsandbytes*.so"
INSANE_SKIP:${PN} += "dev-so"

RDEPENDS:${PN} += " \
    python3-numpy \
    python3-pytorch \
"
