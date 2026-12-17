import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

public class JiraTicketCreateTest {

	public static void main(String[] args) {

		RestAssured.baseURI="https://arpitabkeya25.atlassian.net";
		String response=given().log().all().header("Content-Type","application/json")
		.header("Authorization","Basic YXJwaXRhYmtleWEyNUBnbWFpbC5jb206QVRBVFQzeEZmR0YwM3dUVnZUSk9La2lVUFlEbjV5bEUxWEZTbHpPVm5mZ0tBQTNleTMyWnZRUGp5SFVyNlJYSDJucHMyMkZTbW0yc1ViWU95N1JFeFlOLUxEMXBpdTZtY0JRUm5rcmthemZ1MTRTTzh5Q0xNR0syOTQxTVc2X1ZFU0tIMFFtb2tadmVHOE9TdWlHdlY3M2QyUnlId2YwZDBYX0FncjNLdzlrdkFRenJIbmR4akNZPUExRTY4MTA0")
		.body("\r\n"
				+ "{\r\n"
				+ "  \"fields\": {\r\n"
				+ "    \"project\": {\r\n"
				+ "      \"key\": \"KAN\"\r\n"
				+ "    },\r\n"
				+ "    \"summary\": \"New issue- new logo link not working-Automation\",\r\n"
				+ "    \"description\": {\r\n"
				+ "      \"type\": \"doc\",\r\n"
				+ "      \"version\": 1,\r\n"
				+ "      \"content\": [\r\n"
				+ "        {\r\n"
				+ "          \"type\": \"paragraph\",\r\n"
				+ "          \"content\": [\r\n"
				+ "            {\r\n"
				+ "              \"type\": \"text\",\r\n"
				+ "              \"text\": \"Creating an issue using project keys and issue type names using the REST API.\"\r\n"
				+ "            }\r\n"
				+ "          ]\r\n"
				+ "        }\r\n"
				+ "      ]\r\n"
				+ "    },\r\n"
				+ "    \"issuetype\": {\r\n"
				+ "      \"name\": \"Bug\"\r\n"
				+ "    }\r\n"
				+ "  }\r\n"
				+ "}\r\n"
				+ "")
		.when().post("/rest/api/3/issue")
		.then().log().all().assertThat().statusCode(201).extract().response().asString();
		
		JsonPath js=new JsonPath(response);
		String id=js.getString("id");
		System.out.println(id);
		
		given().pathParam("id", id).header("X-Atlassian-Token","no-check")
		.header("Authorization","Basic YXJwaXRhYmtleWEyNUBnbWFpbC5jb206QVRBVFQzeEZmR0YwM3dUVnZUSk9La2lVUFlEbjV5bEUxWEZTbHpPVm5mZ0tBQTNleTMyWnZRUGp5SFVyNlJYSDJucHMyMkZTbW0yc1ViWU95N1JFeFlOLUxEMXBpdTZtY0JRUm5rcmthemZ1MTRTTzh5Q0xNR0syOTQxTVc2X1ZFU0tIMFFtb2tadmVHOE9TdWlHdlY3M2QyUnlId2YwZDBYX0FncjNLdzlrdkFRenJIbmR4akNZPUExRTY4MTA0")
		.multiPart("file", new File("C:\\Arpita\\abRestAssuredProjects\\DemoProject\\src\\files\\screenshot-error.png"))
		.when().post("/rest/api/3/issue/{id}/attachments")
		.then().log().all().assertThat().statusCode(200).extract();

	}

}
