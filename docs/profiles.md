# AGL Profiles

The AGL Profiles cover the different use-cases that the AGL platform serves.\
This ranges from minimal systems, telematic systems, and more.\
Common to all of them is the use of the AGL APIs (agl-service-*).

All systems have the 'core' profile in common.\
This small set of libraries and binaries is the essential set including the AGL APIs that every AGL system needs.\
And the small set also contains a basic graphical system with wayland/weston.\
All other profiles reuse the 'core' profile.

The other profiles and their dependencies are currently:

* meta-agl-core
  * meta-agl-telematics-demo
  * meta-agl-demo

## meta-agl-core

This profile contains the following images:

* agl-image-boot
  * agl-image-minimal
  * agl-image-minimal-crosssdk
  * agl-image-weston

### agl-image-boot

This image is only meant to boot the target device and provide network, package-management and a shell.\
All other functionality needs to be installed at runtime through 'dnf' using the provided package feeds and package-groups (e.g. dnf install profile-graphical-qt5)

### agl-image-minimal

This is the smallest image that includes all (non-graphical) AGL APIs.

### agl-image-minimal-crosssdk

This is the SDK for systems without display including the AGL APIs.

### agl-image-weston

Pure wayland + weston image but with all AGL service APIs.

## meta-agl-telematics-demo

N.N.

## meta-agl-demo

This profile provides a reference or demo platform and applications for the AGL Distribution.\
The reference UI is part of the `meta-agl-demo` layer.

Part of this layer are the ffollowing images:

* agl-image-ivi
* agl-image-graphical-html5
* agl-image-graphical-qt5
* agl-image-graphical-qt5-crosssdk\
  (THIS IS THE SDK TARGET WE AIM TO USE FOR AGL-DEMO-PLATFORM IN THE END)
* agl-demo-platform
* agl-demo-platform-crosssdk
* agl-demo-platform-html5

All AGL APIs are included.

### agl-image-ivi

Basic image for baseline of AGL Distribution for IVI profile.

### agl-image-graphical-html5

An image containing all packages required to run web applications

### agl-image-graphical-qt5

Image with wayland/weston and the qt5 packages installed.

### agl-image-graphical-qt5-crosssdk

SDK based on agl-image-graphical-qt5 suitable for development under qt5.



TLDR:

```tree
        meta-agl/meta-agl-core/recipes-platform
|-- | images
|   |-- agl-image-agl-compositor.bb
|   |-- agl-image-boot.bb
|   |-- agl-image-boot.inc
|   |-- agl-image-core-autobuilder.bb
|   |-- agl-image-minimal.bb
|   |-- agl-image-minimal-crosssdk.bb
|   |-- agl-image-minimal-crosssdk.inc
|   |-- agl-image-minimal.inc
|   |-- agl-image-weston.bb
|   |-- agl-image-weston.inc
|   |-- core-image-weston_aglcore.inc
|   |-- core-image-weston.bbappend
`-- packagegroups
    |-- packagegroup-agl-core-boot.bb
    |-- packagegroup-agl-core-connectivity.bb
    |-- packagegroup-agl-core-devel.bb
    |-- packagegroup-agl-core-os-commonlibs.bb
    |-- packagegroup-agl-core-security.bb
    |-- packagegroup-agl-graphical-multimedia.bb
    |-- packagegroup-agl-graphical-weston.bb
    |-- packagegroup-agl-image-boot.bb
    |-- packagegroup-agl-image-minimal.bb
    `-- packagegroup-agl-profile-graphical.bb


        meta-agl-demo/recipes-platform
|-- images
|   |-- agl-demo-platform.bb -> agl-ivi-demo-platform.bb
|   |-- agl-demo-platform-crosssdk.bb -> agl-ivi-demo-platform-crosssdk.bb
|   |-- agl-demo-platform-html5.bb -> agl-ivi-demo-platform-html5.bb
|   |-- agl-image-graphical-html5.bb
|   |-- agl-image-graphical-qt5-crosssdk.bb
|   |-- agl-image-ivi.bb
|   |-- agl-image-ivi-crosssdk.bb
|   |-- agl-ivi-demo-platform.bb
|   |-- agl-ivi-demo-platform-crosssdk.bb
|   `-- agl-ivi-demo-platform-html5.bb
`-- packagegroups
    |-- packagegroup-agl-demo.bb
    |-- packagegroup-agl-demo-platform.bb
    |-- packagegroup-agl-demo-platform-html5.bb
    |-- packagegroup-agl-graphical-weston_agldemo.inc
    |-- packagegroup-agl-graphical-weston.bbappend
    |-- packagegroup-agl-image-ivi.bb
    |-- packagegroup-agl-image-ivi.bbappend
    |-- packagegroup-agl-ivi-connectivity.bb
    |-- packagegroup-agl-ivi-graphics.bb
    |-- packagegroup-agl-ivi-identity.bb
    |-- packagegroup-agl-ivi-multimedia.bb
    |-- packagegroup-agl-ivi-navigation.bb
    |-- packagegroup-agl-ivi-services.bb
    |-- packagegroup-agl-networking.bb
    |-- packagegroup-agl-profile-cluster.bb
    |-- packagegroup-agl-profile-cluster-qt5.bb
    |-- packagegroup-agl-profile-cluster-qtcompositor.bb
    |-- packagegroup-agl-profile-graphical-html5.bb
    |-- packagegroup-agl-profile-graphical-qt5.bb
    |-- packagegroup-agl-profile-telematics.bb
    |-- packagegroup-agl-source-han-sans-ttf-fonts.bb
    |-- packagegroup-agl-speech-services.bb
    |-- packagegroup-agl-telematics-demo-platform.bb
    |-- packagegroup-agl-ttf-fonts.bb
    |-- packagegroup-hmi-framework.bb
    `-- packagegroup-qt5-toolchain-target.bbappend
```
