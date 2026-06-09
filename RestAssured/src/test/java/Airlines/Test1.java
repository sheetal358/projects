package Airlines;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;

import RestUtils.RestUtils;
import Utils.JsonUtils;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Test1 {
	
	@Test
	public void createAirlineUsingMap() throws StreamReadException, DatabindException, IOException {
		String env = System.getProperty("env") == null ? "qa" : System.getProperty("env");
		Map<String, String> data = JsonUtils.getJsonDataAsMap("/"+env+"/airlinesApiData.json");
		String endpoint = data.get("airlineEndpoint");
		Map<String, Object> payload = Payload1.createAirlinePayloadFromMap("1234534", "Vistara", "India", "https://upload.wikimedia.org/wikipedia/en/thumb/9/9b/Qatar_Airways_Logo.svg/sri_lanka.png", "From India", "Jai Ho", "www.srilankaaairways.com", "1990");
		Map<String,String> headers = new HashMap<>();
		headers.put("Content-Type", "application/json");

		Response response = RestUtils.performPost(endpoint, payload, headers);
		
		Assert.assertEquals(response.statusCode(), 200);
	}
		
	@Test
	public void createAirlineUsingString() {
		String endpoint = "https://api.instantwebtools.net/v1/airlines";
		String payload = Payload1.createAirlinePayloadFromString("1234534", "Vistara", "India", "https://upload.wikimedia.org/wikipedia/en/thumb/9/9b/Qatar_Airways_Logo.svg/sri_lanka.png", "From India", "Jai Ho", "www.srilankaaairways.com", "1990");
		Map<String,String> headers = new HashMap<>();
		headers.put("Content-Type", "application/json");

		Response response = RestUtils.performPost(endpoint, payload, headers);
		
		Assert.assertEquals(response.statusCode(), 200);
	}
}
