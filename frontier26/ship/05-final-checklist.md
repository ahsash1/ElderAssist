# SHIP (Buildathon) final checklist: ElderAssist

Tick each item before you press **Submit**. ⚠️ marks things only you can do.

## 1. Get the demo link live (required for SHIP)
- [ ] ⚠️ **Merge the work into `master`.** Everything is on branch `claude/ecstatic-meitner-pa56lc`. Either open a PR and merge it, or tell Claude to open the PR.
- [ ] ⚠️ **Turn on GitHub Pages:** repo **Settings → Pages → Build and deployment → Source: GitHub Actions**. The sandbox blocked the API, so Claude couldn't switch this on.
- [ ] Wait for the **Deploy web demo** workflow (Actions tab) to go green, or run it by hand with "Run workflow".
- [ ] Open https://ahsash1.github.io/ElderAssist/ **in a private window** (logged out). Then check:
  - [ ] all three tasks work;
  - [ ] the ride safety check ("I'm not sure" → not booked);
  - [ ] the gift-card scam pause;
  - [ ] it works on a phone screen.
- [ ] If the Pages URL differs (e.g. a custom domain), update the link in `README.md` and `ship/03-devpost-writeup.md`.

## 2. Repo
- [x] Public repo with README: what it does, how it works, run steps, privacy, honest status
- [x] "Built before vs. added for FRONTIER//26" section in the README
- [x] Acknowledgements / Built on section with licences
- [x] MIT LICENSE ⚠️ *your choice: change it if your team prefers another licence*
- [x] No keys in git (`.env` and `local.properties` are gitignored; `.env.example` has placeholders)
- [x] CI green: 31 tests on the JVM and Node, plus a debug APK build
- [ ] ⚠️ Optional but strong: **install the APK on a real Android phone** and try the new features. Scam pause, Ask someone, on-device voice and the Settings tasks are unit-tested but **not yet tried on a device**. If something misbehaves, tell Claude what happened.
- [ ] Optional: publish the APK as a GitHub Release (needs a tag; ask Claude) so judges can download it without opening CI.
- [ ] ⚠️ Old commit `447895f` (from before the personal-data clean-up) may still be reachable by its ID on GitHub. Ask GitHub Support to purge cached views ("Removing sensitive data from a repository" in GitHub Docs).
- [ ] Merge or close the old branches (`cleanup/remove-logs-rename-package`, `claude/zealous-albattani-eujse1`) so judges see one clear history.

## 3. Video (demo video or screenshots required)
- [ ] Record with `ship/04-demo-video-script.md` (~2:30). Use the live link, and say "practice phone" for the web version.
- [ ] Upload as unlisted YouTube or Vimeo. Check that it plays when logged out.
- [ ] Also upload the four screenshots in `docs/screenshots/` to the Devpost gallery.

## 4. Devpost form
- [ ] Track: **SHIP (Buildathon)**
- [ ] Title, tagline, problem, solution, features, how it works, impact, challenges and next steps pasted from `ship/03-devpost-writeup.md`
- [ ] Links: live demo, GitHub repo, video, APK (optional)
- [ ] ⚠️ Team table: real names and roles (replace every `[NAME]`)
- [ ] ⚠️ AI disclosure: add any AI tools used on the original September code, or write "none"
- [ ] Prior-work disclosure pasted (the September JetBrains hackathon)
- [ ] "Built with" tags added
- [ ] All teammates joined the Devpost project

## 5. Final check (logged out, private window)
- [ ] Demo link, repo and video all open
- [ ] Spot-check a few source links in the writeup
- [ ] Submit a few hours before the deadline, then confirm the status says **Submitted**, not Draft
- [ ] Don't push big changes to `master` during judging (Pages redeploys on every push)
