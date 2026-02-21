package com.banistmo.reto.tasks;

import com.banistmo.reto.screenplay.Actor;
import com.banistmo.reto.screenplay.Task;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Task that asserts the page title contains the given text.
 */
public class EnsureTitleContains implements Task {
    private final String expected;

    public EnsureTitleContains(String expected) {
        this.expected = expected;
    }

    @Override
    public void performAs(Actor actor) {
        String title = actor.getDriver().getTitle();
        assertTrue(title != null && title.contains(expected), "Expected title to contain: " + expected + " but was: " + title);
    }
}
