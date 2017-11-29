FILESEXTRAPATHS_prepend := "${THISDIR}/files:"

#-------------------------------------------------------------------------
# Fixes for CVE-2017-1000364 by backporting the upstream patches, and
# for M3 audio output quality issue.
SRC_URI_append = "\
       file://0001-mm-larger-stack-guard-gap-between-vmas.patch \
       file://0002-Allow-stack-to-grow-up-to-address-space-limit.patch \
       file://0003-mm-fix-new-crash-in-unmapped_area_topdown.patch \
       file://0001-dmaengine-rcar-dmac-ensure-CHCR-DE-bit-is-actually-0.patch \
       file://0002-dmaengine-rcar-dmac-use-TCRB-instead-of-TCR-for-resi.patch \
       file://0003-ASoC-rcar-revert-IOMMU-support-so-far.patch \
       "
