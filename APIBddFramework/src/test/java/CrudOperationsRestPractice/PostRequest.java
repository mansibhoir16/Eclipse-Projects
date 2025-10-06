package CrudOperationsRestPractice;
import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;

import com.fasterxml.jackson.databind.util.JSONPObject;

import io.cucumber.cienvironment.internal.com.eclipsesource.json.JsonObject;
import io.restassured.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
public class PostRequest {

	
public static void main() {
	
	//Create JSON Object
	JSONPObject jsondata = new JSONObject();
	jsondata.put("name", "Mansi");
	jsondata.put("job","QA");
	
	Response response = given().baseUri("https://reqres.in").contentType(ContentType.JSON)
									.header("x-api-key","reqres-free-v1")
									.body(jsondata.toJSONString())
									.when().post("/api/users")
									.then().log().all().extract().response();
	
}
	
}


