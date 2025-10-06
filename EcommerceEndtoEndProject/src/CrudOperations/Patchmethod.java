package CrudOperations;

import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Patchmethod {
	@Test
	public void test01() {
		//Create object of jsonObject
		
		JSONObject jsondata= new JSONObject();
		jsondata.put("name", "morpheus");
		//Patch Method
				Response patchresponse = given().log().all().baseUri("https://reqres.in").contentType(ContentType.JSON)
										.header("x-api-key","reqres-free-v1").body(jsondata.toJSONString()).when().patch("/api/users/2")
												.then().assertThat().statusCode(200).log().all().extract().response();
		
	}
	
}
