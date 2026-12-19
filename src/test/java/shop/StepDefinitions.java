package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.ParameterType;
import io.cucumber.datatable.DataTable;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class StepDefinitions {

    private final World world;   // picocontainer ye inject karega

    public StepDefinitions(World world) {
        this.world = world;
    }

    // ---- Task 2C: Custom Parameter Type ----
    // "$60.00" ko double 60.0 mein badalta hai
    @ParameterType("\\$(\\d+(?:\\.\\d{1,2})?)")
    public double money(String amount) {
        return Double.parseDouble(amount);
    }

    // ---------- Given ----------
    @Given("an empty cart")
    public void an_empty_cart() {
        world.cart = new Cart();
        world.caughtError = null;
    }

    @When("the customer adds {int} {string}")
    public void the_customer_adds(int qty, String item) {
        world.cart.addItem(item, qty);
    }

    // ---------- When ----------
    @When("the customer removes {string}")
    public void the_customer_removes(String item) {
        world.cart.removeItem(item);
    }

    @When("the customer applies code {string}")
    public void the_customer_applies_code(String code) {
        world.cart.applyCode(code);
    }

    // Task 2B: Data Table (asMaps use karta hai)
    @When("the customer adds these items:")
    public void the_customer_adds_these_items(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            String item = row.get("item");
            int qty = Integer.parseInt(row.get("quantity"));
            world.cart.addItem(item, qty);
        }
    }

    // Negative steps: error ko pakadna (2G)
    @When("the customer tries to add {int} {string}")
    public void the_customer_tries_to_add(int qty, String item) {
        try {
            world.cart.addItem(item, qty);
        } catch (RuntimeException e) {
            world.caughtError = e;
        }
    }

    @When("the customer tries to apply code {string}")
    public void the_customer_tries_to_apply_code(String code) {
        try {
            world.cart.applyCode(code);
        } catch (RuntimeException e) {
            world.caughtError = e;
        }
    }

    // ---------- Then ----------
    @Then("the cart has {int} {string}")
    public void the_cart_has(int qty, String item) {
        assertEquals(qty, world.cart.getQuantity(item));
    }

    @Then("the cart does not contain {string}")
    public void the_cart_does_not_contain(String item) {
        assertFalse(world.cart.contains(item));
    }

    @Then("the subtotal is {double}")
    public void the_subtotal_is(double expected) {
        assertEquals(expected, world.cart.subtotal(), 0.001);
    }

    @Then("the discounted subtotal is {double}")
    public void the_discounted_subtotal_is(double expected) {
        assertEquals(expected, world.cart.discountedSubtotal(), 0.001);
    }

    @Then("the shipping is {double}")
    public void the_shipping_is(double expected) {
        assertEquals(expected, world.cart.shipping(), 0.001);
    }

    // Task 2C: custom type {money} do steps mein use hua
    @Then("the total is {money}")
    public void the_total_is(double expected) {
        assertEquals(expected, world.cart.total(), 0.001);
    }

    @Then("the subtotal shown is {money}")
    public void the_subtotal_shown_is(double expected) {
        assertEquals(expected, world.cart.subtotal(), 0.001);
    }

    // 2G: exact error message check
    @Then("the error is {string}")
    public void the_error_is(String expected) {
        assertNotNull(world.caughtError, "Koi exception nahi aaya");
        assertEquals(expected, world.caughtError.getMessage());
    }
}