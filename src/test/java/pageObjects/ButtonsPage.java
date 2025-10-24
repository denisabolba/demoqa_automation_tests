package pageObjects;

import dataProvider.ConfigFileReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class ButtonsPage {
    WebDriver driver;
    ConfigFileReader configFileReader;

    @FindBy(how = How.CSS, using = "#doubleClickBtn")
    private WebElement btn_DoubleClick;

    @FindBy(how = How.CSS, using = "#doubleClickMessage")
    private WebElement txt_DoubleClickMessage;


    public ButtonsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        configFileReader= new ConfigFileReader();
    }

    public void doubleClickOnButton() {
        Actions actions = new Actions(driver);
        actions.doubleClick(btn_DoubleClick).perform();
    }


    public String getDoubleClickMessage() {

        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOf(txt_DoubleClickMessage));

        return txt_DoubleClickMessage.getText();
    }
}
