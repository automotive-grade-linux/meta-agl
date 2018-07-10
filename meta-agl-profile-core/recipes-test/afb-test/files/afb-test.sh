#!/bin/bash -x

DEFAULT_BINDING_INSTALL_DIR=$(pkg-config --variable binding_install_dir afb-daemon)
BINDER=$(command -v afb-daemon)
CLIENT=$(command -v afb-client-demo)
LOGPIPE="afb-daemon.pipe"
USERID=$(id -ru)
LDPATHS="lib:${DEFAULT_BINDING_INSTALL_DIR}"

AFBTEST_SVCFILE="/usr/local/lib/systemd/*/afm-service-afb-test*.service"
AFBTEST_INSTALL_DIR=$(grep "AFM_APP_INSTALL_DIR" $AFBTEST_SVCFILE 2> /dev/null | cut -d'=' -f3)
TESTED_BINDING_INSTALL_DIR=""
TESTED_BINDING_SVCFILE=""
TESTED_API=""
WEBSOCKET=0
TOKEN=""

IDX=0
declare -a API
API_DEPS_ARG=""

[ ! -p $LOGPIPE ] && mkfifo $LOGPIPE
[ -z ${AFBTEST_INSTALL_DIR} ] && [ -d "./package" ] && AFBTEST_INSTALL_DIR=$(pwd)/package || exit 1

POSITIONAL=()
while [[ $# -gt 0 ]]
do
key="$1"

case $key in
    -b|--binding)
        TESTED_BINDING_SVCFILE="/usr/local/lib/systemd/*/afm-*$2*service"
        TESTED_API=$(grep 'ws-server' ${TESTED_BINDING_SVCFILE} | sed -r 's/.*:(.*) \\/\1/' | head -n1)
        TESTED_BINDING_INSTALL_DIR=$(grep 'AFM_APP_INSTALL_DIR' ${TESTED_BINDING_SVCFILE} | cut -d'=' -f3)
        shift # past argument
        shift # past value
        ;;
    -d|--deps)
        BINDING_SVCFILE="/usr/local/lib/systemd/*/afm-*$2*service"
        API[${IDX}]=$(grep 'ws-server' ${BINDING_SVCFILE} | sed -r 's/.*:(.*) \\/\1/')
        ((IDX + 1))
        shift # past argument
        shift # past value
        ;;
    -t|--token)
        TOKEN="$2"
        shift # past argument
        shift # past value
        ;;
    -p|--port)
        PORT="$2"
        shift # past argument
        shift # past value
        ;;
    -v|--test-variant)
        TESTVARIANT="aft-$2"
        shift # past argument
        shift # past value
        ;;
    -ws|--websocket)
        WEBSOCKET=1
        shift # past argument
        ;;
    *)    # unknown option
        POSITIONAL+=("$1") # save it in an array for later
        shift # past argument
        ;;
esac
done
set -- "${POSITIONAL[@]}" # restore positional parameters

[ -z "$TESTVARIANT" ] && exit 2
[ -z "${TESTED_BINDING_INSTALL_DIR}" ] && TESTED_BINDING_INSTALL_DIR="${AFBTEST_INSTALL_DIR}" && LDPATHS="${DEFAULT_BINDING_INSTALL_DIR}"
[ -z "${PORT}" ] && PORT=9999
[ -z "${TESTED_API}" ] && TESTED_API="" && WEBSOCKET=0

pkill "$TESTVARIANT"

export AFT_CONFIG_PATH="./etc:${TESTED_BINDING_INSTALL_DIR}/etc:${AFBTEST_INSTALL_DIR}/etc"
export AFT_PLUGIN_PATH="./var:${TESTED_BINDING_INSTALL_DIR}/var:${AFBTEST_INSTALL_DIR}/var"

# Processing deps if present
if [ "${API[0]}" ]
then
	for i in "${API[@]}"
	do
		API_DEPS_ARG="${API_DEPS_ARG} --ws-client=unix:/run/${USERID}/apis/ws/${API[$i]}"
	done
fi

# Creating test command line to be launched
if [ ${WEBSOCKET} -eq 1 ]
then
	${BINDER} --name="${TESTVARIANT}" \
	--port=${PORT} \
	--roothttp=. \
	--tracereq=common \
	--token="${TOKEN}" \
	--workdir="${TESTED_BINDING_INSTALL_DIR}" \
	--ldpaths="${LDPATHS}" \
    --binding="${AFBTEST_INSTALL_DIR}/lib/aft.so" \
	--ws-client="unix:/run/user/${USERID}/apis/ws/${TESTED_API}" \
	${API_DEPS_ARG} \
    --call=afTest/launch_all_tests:{} \
	-vvv > ${LOGPIPE} 2>&1 &
else
	${BINDER} --name="${TESTVARIANT}" \
	--port=${PORT} \
	--roothttp=. \
	--tracereq=common \
	--token="${TOKEN}" \
	--workdir="${TESTED_BINDING_INSTALL_DIR}" \
	--ldpaths="${LDPATHS}" \
    --binding="${AFBTEST_INSTALL_DIR}/lib/aft.so" \
	${API_DEPS_ARG} \
    --call=afTest/launch_all_tests:{} \
	-vvv > ${LOGPIPE} 2>&1 &
fi

while read -r line
do
	[ "$(echo "${line}" | grep 'NOTICE: Browser URL=')" ] && break
done < ${LOGPIPE}

${CLIENT} "ws://localhost:${PORT}/api?token=${TOKEN}" afTest exit

rm -f ${LOGPIPE}

