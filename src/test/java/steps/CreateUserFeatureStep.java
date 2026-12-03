package steps;

import driver.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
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


    @And("hago/hacer clic en {string}")
    public void hagoClicEn(String button) {
        switch (button){
            case "Sign In":
                homePage.darClick();
                break;
            case "Register Now!":
                loginPage.darClick();
                break;
            case "Save Account Information":
                createUserPage.darClick();
                break;


        }


    }

    @Then("estoy en la página de registro {string}")
    public void estoyEnLaPáginaDeRegistro(String url) {
    }

    @When("ingreso el username {string}")
    public void ingresoElUsername(String userId) {
        createUserPage.escribirUserId(userId);
    }

    @And("ingreso el password {string}")
    public void ingresoElPassword(String newPass) {
        createUserPage.escribirNewPass(newPass);
    }

    @And("repito el password {string}")
    public void repitoElPassword(String repPass) {
        createUserPage.escribirRepeatPass(repPass);
    }

    @And("ingreso el primer nombre {string}")
    public void ingresoElPrimerNombre(String firstName) {
        createUserPage.escribirPrimerNombre(firstName);
    }

    @And("ingreso el apellido {string}")
    public void ingresoElApellido(String lastName) {
        createUserPage.escribirApellido(lastName);
    }

    @And("ingreso el email {string}")
    public void ingresoElEmail(String email) {
        createUserPage.escribirEmail(email);
    }

    @And("ingreso el teléfono {string}")
    public void ingresoElTelefono(String phone) {
        createUserPage.escribirTelefono(phone);
    }

    @And("ingreso la dirección {string}")
    public void ingresoLaDireccion(String address1) {
        createUserPage.escribirDireccion(address1);
    }

    @And("ingreso la ciudad {string}")
    public void ingresoLaCiudad(String city) {
        createUserPage.escribirCiudad(city);
    }

    @And("ingreso el estado {string}")
    public void ingresoElEstado(String state) {
        createUserPage.escribirEstado(state);
    }

    @And("ingreso el zip {string}")
    public void ingresoElZip(String zip) {
        createUserPage.escribirZip(zip);
    }

    @And("ingreso el país {string}")
    public void ingresoElPais(String country) {
        createUserPage.escribirPais(country);
    }
}
