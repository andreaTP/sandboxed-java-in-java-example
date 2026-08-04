#!/usr/bin/env bash
set -euox pipefail

REPO="graalvm/oracle-graalvm-ea-builds"
TAG="jdk-25e1-25.0.2-ea.15"
INSTALL_DIR="$(cd "$(dirname "$0")" && pwd)/.graalvm"

case "$(uname -s)" in
  Linux*)  OS="linux" ;;
  Darwin*) OS="macos" ;;
  *)       echo "Unsupported OS: $(uname -s)"; exit 1 ;;
esac

case "$(uname -m)" in
  x86_64|amd64)  ARCH="x64" ;;
  aarch64|arm64) ARCH="aarch64" ;;
  *)             echo "Unsupported architecture: $(uname -m)"; exit 1 ;;
esac

ASSET="graalvm-jdk-25e1-25.0.2-ea.15_${OS}-${ARCH}_bin.tar.gz"

EXISTING=$([ -d "$INSTALL_DIR" ] && find "$INSTALL_DIR" -maxdepth 1 -type d -name "graalvm-*" | head -1 || true)
if [ -n "$EXISTING" ] && [ -x "$EXISTING/bin/java" ]; then
  echo "GraalVM already installed at: $EXISTING"
  echo "export JAVA_HOME=\"$EXISTING\""
  exit 0
fi

mkdir -p "$INSTALL_DIR"
TARBALL="${INSTALL_DIR}/${ASSET}"

echo "Downloading GraalVM 25.1 EA (${TAG}) for ${OS}-${ARCH}..."
gh release download "$TAG" \
  --repo "$REPO" \
  --pattern "$ASSET" \
  --dir "$INSTALL_DIR" \
  --clobber

echo "Extracting..."
tar -xzf "$TARBALL" -C "$INSTALL_DIR"
rm -f "$TARBALL"

EXTRACTED=$(find "$INSTALL_DIR" -maxdepth 1 -type d -name "graalvm-*" | head -1)
if [ -z "$EXTRACTED" ]; then
  echo "Error: could not find extracted GraalVM directory"
  exit 1
fi

echo ""
echo "GraalVM installed at: $EXTRACTED"
echo ""
echo "To use it, run:"
echo "  export JAVA_HOME=\"$EXTRACTED\""
