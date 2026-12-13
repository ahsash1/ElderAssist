# Step 1: Rules and schedule

## What I could and couldn't verify

**I could not read the FRONTIER//26 pages.** `https://frontier26.devpost.com/rules`, the overview page and the dates page all returned **HTTP 403 Forbidden** to automated fetching. A web search also found no public listing for "FRONTIER//26". The event may be invite-only or newly published, or it may just not be indexed yet. None of the following is confirmed from the official rules:

- Submission deadline, exact time and **timezone** (you gave Dec 4–11, 2026, which I haven't verified)
- Eligibility (age, student status, country, team size)
- SPARK deliverables (PDF vs. slides vs. video, page or slide limits, video length)
- Rules on **pre-existing projects**
- Rules on disclosing AI tools
- IP and licensing terms

**Action for you:** open the rules page while logged in to Devpost, then paste the text here or save it as a PDF in this folder. I'll then check this plan line by line against it.

## Points that could affect this plan (check each against the real rules)

1. **Pre-existing work.** The repo says the prototype was built at a JetBrains hackathon at NYU Abu Dhabi in **September 2026** (3rd place), and the last commit is dated Oct 1, 2026. Many Devpost hackathons only accept work created during the submission period, or require prior work to be disclosed. SPARK is judged on the *idea and proposal*, so linking the repo as a proof of concept is probably fine. But:
   - check whether the rules allow a project that already competed elsewhere;
   - **disclose it** either way (the drafts here already do: proposal → Acknowledgements; Devpost draft → "Prior work");
   - keep the *new* content of this submission (scam pause, community recipe library, fading support, helper message, pilot design) clearly separate from what was built in September.
2. **Deadline and timezone.** Devpost deadlines are usually stated in a specific timezone (often US Eastern or Pacific). You're in the UAE (GMT+4), so a "Dec 11, 11:45 pm ET" deadline would actually be **Dec 12, 8:45 am in Abu Dhabi**. Confirm the exact time and aim to submit at least 24 hours early.
3. **AI-tool disclosure.** You asked that all AI tools be credited. The drafts credit (a) the runtime AI services in the app (Anthropic Claude Haiku 4.5 and OpenAI GPT-4o mini) and (b) Claude (via Claude Code) for help with research and drafting. If you used AI tools while writing the original code in September (Copilot, ChatGPT, Claude, JetBrains AI…), add them too. I can't tell from the repo.
4. **Repo visibility and content.** The repo is already **public**. A committed file, `guidance_capture.txt`, contains several personal and school email addresses from a Google account picker, plus screen dumps from a clinic-booking app and a ride-hailing app. **Fixed 3 Dec 2026:** the file was removed from the entire git history on all branches. GitHub can still show the old commits to anyone who has their exact IDs until GitHub Support purges its cache (see the checklist).
5. **Licence.** The repo has no LICENSE file. Some hackathons require an open-source licence for linked code; check the rules. If you want others to reuse it, MIT or Apache-2.0 are common choices.
6. **Video.** If SPARK requires a video, Devpost usually wants a YouTube/Vimeo/Youku link, often public or unlisted. Uploading a video means using an account (yours, not one I create). `pitch-video-script.md` is ready if you need it.
