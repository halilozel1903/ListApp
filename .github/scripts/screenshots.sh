#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
shot list "January"
TAP_WAIT=0 tap "March" # the toast is only there for two seconds
sleep 2
adb exec-out screencap -p > screenshots/tapped.png
