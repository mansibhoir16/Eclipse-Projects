package CrudOperations;
import io.restassured.*;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
public class GetMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Response Response = given().baseUri("https://reqres.in")
				.header("x-api-key","reqres-free-v1")
		.when().get("/api/users?page=2")
				.then().log().all().extract().response();
		
		
		

	}

}
