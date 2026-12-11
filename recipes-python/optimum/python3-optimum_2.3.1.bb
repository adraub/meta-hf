SUMMARY = "Optimum Library is an extension of the Hugging Face Transformers library"
DESCRIPTION = "Optimum is an extension of Transformers, Diffusers, TIMM, and Sentence-Transformers, \
providing a set of optimization tools and enabling maximum efficiency to train and run models on \
targeted hardware."
HOMEPAGE = "https://github.com/huggingface/optimum"
BUGTRACKER = "https://github.com/huggingface/optimum/issues"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=86d3f3a95c324c9479bd8986968f4327"

SRC_URI[sha256sum] = "6bc1fed5574ac26e5bb89c6fcddf66826a46350fd2d82a318e888069383e8a8a"

inherit pypi python_setuptools_build_meta

RDEPENDS:${PN} += " \
    python3-huggingface-hub \
    python3-numpy \
    python3-pytorch \
    python3-transformers \
"
