package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class UploadPage {

    WebDriver driver;


    @FindBy(how = How.ID, using = "uploadFile")
    private WebElement fileInput;


    @FindBy(how = How.ID, using = "uploadedFilePath")
    private WebElement uploadedFilePath;


    public UploadPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    public void uploadFile(String filePath) {
        fileInput.sendKeys(filePath);
    }

    public String getUploadedFileName() {
        return uploadedFilePath.getText();
    }
}
