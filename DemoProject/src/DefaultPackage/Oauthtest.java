package DefaultPackage;
import static io.restassured.RestAssured.*;

import io.restassured.path.json.JsonPath;
public class Oauthtest {

	public static void main(String[] args) {
		// Post Request for generating token

		String response = given().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("grant_type", "client_credentials")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("scope", "trust")
		.when().log().all().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asPrettyString();
		System.out.println(response);
		System.out.println();
		//Retrieve access token from Response using Jsonpath
		
		JsonPath jsonpath = new JsonPath(response);
		String Accesstoken = jsonpath.getString("access_token");
		
		//Get Course Details
		//Get request
		
		String Response2 = given().queryParam("access_token", Accesstoken)
		.when().log().all().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").asPrettyString();
		System.out.println(Response2);
		
	}

}
