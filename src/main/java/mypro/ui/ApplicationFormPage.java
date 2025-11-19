package mypro.ui;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import mypro.ui.Action;

public class ApplicationFormPage {
    private WebDriver driver;
    private Action action;

    private By firstName = By.xpath("//input[@id='vfb-5']");
    private By lastName  = By.xpath("//input[@id='vfb-7']");
    private By genderMale= By.xpath("//input[@id='vfb-31-1']");
    private By email     = By.xpath("//input[@id='vfb-14']");
    private By verification = By.xpath("//input[@id='vfb-3']");
    private By submitBtn = By.xpath("//input[@id='vfb-4']");
    private By messageContainer = By.xpath("//div[@id='messageContainer']");

    public ApplicationFormPage(WebDriver driver) {
        this.driver = driver;
        action = new Action(driver);
    }

    public void enterFirstName(String v) { action.type(firstName, v); }
    public void enterLastName(String v)  { action.type(lastName, v); }
    public void chooseGenderMale()       { action.click(genderMale); }
    public void enterEmail(String v)     { action.type(email, v); }
    public void enterVerification(String v) { action.type(verification, v); }
    public void clickSubmit()            { action.click(submitBtn); }

    public String getResultMessage() { return action.getText(messageContainer); }
    public byte[] takeScreenshot() { return action.takeScreenshotBytes(); }
}
