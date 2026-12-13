kas shell check-layer.yaml -c '
  yocto-check-layer \
    --no-auto \
    --no-auto-dependency \
    --dependency \
      layers/meta-openembedded/meta-oe \
      layers/meta-openembedded/meta-python \
      layers/meta-openembedded/meta-networking \
      layers/meta-openembedded/meta-filesystems \
      layers/meta-virtualization \
      layers/meta-python-ai \
    --additional-layers \
      layers/meta-openembedded/meta-multimedia \
      layers/meta-clang-revival \
    --machines qemux86-64 qemuarm64 \
    -o yocto-check-layer.log \
    ../..
'
