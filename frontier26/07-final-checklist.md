# Step 9: Final submission checklist (superseded)

> **Superseded (7 Dec 2026).** This checklist was for the earlier plan of entering ElderAssist in SPARK. Use `ship/05-final-checklist.md` for SHIP (ElderAssist) and `spark/07-final-checklist.md` for SPARK (HerdAhead).

Tick each item before you press **Submit**. Items marked ⚠️ need action from you; I couldn't do them for you.

## Before anything else
- [x] **Personal data removed from the public repo** (3 Dec 2026). `guidance_capture.txt`, which held your email addresses, full name and clinic-booking screens, was removed from the whole history of all four branches and force-pushed. No email addresses remain in any commit.
  - [ ] ⚠️ GitHub still serves the old commits to anyone who has their exact commit IDs, until its cache is purged. To finish the job, open a request with GitHub Support asking them to remove cached views and dereference the old commits for `ahsash1/ElderAssist`. Their docs cover this under "Removing sensitive data from a repository".
  - [ ] Merge or close your PR from `cleanup/remove-logs-rename-package` (it now sits on the cleaned history). On `master`, add `guidance_capture.txt` to `.gitignore` so Capture Mode dumps can't be committed again.
  - [ ] Any other clone of this repo (your laptop, teammates) still has the old history: delete it and clone again rather than pulling, or a future push could bring the file back.
- [ ] ⚠️ **Read the official rules yourself.** I couldn't open the FRONTIER//26 pages (blocked with 403). Check these:
  - [ ] Exact deadline **and timezone**. For example, if it's 11:45 pm ET on 11 Dec, that's 8:45 am on 12 Dec in the UAE.
  - [ ] Whether work created before the hackathon is allowed, and how to disclose it (the prototype dates from September 2026).
  - [ ] Required file types and size limits, plus any video length limit.
  - [ ] AI-use disclosure requirements.
  - [ ] Team size limits and eligibility (students, age, country).
  - [ ] Whether a repo licence is required.

## Repo (proof of concept)
- [ ] Repo is public: https://github.com/ahsash1/ElderAssist (it is today; keep it that way until judging ends)
- [x] Personal data removed from history (see above)
- [ ] Add a LICENSE file (MIT or Apache-2.0 are common), if you want it open source or the rules require one
- [ ] README updated:
  - [ ] one consistent project name (ElderAssist)
  - [ ] the README example matches the shipped task ("Get a ride")
  - [ ] a link to the proposal PDF
- [ ] Optional: add 2–3 **real device screenshots** to the README and to slide 6 of the deck, replacing the mockups. Use a test account with no real names or addresses visible.
- [ ] No API keys committed (the prototype reads keys at build time; double-check `local.properties` isn't in git)

## Files to upload
- [ ] `ElderAssist-FRONTIER26-proposal.pdf` (11 pages)
- [ ] `ElderAssist-FRONTIER26-deck.pdf` (12 slides + 1 reference slide)
- [ ] Optional: `ElderAssist-FRONTIER26-deck.pptx` (same slides, with speaker notes)
- [ ] Before exporting the final versions, fill in `[Team name]` / `[Member names]` on slide 1, then re-run `node build/render_deck.js build/deck.html ElderAssist-FRONTIER26-deck.pdf build/slides` from `frontier26/`

## Devpost form
- [ ] **SPARK (Ideathon)** track selected
- [ ] Title, tagline and description pasted from `05-devpost-submission.md`
- [ ] All `[BRACKETED]` placeholders replaced (team names and roles, AI tools used for the original code, acknowledgements)
- [ ] Repo link added as proof of concept
- [ ] Prior-work disclosure included
- [ ] AI disclosure included (runtime AI plus Claude Code for this submission, plus anything you used in September)
- [ ] "Built with" tags added
- [ ] All teammates have joined the Devpost project and accepted the invite
- [ ] Optional video uploaded (unlisted YouTube or Vimeo, your own account) and link pasted

## Link check (do this logged out / in a private window)
- [ ] Repo opens without signing in
- [ ] Uploaded PDFs open from the Devpost page
- [ ] Video plays without signing in
- [ ] Spot-check a few reference links in the proposal PDF

## Submit
- [ ] Submit at least **a few hours before** the deadline (Devpost can be slow at the last minute)
- [ ] Confirm the project shows as **Submitted**, not Draft
- [ ] Don't push large changes to the repo during judging
