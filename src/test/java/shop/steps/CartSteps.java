
package shop.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;

import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @Given("the shopping cart is empty")
    public void theShoppingCartIsEmpty() {
        world.reset();
    }

    @When("I add {int} {string} to the cart")
    public void iAddProductToCart(int quantity, String product) {
        world.cart.addItem(product, quantity);
    }

    @When("I try to add {int} {string} to the cart")
    public void iTryToAddProductToCart(int quantity, String product) {
        world.lastError = null;

        try {
            world.cart.addItem(product, quantity);
        } catch (Exception e) {
            world.lastError = e;
        }
    }

    @When("I remove {string} from the cart")
    public void iRemoveProductFromCart(String product) {
        world.cart.removeItem(product);
    }

    @When("I apply coupon {string}")
    public void iApplyCoupon(String coupon) {
        world.cart.applyCoupon(coupon);
    }

    @When("I try to apply coupon {string}")
    public void iTryToApplyCoupon(String coupon) {
        world.lastError = null;

        try {
            world.cart.applyCoupon(coupon);
        } catch (Exception e) {
            world.lastError = e;
        }
    }

    @Then("the cart subtotal should be {double}")
    public void theCartSubtotalShouldBe(double expected) {
        assertEquals(expected, world.cart.getSubtotal(), 0.001);
    }

    @Then("the discount should be {double}")
    public void theDiscountShouldBe(double expected) {
        assertEquals(expected, world.cart.getDiscount(), 0.001);
    }

    @Then("the shipping should be {double}")
    public void theShippingShouldBe(double expected) {
        assertEquals(expected, world.cart.getShipping(), 0.001);
    }

    @Then("an error should occur")
    public void anErrorShouldOccur() {
        assertNotNull(world.lastError,
            "Expected an error, but no error occurred");
    }

    @Then("the error message should be {string}")
    public void theErrorMessageShouldBe(String expectedMessage) {
        assertNotNull(world.lastError);
        assertEquals(expectedMessage, world.lastError.getMessage());
    }

    @Then("the {string} should not be in the cart")
    public void productShouldNotBeInCart(String product) {
        assertEquals(0, world.cart.getQuantity(product));
    }

    @When("I add these products to the cart")
    public void iAddTheseProductsToTheCart(DataTable dataTable) {

        for (java.util.Map<String, String> row :
                dataTable.asMaps(String.class, String.class)) {

            String product = row.get("product");
            int quantity = Integer.parseInt(row.get("quantity"));

            world.cart.addItem(product, quantity);
        }
    }
    @Then("the cart total should be {double}")
public void theCartTotalShouldBe(double expected) {
    assertEquals(expected, world.cart.getTotal(), 0.001);
}
}
