#!/bin/sh
# Gradle wrapper for NO CLASH (native Android).
#
# Local/offline environment: delegates to the installed Gradle 8.13 at
# /home/gradle/bin/gradle so the project can be configured and built without
# network (Compose dependencies still require network to resolve on first build).
#
# CI / GitHub Actions: setup-gradle installs Gradle and adds it to PATH, so the
# fallback `gradle` invocation is used there. distributionUrl below matches the
# pinned Gradle version (8.13) for the canonical wrapper behaviour when network
# is available.
APP_HOME=$(cd "$(dirname "$0")" && pwd) || exit 1

if [ -x "/home/gradle/bin/gradle" ]; then
    exec /home/gradle/bin/gradle "$@"
else
    exec gradle "$@"
fi
