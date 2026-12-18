# Git commands – short notes

| Command | Why it was used |
|---|---|
| git init -b main | Create a new repository with main as initial branch. |
| git config user.name / user.email | Configure local commit author identity. |
| git add | Stage selected changes for the next commit. |
| git commit -m | Save staged changes with a meaningful message. |
| git status | Check branch and working tree, including unresolved files. |
| git log --oneline --graph --all --decorate | Show concise history, branches and merge topology. |
| git branch training/base | Mark the original five-commit baseline. |
| git switch -c | Create and enter a feature, hotfix or demonstration branch. |
| git switch main | Return to the main branch. |
| git remote add origin | Connect the local project to its remote. |
| git push -u origin BRANCH | Upload a branch and configure upstream tracking. |
| git fetch origin | Download remote history without changing working files. |
| git pull --ff-only origin main | Update local main only if history can fast-forward. |
| git merge --no-ff | Integrate branches while preserving a merge commit. |
| git merge BRANCH | Integrate branch changes; can produce conflicts. |
| git diff | Inspect changes or unresolved conflict markers. |
| git diff --name-only --diff-filter=U | List unresolved conflicted files. |
| git checkout --theirs FILE | Select incoming file during a merge conflict. |
| git show BRANCH:PATH | Read a specific tracked file from a branch to restore chosen logic. |
| git stash push -m | Temporarily store unfinished tracked changes. |
| git stash list | List available stashed changes. |
| git stash pop | Restore stashed changes and remove the stash if successful. |
| git reset --hard HEAD~1 | Demonstrate removal of a commit safely on a disposable branch after checking status; discards tracked changes. |
| git reflog | Find the old commit referenced before the reset. |
| git reset --hard 'HEAD@{1}' | Restore the prior commit immediately after the demonstrated reset. In other cases use the verified commit hash. |
| git log -3 --oneline | Verify the restored commit. |
| git show --stat HEAD | Verify the files involved in the latest commit. |

Merge requests and review comments are performed using the GitLab web interface.
