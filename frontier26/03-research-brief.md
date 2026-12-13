# Step 3: Research brief (cited)

Reference numbers match the proposal's reference list (`proposal.md` §9). Every figure below was checked against the source on 2 Dec 2026. "Verified" means I read the number on the source page or in the PDF itself; any figure that came second-hand is marked as such.

## Which problems elderassist actually addresses

| Topic you listed | Does elderassist address it? | Used in proposal? |
|---|---|---|
| Ageing population | Context | Yes |
| Digital divide / low digital skills | **Directly**: the core problem | Yes |
| Caregiver burden (tech support by family) | **Directly**: reduces "how do I…" help requests | Yes |
| Scams targeting seniors | **Directly** (tech-support scams exploit the need for help; ElderAssist removes the need for remote access) and **in the proposal** (scam-pause experiment) | Yes |
| Loneliness / isolation | Indirectly (helps with apps people use to stay in touch); not claimed as a main outcome | Yes, as context only |
| Medication non-adherence | **No** | Explicitly out of scope |
| Falls | **No** | Explicitly out of scope |

I left medication adherence and falls out on purpose. Citing statistics for problems the product doesn't solve would weaken the "problem understanding" score.

## Key facts

### Ageing population
- "By 2030, 1 in 6 people in the world will be aged 60 years or over." The 60+ population grows from 1 billion (2020) to 1.4 billion (2030) and doubles to 2.1 billion by 2050. People aged 80+ are expected to triple between 2020 and 2050 to 426 million. [1, verified]
- 1.1 billion people were aged 60+ in 2023. [2, verified]
- *Note:* WHO's own fact sheet gives two different 2050 shares for low- and middle-income countries ("80% of older people" in Key facts vs. "two-thirds" in the overview). I didn't use either.
- *Not used:* the UN WPP 2024 claim that people aged 65+ will outnumber under-18s by the late 2070s. The UN pages returned errors, so I couldn't verify it at source.

### Digital divide
- U.S.: 78% of adults 65+ own a smartphone, vs. 97% of adults under 50 and 90% of those 50–64. 14% of people 65+ are online "almost constantly", vs. 63% of 18–29s. (Survey Feb 5–June 18, 2025.) [4, verified]
- EU (2023): only 25% of women and 34% of men aged 65–74 had at least basic digital skills, vs. 71% / 69% at ages 25–34. Overall, 55% of 16–74-year-olds had basic skills. [5, verified]
- Older adults prefer step-by-step instructions (Pang et al. CHI 2021, *as summarised by* Jin et al. 2022). [10, second-hand via 11]
- Barriers to digital literacy in later life are multifactorial (health, support networks, ease of use, knowledge, perception, resources). *Second-hand from search; JMIR Aging 2026 scoping review. Not used in the proposal.*

### Caregiver burden / technology caregiving
- 63 million Americans (1 in 4 adults) provide ongoing care, up 20 million since 2015. [8, verified on caregiving.org]
- A 2026 systematic review (36 articles from 3,381 records) found that older adults' digital tasks ("digital activities of daily living") are supported through **technology caregiving**: help that is relational and ongoing rather than episodic IT support, involves burden like traditional care, and is shaped by digital systems' constant change. [9, verified from the arXiv PDF abstract]

### Scams
- **FBI IC3 2025** (60+): **201,266 complaints** (+37% vs 2024), **$7.748 billion** losses (+59%), average loss $38,500, 12,444 victims lost more than $100k. Tech/Customer Support scams: **21,333 complaints, $1,040,730,043 losses**, the second-largest loss category after investment fraud. AI-related: 3,143 complaints, $352.5M. [6, verified in the PDF, pp. 44–47]
- **FTC 2025–26 report**: older adults (60+) reported losses of over $3 billion in 2025 (up from about $2.4bn). Controlling for population size, they were **over four times (324%) more likely** than younger people to report losing money to a tech-support scam. Estimated total cost of fraud to older adults in 2025: **$13.3bn–$119.5bn**, depending on method. [7, verified in the PDF]
- The FTC's consumer guidance: tech-support scammers "ask for remote access to your computer." [16, verified]

### Loneliness / isolation
- 1 in 6 people worldwide is affected by loneliness; loneliness is linked to more than 871,000 deaths a year (about 100 per hour); social isolation affects up to 1 in 3 older adults. [3, verified]
- Social isolation and loneliness "affect about a quarter of older people" (WHO fact sheet, July 2026). [2, verified]
- *Note:* "1 in 3" (isolation, 2025 release) and "about a quarter" (2026 fact sheet) are different WHO estimates. The proposal uses the newer "about a quarter".

### Outcome measure
- Mobile Device Proficiency Questionnaire (MDPQ; Roque & Boot), validated for older adults, with a 16-item short form; adaptations exist in German, Japanese and Spanish. [23, verified via search abstracts]

### Platform policy
- Apps using Android's AccessibilityService API must make a prominent in-app disclosure and get affirmative consent unless they qualify as accessibility tools. Apps targeting API 31+ must also file a Play Console declaration with a video. [22, via search summary of the Play Console help page]

## Sources tried but not usable
- FRONTIER//26 Devpost pages: 403.
- UN DESA WPP 2024 press release: 403; WPP Key Messages PDF: 404.
- AARP press release: 403 (used caregiving.org instead).
- FBI "Elder Fraud in Focus" page: 403 (used the IC3 PDF instead).
- GuideMe full text (ACM DL): 403. Bibliographic details and description come from secondary listings, so the proposal only says it is "VLM-based step-by-step guidance for older adults".
