package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.Keys;

public class DatePickerPage {

    WebDriver driver;

    @FindBy(how = How.ID, using = "datePickerMonthYearInput")
    private WebElement datePickerInput;


    public DatePickerPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    public void selectDate(String date) {

        datePickerInput.click();
        datePickerInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        datePickerInput.sendKeys(date);
        datePickerInput.sendKeys(Keys.ENTER);
    }


    public String getSelectedDate() {
        return datePickerInput.getAttribute("value");
    }
}
