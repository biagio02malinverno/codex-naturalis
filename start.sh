#!/usr/bin/env bash
# Avvio rapido di Codex Naturalis su macOS / Linux.
#   ./start.sh demo      -> server + 2 client grafici (partita a 2 giocatori)  [predefinito]
#   ./start.sh server    -> solo server (porta 8080)
#   ./start.sh gui [ip]  -> client grafico (ip del server, predefinito localhost)
#   ./start.sh cli [ip]  -> client da terminale
#   ./start.sh build     -> ricompila il jar
set -euo pipefail
cd "$(dirname "$0")"
MODO="${1:-demo}"; SERVER="${2:-localhost}"
JAR="target/codex-naturalis.jar"; MAVEN_VER="3.9.9"

JAVA="java"; [ -n "${JAVA_HOME:-}" ] && [ -x "$JAVA_HOME/bin/java" ] && JAVA="$JAVA_HOME/bin/java"
if ! command -v "$JAVA" >/dev/null; then
  echo "Java 21+ non trovato. macOS: brew install --cask temurin@21   Ubuntu: sudo apt install openjdk-21-jdk"; exit 1
fi
VER=$("$JAVA" -XshowSettings:properties -version 2>&1 | awk -F'= ' '/java.specification.version/{print $2}')
if [ "${VER%%.*}" -lt 21 ]; then echo "Serve Java 21 o superiore (trovato $VER)"; exit 1; fi

build() {
  if command -v mvn >/dev/null; then MVN=mvn; else
    MVN=".tools/apache-maven-$MAVEN_VER/bin/mvn"
    if [ ! -x "$MVN" ]; then
      echo "Maven non installato: lo scarico in .tools/ (solo la prima volta)..."
      mkdir -p .tools
      curl -fsSL "https://archive.apache.org/dist/maven/maven-3/$MAVEN_VER/binaries/apache-maven-$MAVEN_VER-bin.tar.gz" | tar -xz -C .tools
    fi
  fi
  echo "Compilo il progetto (la prima volta Maven scarica le dipendenze: 1-3 minuti)..."
  "$MVN" -B -q clean package -DskipTests
  echo "OK: $JAR"
}

if [ "$MODO" = "build" ] || [ ! -f "$JAR" ]; then build; fi
[ "$MODO" = "build" ] && exit 0

case "$MODO" in
  server) exec "$JAVA" -jar "$JAR" --server ;;
  gui)    exec "$JAVA" -jar "$JAR" --server-url="$SERVER" ;;
  cli)    exec "$JAVA" -jar "$JAR" --cli --server-url="$SERVER" ;;
  demo)
    "$JAVA" -jar "$JAR" --server & SERVER_PID=$!
    trap 'kill $SERVER_PID 2>/dev/null' EXIT
    sleep 3
    "$JAVA" -jar "$JAR" & sleep 2
    "$JAVA" -jar "$JAR" &
    echo "Server + 2 client avviati. Premi Ctrl+C qui per chiudere il server."
    wait ;;
  *) echo "Modo sconosciuto: $MODO (usa demo, server, gui, cli, build)"; exit 1 ;;
esac
