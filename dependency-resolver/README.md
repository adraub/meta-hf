Those scripts allow to verify the consistency of the python3 recipes

## check_rdepends_pypi:

Verifies if minimal rdepends is coherent with the pypi deps (for all python3 recipe of the recipe-python folder that contain their PV in their name)

```bash
find recipes-python -type f -name "*_[0-9]*.bb" -exec python3 dependency-resolver/check_rdepends_pypi.py {} \;
```

## get-latest-eligible-versions

Resolve newest python3 packages version of meta-hf against versions of their dependencies in external yocto layers

```bash
./get-latest-eligible-versions.sh
```