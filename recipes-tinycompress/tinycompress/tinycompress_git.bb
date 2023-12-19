inherit autotools pkgconfig

DESCRIPTION = "Tinycompress Library"
LICENSE = "BSD-3-Clause & LGPL-2.1-only"
LIC_FILES_CHKSUM += "file://compress.c;beginline=5;endline=6;md5=f7d7b4acc5a50979ceb1b90726ef1489 \
                     file://include/tinycompress/tinycompress.h;beginline=4;endline=5;md5=f7d7b4acc5a50979ceb1b90726ef1489"

FILESPATH =+ "${WORKSPACE}/:"
SRC_URI += "file://audio/opensource/tinycompress/"

S = "${WORKDIR}/audio/opensource/tinycompress"
PR = "r0"
PV = "1.0"

DEPENDS = "virtual/kernel glib-2.0"

EXTRA_OECONF += "--with-glib"

SOLIBS = ".so"

FILES_SOLIBSDEV = ""
