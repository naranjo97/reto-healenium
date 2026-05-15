package com.reto.healenium.stepdefinitions;

import com.reto.healenium.questions.InventoryQuestion;
import com.reto.healenium.tasks.LoginTask;
import com.reto.healenium.tasks.LoginTaskWithHealing;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.Assert.assertTrue;

public class LoginStepDefinitions {

    private WebDriver driver;
    private final Actor actor = Actor.named("Cami");

    @Before
    public void setUp() throws Exception {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        org.openqa.selenium.remote.HttpCommandExecutor executor =
                new org.openqa.selenium.remote.HttpCommandExecutor(
                        new URL("http://localhost:8085")
                );

        driver = new RemoteWebDriver(executor, options);
        actor.can(BrowseTheWeb.with(driver));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("que el usuario abre SauceDemo")
    public void queElUsuarioAbreSauceDemo() {
        actor.attemptsTo(Open.url("https://www.saucedemo.com/"));
    }

    @When("ingresa sus credenciales")
    public void ingresaSusCredenciales() {
        actor.attemptsTo(LoginTask.login());
    }

    @When("el locator del campo usuario cambia en el HTML")
    public void elLocatorDelCampoUsuarioCambiaEnElHTML() {
        ((JavascriptExecutor) driver)
                .executeScript("document.getElementById('user-name').id = 'user-name-v2';");
    }

    @And("ingresa sus credenciales con healing")
    public void ingresaSusCredencialesConHealing() {
        actor.attemptsTo(LoginTaskWithHealing.login());
    }

    @Then("debe visualizar el inventario")
    public void debeVisualizarElInventario() {
        assertTrue(InventoryQuestion.inventoryIsVisible().answeredBy(actor));
    }
}