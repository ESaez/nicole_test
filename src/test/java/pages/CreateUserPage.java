package pages;


import interfaces.ButtonInterface;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CreateUserPage extends BasePage implements ButtonInterface {

    // User Information (primera tabla del formulario)
    private By userIdLocator = By.xpath("//*[@id=\"Catalog\"]/form/table[1]/tbody/tr[1]/td[2]/input");
    private By newPassLocator = By.xpath("//*[@id=\"Catalog\"]/form/table[1]/tbody/tr[2]/td[2]/input");
    private By repeatPassLocator = By.xpath("//*[@id=\"Catalog\"]/form/table[1]/tbody/tr[3]/td[2]/input");

    // Account Information (segunda tabla del formulario)
    private By firstNameLocator = By.xpath("//*[@id=\"Catalog\"]/form/table[2]/tbody/tr[1]/td[2]/input");
    private By lastNameLocator = By.xpath("//*[@id=\"Catalog\"]/form/table[2]/tbody/tr[2]/td[2]/input");
    private By emailLocator = By.xpath("//*[@id=\"Catalog\"]/form/table[2]/tbody/tr[3]/td[2]/input");
    private By phoneLocator = By.xpath("//*[@id=\"Catalog\"]/form/table[2]/tbody/tr[4]/td[2]/input");
    private By address1Locator = By.xpath("//*[@id=\"Catalog\"]/form/table[2]/tbody/tr[5]/td[2]/input");
    private By cityLocator = By.xpath("//*[@id=\"Catalog\"]/form/table[2]/tbody/tr[7]/td[2]/input");
    private By stateLocator = By.xpath("//*[@id=\"Catalog\"]/form/table[2]/tbody/tr[8]/td[2]/input");
    private By zipLocator = By.xpath("//*[@id=\"Catalog\"]/form/table[2]/tbody/tr[9]/td[2]/input");
    private By countryLocator = By.xpath("//*[@id=\"Catalog\"]/form/table[2]/tbody/tr[10]/td[2]/input");
    private By submitClickLocator = By.xpath("//*[@id=\"Catalog\"]/form/input");

    // Botón "Save Account Information"
    private By saveAccountLocator = By.xpath("//*[@id=\"Catalog\"]/form//input[@value=\"Save Account Information\"]");


    public CreateUserPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void darClick() {
        click(submitClickLocator);
    }

    public void escribirUserId(String userId) {
        escribir(userIdLocator, userId);
    }

    public void escribirNewPass(String newPass) {
        escribir(newPassLocator, newPass);
    }

    public void escribirRepeatPass(String repPass) {
        escribir(repeatPassLocator, repPass);
    }

    public void escribirPrimerNombre(String firstName) {
        escribir(firstNameLocator, firstName);
    }

    public void escribirApellido(String lastName) {
        escribir(lastNameLocator, lastName);
    }

    public void escribirEmail(String email) {
        escribir(emailLocator, email);
    }

    public void escribirTelefono(String phone) {
        escribir(phoneLocator, phone);
    }

    public void escribirDireccion(String address1) {
        escribir(address1Locator, address1);
    }

    public void escribirCiudad(String city) {
        escribir(cityLocator, city);
    }

    public void escribirEstado(String state) {
        escribir(stateLocator, state);
    }

    public void escribirZip(String zip) {
        escribir(zipLocator, zip);
    }

    public void escribirPais(String country) {
        escribir(countryLocator, country);
    }
}
