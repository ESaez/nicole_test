package pages;

import interfaces.ButtonInterface;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage  extends BasePage implements ButtonInterface {


    private By registerNowLocator = By.xpath("//*[@id=\"Catalog\"]/a");

    //contructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void darClick() {
        click(registerNowLocator);
    }
}
