---
description: Show how to correctly fix an accessibility/TalkBack issue in a Compose or View component
argument-hint: <file, component, or issue description>
---

Use the a11y-expert skill.

Fix the accessibility of: $ARGUMENTS

1. If a file or component is named, read it. Identify the UI pattern and the stack (Compose, Views, or both).
2. Load the matching pattern skill (for example `a11y-expert:custom-toggle`) before proposing anything.
3. Answer in the skill's structure: Problem → TalkBack now → Fix → TalkBack after → Pitfalls → Verify → Reference.
4. Propose the change as a minimal diff. Ask before editing files.
