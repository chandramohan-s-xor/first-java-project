---
name: bug-fix-and-pr
description: Find and verify bugs in the current project, fix them, run relevant checks, and submit the fixes in a pull request. Use when asked to investigate and repair project bugs.
argument-hint: "[bug description or area to investigate]"
---

# Find and fix bugs through a pull request

Use this workflow when asked to find and fix bugs and submit the fixes for review.

## 1. Confirm the project and repository

1. Inspect project guidance, source files, tests, and documented build commands before editing.
2. Confirm the GitHub owner/repository, current branch, base branch, working-tree status, and remote. Never guess a repository from a profile screenshot or account name.
3. If the repository or base branch is unclear, stop and ask. Do not push source changes to an unconfirmed repository.
4. Preserve pre-existing user changes. Stage or commit only files belonging to this bug-fix task.
5. Never expose, copy, or write authentication tokens or other secrets into files, command output, commits, or pull requests. If Git CLI authentication is unavailable but an authenticated GitHub MCP integration is available, use it for branch, commit, push, and PR operations rather than asking the user to paste a token.

## 2. Identify and fix bugs

1. Reproduce the reported issue when provided. Otherwise inspect the project and run the narrowest relevant tests or checks.
2. Fix only confirmed defects supported by a reproducible failure, failing test, or clear violation of documented behavior. Do not invent bugs or broaden scope.
3. Inspect relevant callers and tests, then make the smallest root-cause fix that preserves intended behavior.
4. Add focused regression tests for fixed behavior when a suitable test setup exists. If none exists, add an appropriate minimal test setup when practical.
5. If no actionable bug is confirmed, report findings and stop without creating a branch, commit, or PR.

## 3. Verify before submission

1. Run the relevant tests and project checks. Report unavailable tools and failures honestly; never claim an unrun check passed.
2. Review the final change for unrelated edits, generated files, secrets, and accidental behavior changes.
3. If the fixes cannot be verified well enough to submit safely, explain the blocker and stop before creating the PR.

## 4. Branch, commit, and open the PR

1. All bug-fix source and test changes must be committed on a new descriptive feature branch created from the latest `main` branch. Never commit bug-fix changes directly to `main`.
2. Create and switch to a branch such as `fix/<short-bug-description>`. If `main` is not the repository's base branch or branch creation is ambiguous, ask before proceeding.
3. Stage only files changed for this bug fix. Review the staged diff, then create a concise commit describing the fix.
4. Push the feature branch to the confirmed GitHub repository.
5. Open a pull request with the feature branch as the head and `main` as the base. Summarize the confirmed bugs, fixes, and test results, including checks that could not be run.
6. Do not push bug-fix commits to `main`, merge the PR, or change repository settings.
7. If a branch, commit, push, or PR operation fails, report exactly what completed and the error. Never claim a PR exists unless its URL was returned.

## Completion report

Report the confirmed bugs and fixes, tests/checks and results, branch name, commit hash, pull request URL, and any remaining limitations.
