@ebayTests
Feature: Ebay Cart Validation

@Scenario1
Scenario: Validate Ebay Cart updates approriately after adding the product
Given I open browser and navigate to <https://www.ebay.com>
When I search for <book> and select the first product
And Add the product to cart
Then Verify the cart gets updated
And I close the browser

@Scenario2
Scenario: Validate Ebay Cart updates approriately after adding the product
Given I open browser and navigate to <https://www.ebay.com>
When I search for <book> and select the first product
And Add the product to cart
When I search for <pen> and select the first product
And Add the product to cart
Then Verify the cart gets updated
And I close the browser