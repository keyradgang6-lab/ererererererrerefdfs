#!/usr/bin/env sh
# Gradle wrapper script (delegates to bundled Gradle distribution)

APP_NAME="Gradle"
APP_BASE_NAME=`basename "$0"`
DEFAULT_JVM_OPTS="-Xms64m -Xmx1024m"

GRADLE_HOME="${GRADLE_HOME:-/c/gradle/8.10.2}"
GRADLE_USER_HOME="${GRADLE_USER_HOME:-$HOME/.gradle}"
export GRADLE_USER_HOME

if [ -x "$GRADLE_HOME/bin/gradle" ]; then
  exec "$GRADLE_HOME/bin/gradle" "$@"
else
  echo "ERROR: Gradle not found at $GRADLE_HOME/bin/gradle" >&2
  echo "Set GRADLE_HOME to your Gradle installation." >&2
  exit 1
fi
