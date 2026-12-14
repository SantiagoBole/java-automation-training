# Prompts - Screenshot hook

I used AI only for the listener that takes the screenshot and the page source when a test fails.

First I asked "I have a Java test project with TestNG, Selenium and Allure (allure-testng). Write a TestNG listener (ITestListener) that when a test fails takes a screenshot, saves the page source (DOM) and attaches both to the Allure report". It gave me a listener with 'onTestFailure' that took the driver from a 'DriverManager.getDriver()', made the screenshot with 'TakesScreenshot' and attached both things with 'Allure.addAttachment'. It also told me to register it in the testng.xml.

The problem is that my project doesn't have a DriverManager, the driver is in Aquality, so I changed it to 'AqualityServices.getBrowser().getScreenshot()' and 'getDriver().getPageSource()'. I also don't have a testng.xml, so I registered the listener with '@Listeners(ScreenshotListener.class) on the BaseTest, that way every test class uses it.

When I ran it, it didn't compile, 'Allure.addAttachment' said cannot find symbol. I asked again with the error and the allure version (3.1.1) and it said that in Allure 3 those methods were removed and to use '@Attachment' in a method that returns the content. I made two small private methods, one returns the screenshot as byte[] and the other one returns the page source as String, and I added the fileExtension ".html" so the page source opens like a page and not like plain text.

Other things I changed: I added a check of 'AqualityServices.isBrowserStarted()' before taking the screenshot, because if the browser is not started it would throw another exception inside the listener. The AI also said to be careful that the browser is not closed in the @AfterMethod before the listener runs, and my BaseTest does quit the browser there. I checked it running the suite, the listener runs before the @AfterMethod, and the 3 tests that failed had the screenshot and the page source attached in Allure, so I didn't need to change the teardown.
