package practice1;

import io.restassured.*;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
;
public class Test1 {
	    private static RequestSpecification requestSpec;

	    public static void main(String[] args) {
	        requestSpec = new RequestSpecBuilder()
	            .setBaseUri("https://jsonplaceholder.typicode.com")
	            .setBasePath("/todos/{id}")
	            .build();
	        
	        Response response = RestAssured.given().log().all().spec(requestSpec).pathParam("id", 4).when().get().then().log().all().extract().response();
	        
	        System.out.println(response.contentType());
	        JsonPath jp = new JsonPath(response.asString());
	        String title = jp.get("title");
	        boolean completed = jp.getBoolean("completed");
	        System.out.println("title is "+title+" and completed is "+completed);
	        
	    }
	}