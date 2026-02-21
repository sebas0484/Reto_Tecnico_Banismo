package com.banistmo.reto.screenplay;

import org.openqa.selenium.WebDriver;

public class Actor {
    private final String name;
    private final WebDriver driver;

    public Actor(String name, WebDriver driver) {
        this.name = name;
        this.driver = driver;
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void attemptsTo(Task... tasks) {
        for (Task t : tasks) {
            try {
                t.performAs(this);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
