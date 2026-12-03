---
name: bug-fix-and-pr
description: Find and verify bugs in the current project, fix them, run relevant checks, and create a branch, commit, and pull request. Use when asked to diagnose and repair project bugs and submit the changes for review.
argument-hint: "[bug description or area to investigate]"
---

# Find, fix, and submit bugs

Use this workflow when the user asks to find and fix bugs and submit the changes as a pull request.

## 1. Confirm the project and repository

1. Inspect the opened workspace, project guidance, source, tests, and documented build commands before changing anything.
2. Check the Git root, working-tree status, current branch, and configured remotes.
3. If this workspace is not a Git checkout, or it has no remote that clearly identifies the intended GitHub repository, stop before making changes for submission. Do not infer the destination from an account screenshot, repository name, MCP connection, or prior conversation. Ask the user to open/clone the intended repository or identify and link it first.
4. If the worktree has pre-existing changes, preserve them. Do not stage or commit unrelated files. If the requested fix cannot be isolated safely from existing changes, stop and explain what needs to be resolved.
5. Never expose, copy, or write authentication tokens or other secrets into files, command output, commits, or pull requests.

## 2. Identify real bugs

1. Reproduce the reported issue when one is provided. Otherwise inspect the code and run the narrowest relevant tests, build, static analysis, or other project checks.
2. Treat a bug as actionable only when supported by a reproducible failure, a failing test, or a clear violation of the project's documented behavior. Do not invent defects or make broad speculative changes.
3. Inspect the relevant call sites and existing tests before editing. Keep the fix focused on the root cause.
4. Add or update a small, focused regression test for each behavior fixed when the project has a suitable test setup.
5. If no actionable bug is found, report the checks performed and stop. Do not create an empty commit or pull request.

## 3. Fix and verify

1. Make the smallest change that fixes the confirmed issue and preserves intended behavior.
2. Run the relevant tests and project checks using the repository's documented tooling. Report unavailable tools or failing checks accurately; never claim an unrun check passed.
3. Review the final diff for unrelated edits, generated files, secrets, and accidental behavior changes. Do not include unrelated user changes.
4. If a fix cannot be verified well enough to submit safely, explain the blocker and stop before committing.

## 4. Create a reviewable change

1. Confirm the remote points to the intended repository and that authentication is available without printing credentials.
2. Create and switch to a new descriptive feature branch from the repository's normal base branch. Never commit directly to the default/protected branch. If branch creation or the base branch is ambiguous, ask before proceeding.
3. Stage only files changed for this bug fix. Review the staged diff, then create a concise commit message describing the fix.
4. Push the branch to the confirmed remote using the configured Git authentication.
5. Open a pull request against the repository's normal base branch using the available authenticated GitHub integration or GitHub CLI. The PR must summarize the confirmed bug, the fix, and the tests/checks run, including any that could not be run.
6. Do not merge the pull request, change repository settings, or modify unrelated issues or workflows.
7. If commit, push, or PR creation is unavailable or fails, report the exact completed steps and error. Do not claim that a PR exists unless a PR URL was returned.

## Completion report

Return the bug(s) confirmed and fixed, the tests/checks and their results, the commit hash, and the pull request URL. Clearly state any remaining limitations.
