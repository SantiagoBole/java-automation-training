# Unit 4: Diagnostics & Test Coverage Justification

**Student Name:** Santiago Bole
**Stack:** Java
**Repository:** https://github.com/SantiagoBole/java-automation-training/tree/task/unit_4_practice

## Part 1. Suite execution triage
| Test | Observed over N runs (e.g. 10/10 passed, 6/10 passed) | Status in the Allure report | Root cause category | Evidence (run, step, screenshot) | Action taken or proposed |
| :--- | :--- | :--- | :--- | :--- | :--- |
| TC1 | 0/10 passed | Failed | Product defect | "Click Next" step, evidence/tc1_failed.png | Report bug, no code change |
| TC2 | 10/10 passed | Passed | Pyramid anti-pattern | All runs, ~16s of ~60s | Move checks down, see Part 2 |
| TC3 | 0/10 passed | Broken | Test defect | "Not really, no" step, evidence/tc3_broken.png | Fix locator, no code change here |
| TC4 | 0/10 passed | Failed | Race condition | Timer assert, evidence/tc4_failed.png | Fixed with conditional wait |

TC1: Password policy
Results: failed in all 10 runs, always on the assert "Interests card should be displayed".
After the "Click Next" step the screenshot is still on card 1 (1 / 4) with ZXCVB12345 in the password. In the page source theres a rule "Your password needs at least 1 letter of your email" and that rule is not in the TC1 policy. TC2 does the same steps with Aqauser12345 and passes every time. I tried other passwords too, ZXCVBa12345 and ZXCVBx12345 pass and ZXCVBz12345 fails (z is not in the email), so it is that rule.
Action: no code change, the test follows the spec and the site asks for something the spec doesn't have. Report it as a bug or ask if the spec is outdated and then change the test data.

TC2: Email domain extensions
Results: passed in all 10 runs.
It passes but it takes around 16 seconds, it fills the whole card 1 and reloads the page 10 times only to check that each extension is accepted.
Action: no code change, move the extension checks to lower levels (Part 2).

TC3: Cookies banner
Results: broken in all 10 runs, NoSuchElementException ("Accept Cookies was not found in 10 seconds").
It always breaks on the step "Click Not really, no in the cookies banner". The screenshot shows the banner is there, and in the page source the button says "Not really, no" with a space, but the locator is //button[text()='Not really,no'] without it.
Action: no code change in this task. The fix is to correct the locator text to 'Not really, no'.

TC4: Session timer
Results: failed in all 10 runs, "expected [00:00:00] but found [00:00:01]". In a run I did before adding Allure it passed, so the result depends on timing and this is the unstable one.
The test waits a fixed 455 ms after the page is displayed and then reads the timer. I printed the timer and it starts in 00:00:00 but changes to 00:00:01 between 250 and 600 ms later, so the pause ends right around the moment it changes and on my machine it was almost always after.
Action: fixed in code, I removed the fixed pause and added a conditional wait (Aquality ConditionalWait) for the timer to show 00:00:00. After the fix I ran the suite 8 more times and TC4 passed 7/8, and later in Jenkins (Unit 6) it passed 2 of 4 builds, so 9/12 in total. The ones that failed were all slow page loads, the page took around 4 seconds and the first time the timer was read it was already 00:00:01 or 00:00:03, so there was no 00:00:00 to wait for. The timer starts counting before the page finishes loading and the test opens the page in the BeforeMethod, so when the load is slow the test can't see the first value. That part is not fixed, to remove it the test would have to measure from the moment the page starts loading, or check that the timer starts near 00:00:00 and goes up instead of an exact value. TC1 and TC3 still fail the same as before, they were not changed. Screenshot: evidence/after_fix_report.png

## Part 2. Testing pyramid (TC2)
TC2 passes, but it takes a significant part of the suite's execution time.

1. Why can a passing test like this still be an anti-pattern, even though it matches the specification?

Because it is checking business logic (which email extensions are valid) through the UI. To check 10 values it opens the form, fills 4 fields, clicks Next and reloads the page 10 times. It's slow, and every one of those UI steps can fail for reasons that have nothing to do with the extensions (timeouts, the cookie banner, the help form), so when it fails it doesn't tell you much. It's the ice cream cone, a lot of checks at the top of the pyramid where they are most expensive.

2. How would you distribute its checks across the testing pyramid to keep 100% requirements coverage and reduce execution time?

- Unit / component layer: what moves here and why?
The email validation itself. A unit test with the list of the 10 extensions (and some invalid ones) against the function that validates the email, and the component of the dropdown that it shows all the 10 options. These run in milliseconds and cover every extension.
- API layer: what should be checked here?
If the registration has an endpoint, send the card 1 data with each extension and check that it is accepted, and that a wrong one is rejected. That covers the backend validation without the browser.
- UI layer: how many checks (negative and positive) remain, and which?
Only 2. One positive: fill card 1 with one extension like .com, click Next and check that card 2 is opened. One negative: invalid data and check that card 1 stays and shows the error. 

## Part 3. Requirements coverage
TC1 (password policy): the precondition (card 1, 1 / 4) and step 4 (card 2 opens, 2 / 4) are verified. Not verified: step 1 "password field contains the entered value", step 2 "email name and domain fields are populated; selected extension is displayed in the dropdown", step 3 "checkbox is unchecked; no Terms & Conditions error is displayed". The test only fills them and goes on. I would add getters in the SignUpForm for the field values, the selected extension and the checkbox state and assert them after each step, so if it fails we know in which step.

TC2 (email domain extensions): the precondition, step 4 and step 5 are verified (the loop goes through the same 10 extensions of the spec and checks card 2 and 2 / 4 every time). Not verified: step 1 "fields are populated", step 2 "selected extension is displayed in the dropdown" and step 3 "checkbox is unchecked; no error". Step 2 is the important one here, because the test is about the extensions and it never checks that the right one was selected. Same action as TC1, but I would move most of it to lower levels as I wrote in Part 2.

TC3 (cookies banner): step 1 is verified only partly, it checks that the banner is displayed but not the text "This site uses cookies, is that a problem for you?" or that the 'Not really, no' and 'Yes' buttons are there. Step 2 (banner closed) has an assert, but it is never reached because the click breaks before it. I would fix the locator and add a getter for the banner message to check the text.

TC4 (timer): step 1 is verified (timer displayed and 00:00:00). Step 2 "timer value increases by 1 second every second" is not verified by any test. I would add a check that reads the timer, waits with a conditional wait until it changes and checks that the new value is one second more (for example 00:00:01 then 00:00:02), and not with a fixed pause.
