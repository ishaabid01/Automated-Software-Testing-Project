
package shop.steps;

import io.cucumber.java.ParameterType;
import io.cucumber.java.en.When;

public class AdvancedCartSteps {

    private final World world;

    public AdvancedCartSteps(World world) {
        this.world = world;
    }

    @ParameterType("Pen|Notebook|Backpack|Headphones")
    public String product(String name) {
        return name;
    }

    @When("I add {int} {product} using custom parameter")
    public void addProductUsingCustomParameter(int quantity, String product) {
        world.cart.addItem(product, quantity);
    }
}
