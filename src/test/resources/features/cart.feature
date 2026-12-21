
@shopping
Feature: Shopping Cart

  Background:
    Given the shopping cart is empty

  @smoke @regression @basic
  Scenario: Add one product to cart
    When I add 2 "Pen" to the cart
    Then the cart subtotal should be 4

  @smoke @regression @basic
  Scenario: Add multiple products to cart
    When I add 2 "Pen" to the cart
    And I add 1 "Notebook" to the cart
    Then the cart subtotal should be 9

  @negative
  Scenario: Reject zero quantity
    When I try to add 0 "Pen" to the cart
    Then an error should occur

  @negative
  Scenario: Reject unknown product
    When I try to add 1 "Mobile" to the cart
    Then an error should occur

  @negative
  Scenario: Reject quantity above maximum
    When I try to add 11 "Pen" to the cart
    Then an error should occur

  @negative
  Scenario: Removed item should not appear in cart
    When I add 1 "Pen" to the cart
    And I remove "Pen" from the cart
    Then the "Pen" should not be in the cart

  @regression @coupon
  Scenario: Apply SAVE10 discount
    When I add 2 "Backpack" to the cart
    And I apply coupon "SAVE10"
    Then the discount should be 8

  @regression @coupon
  Scenario: Apply SAVE20 discount
    When I add 2 "Backpack" to the cart
    And I add 1 "Headphones" to the cart
    And I apply coupon "SAVE20"
    Then the discount should be 28

  @negative @regression
  Scenario: Reject SAVE20 below minimum subtotal
    When I add 1 "Pen" to the cart
    And I try to apply coupon "SAVE20"
    Then an error should occur

  @regression @shipping
  Scenario: Free shipping on discounted subtotal of 50 or more
    When I add 1 "Headphones" to the cart
    Then the shipping should be 0

  @regression @shipping
  Scenario: Charge shipping below 50
    When I add 1 "Pen" to the cart
    Then the shipping should be 5

  @regression @outline
  Scenario Outline: Add different products using scenario outline
    When I add <quantity> "<product>" to the cart
    Then the cart subtotal should be <subtotal>

    Examples:
      | quantity | product    | subtotal |
      | 1        | Pen        | 2        |
      | 2        | Pen        | 4        |
      | 1        | Notebook   | 5        |
      | 2        | Notebook   | 10       |
      | 1        | Backpack   | 40       |
      | 1        | Headphones | 60       |

  @regression @custom
  Scenario: Add product using custom parameter
    When I add 2 Pen using custom parameter
    Then the cart subtotal should be 4

  @regression @datatable
  Scenario: Add multiple products using data table
    When I add these products to the cart
      | product  | quantity |
      | Pen      | 2        |
      | Notebook | 1        |
    Then the cart subtotal should be 9

  @negative
  Scenario: Verify invalid coupon error message
    When I try to apply coupon "INVALID"
    Then the error message should be "Invalid coupon code"
  @basic
  Scenario: Empty cart total should be zero
    Then the cart total should be 0

  @basic
  Scenario: Add the same item twice
    When I add 1 "Pen" to the cart
    And I add 1 "Pen" to the cart
    Then the cart subtotal should be 4