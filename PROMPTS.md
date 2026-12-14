# PROMPTS

## Phase 1: AI Code Audit

I passed the legacy 'SteamTest.java' to the AI together with the STEAM-TC-001 steps and asked: "Review this legacy Selenium + TestNG test for the Steam store. Find anti-patterns, code smells, flaky synchronization, bad locators and problems with the price sorting. Tell me where each one is and how to fix it using Aquality Selenium and TestNG. Also tell me if it really does what the test case STEAM-TC-001 says."

The first thing it pointed out is that everything is inside the test method, the navigation, the locators, the clicks, the data and the asserts, so there are no Page Objects and any change on the page breaks everything. Also TC_001 and TC_002 are basically the same code copied with other data, so the idea is to have one test with a '@DataProvider'. The driver is created with 'new ChromeDriver()' inside each test, so 'settings.json' is never used and there is no incognito or language, and 'driver.quit()' is the last line, so if an assert fails before that the browser never closes. The URL and the data ('strategy', 'Windows', 'Single-player') are hardcoded too.

Then there are a lot of checks that do nothing. 'if (search != null)' or 'if (windowsCheckbox != null)' can never be false, because 'findElement' throws an exception, it does not return null. The search is inside 'if (isDisplayed) { if (isEnabled) {...} }', so if the search box is not there the test just skips the search and keeps going. The 'assertNotNull(driver.getTitle())' and the two 'assertNotNull' of the body can't fail. The worst one is the 'catch (Exception e)' when reading the prices, it only prints "Ignoring error", so if a price is missing it is not added and the test can compare 3 prices instead of 10 and pass anyway. Steps 1 to 4 are never checked (list not empty, checkbox checked, sort applied). Smaller things: 'throws Exception' in the test, asserts without messages, the method names with underscores and a variable called 'indie' that is actually the Multi-player checkbox. STEAM_TC_003 is commented with "Need to exclude from run" and nothing else.

About waits, there is a 'Thread.sleep' after every action. The AI said it was around 29 seconds per test, I counted them and it is 5 + 3 + 3 + 3 + 2 + 5 = 21 seconds, so I kept that. If the connection is slow it is not enough and if it is fast it is lost time, and nothing really waits for the results to reload after a filter or the sort.

The locators are also bad. '//form//input[@autocomplete='off']' can be any input of any form, the Windows one uses 'contains(text(),'Windows')' so it depends on the text and could match another text, and '//div[text()='Narrow by number of players']' is always clicked, but that opens and closes the block, so if it was already open the test closes it. The sort button is found by '@onclick' even though it has an id, 'Lowest Price' is '//*[contains(text(),...)]' which can find more than one element, and the row index is concatenated inside the XPath.

The sorting part has some problems too. The bubble sort goes out of the list, with 'j < expected.size() - i' when 'i' is 0 it calls 'get(j + 1)' on the last position and throws 'IndexOutOfBoundsException', but there is a 'catch (Exception ignored)'. Then it compares 'prices.toString()' with 'expected.toString()', it compares text and not numbers. And 'Double.parseDouble(raw.replace("$", ""))' does not work with "Free" or "Free to Play", which again gets hidden by the catch. For the discounted games only the final price has to be read.

Last, the legacy TC_001 does not do what STEAM-TC-001 says, the test case is "Action" with Windows and Co-op, and the code searches "strategy" with Single-player. I'll do what the test case asks. Also step 5 asks for the title and the code never reads it.

What I will do: Page Objects with Aquality forms and elements and no asserts in them, the data in a JSON with a model and a '@DataProvider', the browser in '@BeforeMethod' and '@AfterMethod' with incognito from 'settings.json', Aquality waits instead of the sleeps, streams instead of the bubble sort with "Free" -> 0.00, and STEAM-TC-003 back with '@Test(enabled = false, description = "STEAM-404: Maintenance")'.

## Reflection

### Where does this data live?

Adding 25 data sets to the UI test is a bad idea because every one of them opens the browser, searches, clicks two filters, sorts and reads the page again. Each scenario takes around 20 seconds, so it would be more than 8 minutes just for it, and every time it goes through the same parts of the page (the filters block that is closed, the header that covers the clicks, the results reloading). Also the data is the real store, the games and prices change every day, so 25 combinations would fail for reasons that are not bugs.

A lot of what I automated does not need a browser. The price rules ("Free" and "Free to Play" as 0.00, taking only the final price, removing the '$) are just a method in 'StringUtils', that can be checked with unit tests with a lot of different inputs. The 25 combinations of genres, OS and players are really a question for the search itself, the page sends 'os', 'category3' and 'sort_by' in the URL, so that can be checked on the API layer much faster. What has to stay in the browser is what only the UI shows: that the search box, the checkboxes and the sort dropdown work and the list is shown. For that one or two scenarios are enough, like the ascending and descending ones.

### What does a skipped test say?

I ran the suite and the console says 'Tests run: 2, Failures: 0, Errors: 0, Skipped: 0', so STEAM-TC-003 does not even appear as skipped there because it is set to not be run. In 'testng-results.xml' it is there as ignored ('ignored="1"') with the description "STEAM-404: Maintenance". So the suite is green, but the requirement of STEAM-TC-003 is not tested at all, the real coverage of that requirement is zero until STEAM-404 is closed.

The ticket is what makes it visible. Someone reading the report can see why it is off and open STEAM-404 to see when it comes back. Without the reference one would see everything green and think that part is covered, or not even notice there is a test turned off, and it would stay like that, like the commented code in the legacy test.

### Is your suite lean?

The risk STEAM-TC-001 covers is that a user searches, filters by OS and number of players, sorts by Lowest Price and gets a list that is filtered and ordered correctly.

Step 1 (search "Action" and the list is not empty) I would keep in the UI, it is the basic check that the search box works, but if the search returns the right games is something for the search service. Step 2 (Windows) Keep, one filter in the UI proves the checkboxes are connected. Step 3 (Co-op) is the same as step 2, I would move it to API tests. Step 4 (sort by Lowest Price) I keep in the UI because the dropdown is UI, but the ordering itself is backend. Step 5 (title and price, Free as 0.00, final price) I would move the rules to unit tests, the UI only needs to read the values. Step 6 (prices ascending) I would check with a lot of combinations on the API and keep only one check in the UI as end to end proof.

When doing the task today the first 10 results of STEAM-TC-001 are all "Free", so my ascending check is only comparing 0.0 with 0.0, it passes but it does not prove the order, though the logic is correct. That is another reason to check the sorting on a lower layer with data we control, and keep the UI test only to prove the pieces are connected.
