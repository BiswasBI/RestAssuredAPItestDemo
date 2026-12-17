import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import pojo.getCourse;

import static io.restassured.RestAssured.*;

public class oAuthTestPOJO {

	public static void main(String[] args) {

		String response=given().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type", "client_credentials")
		.formParam("scope", "trust")
		.when().log().all().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
		System.out.println(response);
		JsonPath js=new JsonPath(response);
		String accesToken=js.get("access_token");
		
		getCourse responseCourseDetails=given().queryParam("access_token", accesToken)
		.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(getCourse.class);
		System.out.println(responseCourseDetails);
	}

}
