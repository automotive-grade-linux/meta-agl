# Makefile
#

KDIR := ${STAGING_KERNEL_DIR}
SRC := $(shell pwd)


obj-m := mostcore.o
mostcore-y := core.o

all:
	$(MAKE) -C $(KERNEL_SRC) M=$(SRC) modules

modules_install:
	$(MAKE) -C $(KERNEL_SRC) M=$(SRC) modules_install

clean:
	$(MAKE) -C $(KERNEL_SRC) M=$(SRC) clean
