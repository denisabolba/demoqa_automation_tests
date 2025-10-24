package stepDefinitions;

import cucumber.api.java.After;
import cucumber.api.java.Before;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import dataProvider.ConfigFileReader;
import managers.PageObjectManager;
import managers.WebDriverManager;
import org.openqa.selenium.WebDriver;
import pageObjects.ButtonsPage;
import pageObjects.DatePickerPage;
import pageObjects.DropdownPage;
import pageObjects.UploadPage;

import java.io.File;
import java.net.URL;

import static junit.framework.TestCase.assertEquals;
import static junit.framework.TestCase.assertTrue;

public class Steps {
    private WebDriver driver;
    private ButtonsPage buttonsPage;
    private DropdownPage dropdownPage;
    private UploadPage uploadPage;
    private DatePickerPage datePickerPage;
    private ConfigFileReader configFileReader;
    private PageObjectManager pageObjectManager;
    private WebDriverManager webDriverManager;


    @Before
    public void setup() {

        configFileReader = new ConfigFileReader();
        webDriverManager = new WebDriverManager();
        driver = webDriverManager.getDriver();
        pageObjectManager = new PageObjectManager(driver);

    }

    // Scenario 1
    @Given("^user navigates to the DemoQA buttons page$")
    public void user_navigates_to_the_DemoQA_buttons_page() {
        String buttonsPageUrl = configFileReader.getButtonsPageUrl();
        driver.get(buttonsPageUrl);
        buttonsPage = pageObjectManager.getButtonsPage();
    }

    @When("^he clicks the \"([^\"]*)\" button$")
    public void he_clicks_the_button(String buttonType) {
        if (buttonType.equalsIgnoreCase("Double Click Me")) {
            buttonsPage.doubleClickOnButton();
        }
    }

    @Then("^the message with text \"([^\"]*)\" should appear$")
    public void the_message_with_text_should_appear(String expectedText) {
        String actualText = buttonsPage.getDoubleClickMessage();
        assertEquals("The message text does not match!", expectedText, actualText);
    }


    // Scenario 2
    @Given("^the user navigates to the DemoQA dropdown page$")
    public void the_user_navigates_to_the_DemoQA_dropdown_page() {
        String dropdownPageUrl = configFileReader.getDropdownPageUrl();
        driver.get(dropdownPageUrl);
        dropdownPage = pageObjectManager.getDropdownPage();
    }

    @When("^he selects the option \"([^\"]*)\"$")
    public void he_selects_the_option(String option) {
        dropdownPage.selectOption(option);
    }

    @Then("^the selected option should be \"([^\"]*)\"$")
    public void the_selected_option_should_be(String expectedOption) {
        String actualOption = dropdownPage.getSelectedOption();
        assertEquals("The selected option is incorrect!", expectedOption, actualOption);
    }

    // Scenario 3
    @Given("^user navigates to the DemoQA upload page$")
    public void user_navigates_to_the_DemoQA_upload_page() {
        String uploadPageUrl = configFileReader.getUploadPageUrl();
        driver.get(uploadPageUrl);
        uploadPage = pageObjectManager.getUploadPage();
    }

    @When("^he uploads the file \"([^\"]*)\"$")
    public void he_uploads_the_file(String fileName) {
        ClassLoader classLoader = getClass().getClassLoader();
        URL resource = classLoader.getResource(fileName);

        if (resource == null) {
            throw new RuntimeException("File not found in resources: " + fileName);
        }

        String filePath = new File(resource.getFile()).getAbsolutePath();

        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("File not found: " + filePath);
        }

       uploadPage.uploadFile(filePath);
    }

    @Then("^the file \"([^\"]*)\" should be uploaded successfully$")
    public void the_file_should_be_uploaded_successfully(String fileName) {
        String uploadedFileName = pageObjectManager.getUploadPage().getUploadedFileName();
        assertTrue("The uploaded file name is incorrect!", uploadedFileName.contains(fileName));
    }

    // Scenario 4
    @Given("^the user navigates to the DemoQA date picker page$")
    public void the_user_navigates_to_the_DemoQA_date_picker_page() {
        String datePickerPageUrl = configFileReader.getDatePickerPageUrl();
        driver.get(datePickerPageUrl);
        datePickerPage = pageObjectManager.getDatePickerPage();
    }

    @When("^he selects the date \"([^\"]*)\"$")
    public void he_selects_the_date(String date){
        datePickerPage.selectDate(date);
    }

    @Then("^the selected date should be \"([^\"]*)\"$")
    public void the_selected_date_should_be(String expectedDate){
        String actualDate = datePickerPage.getSelectedDate();
        assert actualDate.equals(expectedDate) : "Expected date: " + expectedDate + ", but got: " + actualDate;
    }
    @After
    public void tearDown() {
        if (driver != null) {
            driver.close();
            driver.quit();
        }
    }
}
