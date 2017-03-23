# back port from poky
## gstreamer 
   src: poky/meta/recipes-multimedia/gstreamer/ ae9b341ecfcc60e970f29cfe04306411ad26c0cf

# port from meta-linaro
## python-wand
   python-wand native is mandatory for optee-os recipes

   src: meta-linaro/meta-optee/recipes-devtools/python/python-wand_0.4.3.bb b6d0b81584c3395708b27ffe7b8fe248ef674839

# port from meta-openembedded
## imagemagick
   python-wand 0.4.3 (and newer) is incompatible with imagemagick >= 7.0, 
   so we need to backport imagemagick 6.
   imagemagick 6.9.2 DEPENDS on virtual/fftw (provides by fftw on krogoth),
   so we need to add PROVIDES = "virtual/fftw" to fftw recipes.
   
   src:meta-openembedded/meta-oe/recipes-support/imagemagick/imagemagick_6.9.2.bb 55c8a76da5dc099a7bc3838495c672140cedb78e
