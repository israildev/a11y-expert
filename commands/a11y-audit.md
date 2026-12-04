---
description: Audit an Android screen, file, folder or the current diff for accessibility issues
argument-hint: <file | folder | "diff">
---

Run the a11y-auditor agent on: $ARGUMENTS

If no argument is given, audit the uncommitted changes (`git diff` and `git diff --staged`).
Return the agent's report as is, then ask which findings to fix first.
