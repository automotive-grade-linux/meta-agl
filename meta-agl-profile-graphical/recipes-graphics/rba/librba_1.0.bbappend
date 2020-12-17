FILESEXTRAPATHS_append := ":${THISDIR}/${PN}"

do_install_append() {
	install -m 0755 ${WORKDIR}/git/src/view/RBAAreaSet.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/core/model/RBAAllocatableSet.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/core/model/RBARuleObject.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/core/model/RBANamedElement.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/public/RBADllExport.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/core/model/RBAContentSet.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/core/model/RBAAbstractAllocatable.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/core/model/RBAConstraint.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/view/RBAViewContentSet.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/sound/RBAZoneSet.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/core/model/RBAModelElement.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/core/model/RBAAbstractContent.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/sound/RBASoundContentSet.hpp ${D}${includedir}

	install -m 0755 ${WORKDIR}/git/src/core/logic/RBARequestQueMember.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/core/logic/RBAResultSet.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/core/model/RBAContentStatusType.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/core/logic/RBAContentStatus.hpp ${D}${includedir}
	install -m 0755 ${WORKDIR}/git/src/core/logic/RBAResultImpl.hpp ${D}${includedir}
}
