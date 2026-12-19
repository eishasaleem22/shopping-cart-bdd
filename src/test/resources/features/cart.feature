Feature: Shopping Cart
  As a customer
  I want to add items, apply discount codes and see my total
  So that I can check out correctly

  Background:
    Given an empty cart

  @smoke
  Scenario: Add one item
    When the customer adds 1 "Notebook"
    Then the cart has 1 "Notebook"
    And the subtotal is 5.0

  @smoke
  Scenario: Add the same item twice increases quantity
    When the customer adds 2 "Pen"
    And the customer adds 3 "Pen"
    Then the cart has 5 "Pen"

  @regression
  Scenario: Remove an item
    Given the customer adds 1 "Backpack"
    When the customer removes "Backpack"
    Then the cart does not contain "Backpack"
    But the subtotal is 0.0

  @smoke
  Scenario: Empty cart total is zero
    Then the subtotal is 0.0

  @regression
  Scenario: Subtotal of mixed items
    When the customer adds 2 "Pen"
    And the customer adds 1 "Backpack"
    Then the subtotal is 44.0

  @regression
  Scenario: Shipping is charged on a small order
    When the customer adds 1 "Notebook"
    Then the shipping is 5.0

  @regression
  Scenario: Shipping is free on a large order
    When the customer adds 1 "Headphones"
    Then the shipping is 0.0

  # ---------- Task 2A: Scenario Outline (discount + shipping boundary) ----------
  @regression
  Scenario Outline: Discount codes and shipping boundary
    When the customer adds <qty> "<item>"
    And the customer applies code "<code>"
    Then the discounted subtotal is <discounted>
    And the shipping is <ship>

    Examples:
      | item       | qty | code   | discounted | ship |
      | Notebook   | 1   | SAVE10 | 4.5        | 5.0  |
      | Backpack   | 2   | SAVE20 | 80.0       | 0.0  |
      | Backpack   | 3   | SAVE20 | 96.0       | 0.0  |
      | Headphones | 1   | SAVE20 | 60.0       | 0.0  |
      | Notebook   | 10  | SAVE10 | 45.0       | 5.0  |
      | Backpack   | 1   | SAVE10 | 36.0       | 5.0  |
      | Headphones | 1   | SAVE10 | 54.0       | 0.0  |

  # ---------- Task 2B: Data Table ----------
  @regression
  Scenario: Add several items from a table
    When the customer adds these items:
      | item     | quantity |
      | Pen      | 2        |
      | Notebook | 3        |
    Then the subtotal is 19.0

  # ---------- Task 2C: Custom Parameter Type (money) ----------
  @regression
  Scenario: Total shown as money
    When the customer adds 1 "Headphones"
    Then the total is $60.00

  @regression
  Scenario: Subtotal shown as money
    When the customer adds 2 "Notebook"
    Then the subtotal shown is $10.00

  # ---------- Task 1E / 2G: Negative scenarios (errors) ----------
  @negative
  Scenario: Quantity zero is refused
    When the customer tries to add 0 "Pen"
    Then the error is "Quantity must be at least 1"

  @negative
  Scenario: Cannot add an eleventh unit
    Given the customer adds 10 "Pen"
    When the customer tries to add 1 "Pen"
    Then the error is "Cannot have more than 10 of any item"

  @negative
  Scenario: Invalid discount code is refused
    When the customer tries to apply code "FREESTUFF"
    Then the error is "Invalid code"

  @negative
  Scenario: Item is absent after removal
    Given the customer adds 1 "Backpack"
    When the customer removes "Backpack"
    Then the cart does not contain "Backpack"