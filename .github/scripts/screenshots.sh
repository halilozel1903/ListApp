#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
shot list "January"
tap "March"
shot tapped "March"
