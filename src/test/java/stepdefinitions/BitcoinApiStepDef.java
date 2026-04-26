package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.net.URI;
import java.util.logging.Logger;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.junit.Assert;

public class BitcoinApiStepDef {

	Response response;
	Logger log = Logger.getLogger("BitcoinApiTestLogger");
	JSONObject root;

	@Given("I send the get api request")
	public void i_send_the_get_api_request() {
		String endpoint = "https://api.coingecko.com/api/v3/coins/bitcoin";
		String methodType = "GET";
		RequestSpecification restRequest = RestAssured.given().headers("Content-Type", "application/json");
		response = restRequest.request(methodType, URI.create(endpoint));
		log.info("Rest Request send to the endpoint: " + endpoint);
	}

	@When("The response generates sucessfully")
	public void the_response_generates_successfully() throws ParseException {
		int statusCode = response.getStatusCode();
		Assert.assertEquals("API request got failed with the status code: " + statusCode, 200, statusCode);
		String responseBody = response.getBody().asString();
		JSONParser parser = new JSONParser();
		root = (JSONObject) parser.parse(responseBody);
	}

	@Then("Validate the USD, GBP and EUR BPIs are available")
	public void validate_bpis_are_available() {
		JSONObject marketData = (JSONObject) root.get("market_data");
		JSONObject currentPrice = (JSONObject) marketData.get("current_price");

		String usdBPI = currentPrice.get("usd").toString();
		Assert.assertNotNull(usdBPI);
		log.info("Current Price for USD: " + usdBPI);

		String gbpBPI = currentPrice.get("gbp").toString();
		Assert.assertNotNull(gbpBPI);
		log.info("Current Price for GBP: " + gbpBPI);

		String eurBPI = currentPrice.get("eur").toString();
		Assert.assertNotNull(eurBPI);
		log.info("Current Price for EUR: " + eurBPI);
	}

	@And("Validate the market_cap and total_volume present for each BPI")
	public void validate_market_cap_and_total_volume_present() {
		JSONObject marketData = (JSONObject) root.get("market_data");

		// Validate Market Cap
		JSONObject marketCap = (JSONObject) marketData.get("market_cap");

		String usdMarketCap = marketCap.get("usd").toString();
		Assert.assertNotNull(usdMarketCap);
		log.info("Market Cap for USD: " + usdMarketCap);

		String gbpMarketCap = marketCap.get("gbp").toString();
		Assert.assertNotNull(gbpMarketCap);
		log.info("Market Cap for GBP: " + gbpMarketCap);

		String eurMarketCap = marketCap.get("eur").toString();
		Assert.assertNotNull(eurMarketCap);
		log.info("Market Cap for EUR: " + eurMarketCap);

		// Validate Total Volume
		JSONObject totalVolume = (JSONObject) marketData.get("total_volume");

		String usdTotalVolume = totalVolume.get("usd").toString();
		Assert.assertNotNull(usdTotalVolume);
		log.info("Total Volume for USD: " + usdTotalVolume);

		String gbpTotalVolume = totalVolume.get("gbp").toString();
		Assert.assertNotNull(gbpTotalVolume);
		log.info("Total Volume for GBP: " + gbpTotalVolume);

		String eurTotalVolume = totalVolume.get("eur").toString();
		Assert.assertNotNull(eurTotalVolume);
		log.info("Total Volume for EUR: " + eurTotalVolume);
	}

	@And("Validate the price change percentage over the last 24 hours is present")
	public void validate_price_change_percentage_24h() {
		JSONObject marketData = (JSONObject) root.get("market_data");
		String priceChange24Hrs = marketData.get("price_change_percentage_24h").toString();
		Assert.assertNotNull(priceChange24Hrs);
		log.info("Price Change Percentage over the last 24 hours: " + priceChange24Hrs);
	}

	@And("Validate the homepage url is present")
	public void validate_homepage_url_present() {
		JSONObject links = (JSONObject) root.get("links");
		JSONArray homepage = (JSONArray) links.get("homepage");
		String homePageURL = homepage.get(0).toString();
		Assert.assertNotNull(homePageURL);
		log.info("Homepage URL: " + homePageURL);
	}
}