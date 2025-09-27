SUMMARY = "Various additional EVerest modules"
HOMEPAGE = "https://github.com/mhei/everest-mhei"
LICENSE = "GPL-3.0-only"
LIC_FILES_CHKSUM = "file://LICENSE;md5=1ebbd3e34237af26da5dc08a4e440464"

SRC_URI = " \
    git://github.com/mhei/everest-mhei.git;branch=main;protocol=https \
"

SRCREV = "3ff3eb53ab6993fd153592e68cf43f3a4e518846"
PV = "2025.08.0+git${SRCPV}"

S = "${WORKDIR}/git"

inherit cmake pkgconfig python3native

DEPENDS = " \
    everest-core \
    evcli-native \
    libbaptismdata \
    libevdev \
    libgpiod \
"

INSANE_SKIP:${PN} = "already-stripped useless-rpaths arch file-rdeps"

EXTRA_OECMAKE += " \
    -DDISABLE_EDM=ON \
    -Deverest-mhei_USE_PYTHON_VENV=OFF \
"

FILES:${PN} += " ${datadir}/everest"

do_install:append() {
    # don't install example configuration
    rm -rf ${D}${sysconfdir}/everest

    # version_information.txt from multiple repositories are in conflict
    rm -f ${D}${datadir}/everest/version_information.txt
}
