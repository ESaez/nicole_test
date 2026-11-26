package pages;

import interfaces.ButtonInterface;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage implements ButtonInterface {

    public HomePage(WebDriver driver){
        super(driver);

    }

    private By signInLocator = By.xpath("//*[@id=\"MenuContent\"]/a[2]");


    public void darClick() {
        click(signInLocator);

    }

    public void accederAURL(String url) {

        navigateTo(url);
    }
}
