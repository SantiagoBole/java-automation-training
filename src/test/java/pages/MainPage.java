package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class MainPage extends Form {
    private final ILabel timerLabel = getElementFactory().getLabel(By.cssSelector("div.timer--white"), "Timer");

    private SignUpForm signUpForm;
    private InterestsForm interestsForm;
    private CookieForm cookieForm;

    public MainPage() {
        super(By.cssSelector("div.timer--white"), "Main page");
    }

    @Step("Get timer value")
    public String getTimerValue() {
        return timerLabel.getText();
    }

    @Step("Wait for timer to show {value}")
    public boolean waitForTimerValue(String value) {
        return AqualityServices.getConditionalWait().waitFor(() -> timerLabel.getText().equals(value));
    }

    public SignUpForm getSignUpForm() {
        if (signUpForm == null) {
            signUpForm = new SignUpForm();
        }
        return signUpForm;
    }

    public InterestsForm getInterestsForm() {
        if (interestsForm == null) {
            interestsForm = new InterestsForm();
        }
        return interestsForm;
    }

    public CookieForm getCookieForm() {
        if (cookieForm == null) {
            cookieForm = new CookieForm();
        }
        return cookieForm;
    }
}
