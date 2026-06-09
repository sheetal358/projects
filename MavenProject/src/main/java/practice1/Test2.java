package practice1;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

//verify response status code and body

public class Test2 {
	private static RequestSpecification requestSpec;

	public static void main(String[] args) {
		requestSpec = new RequestSpecBuilder()
				.setBaseUri("https://jsonplaceholder.typicode.com/todos")
				.build();
		
		String res = RestAssured.given().spec(requestSpec).
				body("{\r\n"
						+ "    \"userId\": 919,\r\n"
						+ "    \"id\": 1,\r\n"
						+ "    \"title\": \"123hello this is sci book\",\r\n"
						+ "    \"completed\": true\r\n"
						+ "}")
				.log().all().when().post().then().log().all().extract().response().asString();
		
		JsonPath js = new JsonPath(res);
		String id = js.get("id").toString();
		System.out.println("id "+id);

		System.out.println("get method----------------------------------------------------------------");
		
		Response response2 = RestAssured
				.given().baseUri("https://jsonplaceholder.typicode.com").basePath("/todos/{id}").log().all().pathParam("id", 412)
				.when().get()
				.then().log().all().extract().response();
		
		System.out.println(response2.asString());


	System.out.println("put method----------------------------------------------------------------");
		
		Response res1 = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
				.basePath("/todos/{id}")
				.pathParam("id", 412)
				.body("{\r\n"
						+ "    \"userId\": 31,\r\n"
						+ "    \"id\": 41123,\r\n"
						+ "    \"title\": \"12345678hello this is sci book\",\r\n"
						+ "    \"completed\": true\r\n"
						+ "}")
				.log().all()
				.when().put()
				.then().log().all().extract().response();
		
		System.out.println(res1.asString());

	}

}
