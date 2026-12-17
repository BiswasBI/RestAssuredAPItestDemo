import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import files.payload;

public class parameterizationDynamicPayload {

	@Test(dataProvider="googleMapData")
	public void googleMap(String name, String phoneNum) {
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response=given().header("Content-Type","application/json")
		.body(payload.googleMapPayload(name, phoneNum))
		.when().post("/maps/api/place/add/json?key=qaclick123")
		.then().statusCode(200).extract().response().asString();
		
		JsonPath js=new JsonPath(response);
		String place_id=js.get("place_id");
		System.out.println(place_id);
	}
	
	
	@DataProvider(name="googleMapData")
	public Object[][] getData() {
		return new Object[][] {{"Frontline house","(+91) 983 893 3937"},{"Nikee house","(+91) 777 888 1212"},{"Pepperfry house","(+91) 666 777 8989"}};
	}
}
