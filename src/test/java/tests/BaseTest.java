package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.nio.file.Paths;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;

public abstract class BaseTest {
    protected static final String URL = "https://the-internet.herokuapp.com/";
    protected static final int MAX_WAIT = 10;
    protected static final String PRECISE_TEXT_XPATH = "//*[text()='%s']";
    protected static final String PARTICULAR_TEXT_XPATH = "//*[contains(text(),'%s')]";
    protected static final String RELATIVE_RESOURCE_PATH = "src/test/resources/";
    protected final String ABSOLUTE_RESOURCE_PATH = Paths.get("src", "test", "resources").toAbsolutePath().toString();
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected WebDriver driver2;
    @BeforeMethod
    public void setup() {


        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("download.default_directory", ABSOLUTE_RESOURCE_PATH);
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", chromePrefs);

        driver = new ChromeDriver(options);
        driver.get(URL);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.of(MAX_WAIT, ChronoUnit.SECONDS));


    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}
