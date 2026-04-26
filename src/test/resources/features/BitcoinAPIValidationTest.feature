Feature: Bitcoin API Validation Test

@apiTest
Scenario: Verify the the required fields are present in the reponse
Given I send the get api request
When The response generates sucessfully
Then Validate the USD, GBP and EUR BPIs are available
And Validate the market_cap and total_volume present for each BPI
And Validate the price change percentage over the last 24 hours is present
And Validate the homepage url is present