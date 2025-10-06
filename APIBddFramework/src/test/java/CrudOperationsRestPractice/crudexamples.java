package CrudOperationsRestPractice;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

import io.restassured.*;
import io.restassured.http.ContentType;
public class crudexamples {
	public static void main(String[] args) {
		//Get Request
		Response response = given().baseUri("https://reqres.in").header("x-api-key","reqres-free-v1")
							.when().get("/api/users?page=2")
							.then().assertThat().statusCode(200).log().all().extract().response();
		
		
				
	}
}
