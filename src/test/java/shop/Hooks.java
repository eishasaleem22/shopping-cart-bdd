package shop;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void beforeScenario() {
        world.cart = new Cart();       // har scenario se pehle fresh cart
        world.caughtError = null;
    }

    @After
    public void afterScenario() {
        world.cart = null;             // cleanup
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("Step failed in scenario: " + scenario.getName());
        }
    }
}
