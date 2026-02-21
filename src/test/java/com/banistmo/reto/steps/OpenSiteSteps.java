package com.banistmo.reto.steps;

import com.banistmo.reto.screenplay.Actor;
import com.banistmo.reto.tasks.EnsureTitleContains;
import com.banistmo.reto.tasks.OpenUrl;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class OpenSiteSteps {

    private WebDriver driver;
    private Actor actor;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1366,768");
        driver = new ChromeDriver(options);
        actor = new Actor("Sebas", driver);
    }

    @Given("que el usuario abre la página principal de Banistmo")
    public void dado_el_usuario_abre_la_pagina() {
        actor.attemptsTo(new OpenUrl("https://www.banistmo.com/wps/portal/banistmo/personas/"));
    }

    @When("el usuario revisa el título de la página")
    public void cuando_el_usuario_revisa_el_titulo() {
        // Acción opcional: podrías realizar comprobaciones intermedias aquí
    }

    @Then("el título debe contener {string}")
    public void entonces_el_titulo_debe_contener(String texto) {
        actor.attemptsTo(new EnsureTitleContains(texto));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
