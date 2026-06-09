package RestUtils;

import java.util.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class RestUtils {
	
	public static Response performPost(String endpoint, String requestPayload, Map<String,String> headers) {
		Response response = RestAssured.given().log().all().baseUri(endpoint)
				.headers(headers)
				.body(requestPayload)
				.post()
				.then().log().all().extract().response();
		
		return response;
	}
	
	public static Response performPost(String endpoint, Map<String,Object> requestPayload, Map<String,String> headers) {
		Response response = RestAssured.given().log().all().baseUri(endpoint)
				.headers(headers)
				.body(requestPayload)
				.post()
				.then().log().all().extract().response();
		
		return response;
	}
}
