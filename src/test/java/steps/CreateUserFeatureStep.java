package steps;

import driver.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.CreateUserPage;
import pages.HomePage;
import pages.LoginPage;

public class CreateUserFeatureStep {

    private final CreateUserPage createUserPage;
    private final HomePage homePage = new HomePage(DriverManager.getDriver());
    private final LoginPage loginPage = new LoginPage(DriverManager.getDriver());



    public CreateUserFeatureStep() {
        this.createUserPage= new CreateUserPage(DriverManager.getDriver() );

    }

    public CreateUserFeatureStep(CreateUserPage createUserPage) {
        this.createUserPage = createUserPage;
    }

    @Given("ingreso a {string}")
    public void IngresarA(String url) {
homePage.accederAURL(url);
    }


    @And("hago clic en {string}")
    public void hagoClicEn(String button) {
        switch (button){
            case "Sign In":
                homePage.darClick();
                break;
            case "Register Now!":
                loginPage.darClick();
                break;

        }


    }

    @Then("estoy en la página de registro {string}")
    public void estoyEnLaPáginaDeRegistro(String url) {
    }
}
