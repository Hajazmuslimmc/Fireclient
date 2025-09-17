#!/usr/bin/env bash
set -euo pipefail

if [ "$#" -lt 1 ]; then
  echo "Usage: $0 <git-remote-url> [branch]"
  echo "Example: $0 git@github.com:Hajazmuslimmc/Fireclient.git main"
  exit 1
fi

REMOTE=$1
BRANCH=${2:-main}

git init
git add -A
git commit -m "Initial Fireclient scaffold"
git branch -M "$BRANCH"
git remote add origin "$REMOTE"
git push -u origin "$BRANCH"

echo "Pushed to $REMOTE on branch $BRANCH"
