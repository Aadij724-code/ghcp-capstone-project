---
name: run-sdlc
description: "Run the serial Pet Store workflow - pick the highest-priority story and take it through DEV, QA, bugs and conclusion."
disable-model-invocation: true
---
${input:request:What should the orchestrator do? e.g. "Which story is next?", "Implement the highest-priority story", or "Implement KAN-5"}

Follow the serial pipeline in your instructions, show the latest status in chat after every step, and finish with the conclusion report.
