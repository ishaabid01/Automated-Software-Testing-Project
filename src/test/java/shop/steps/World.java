
package shop.steps;

import shop.Cart;

public class World {

    public Cart cart;
    public Exception lastError;

    public World() {
        reset();
    }

    public void reset() {
        cart = new Cart();
        lastError = null;
    }
}
