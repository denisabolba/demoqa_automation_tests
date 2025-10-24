package managers;

import org.openqa.selenium.WebDriver;
import pageObjects.UploadPage;
import pageObjects.ButtonsPage;
import pageObjects.DropdownPage;
import pageObjects.DatePickerPage;

public class PageObjectManager {

    private WebDriver driver;

    private UploadPage uploadPage;
    private ButtonsPage buttonsPage;
    private DropdownPage dropdownPage;
    private DatePickerPage datePickerPage;

    public PageObjectManager(WebDriver driver) {
        this.driver = driver;
    }

    public UploadPage getUploadPage() {
        return (uploadPage == null) ? uploadPage = new UploadPage(driver) : uploadPage;
    }

    public ButtonsPage getButtonsPage() {
        return (buttonsPage == null) ? buttonsPage = new ButtonsPage(driver) : buttonsPage;
    }

    public DropdownPage getDropdownPage() {
        return (dropdownPage == null) ? dropdownPage = new DropdownPage(driver) : dropdownPage;
    }

    public DatePickerPage getDatePickerPage() {
        return (datePickerPage == null) ? datePickerPage = new DatePickerPage(driver) : datePickerPage;
    }
}
