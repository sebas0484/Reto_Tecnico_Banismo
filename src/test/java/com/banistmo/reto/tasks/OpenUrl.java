package com.banistmo.reto.tasks;

import com.banistmo.reto.screenplay.Actor;
import com.banistmo.reto.screenplay.Task;

/**
 * Task that opens a URL in the actor's WebDriver.
 */
public class OpenUrl implements Task {
    private final String url;

    public OpenUrl(String url) {
        this.url = url;
    }

    @Override
    public void performAs(Actor actor) {
        actor.getDriver().get(url);
    }
}
