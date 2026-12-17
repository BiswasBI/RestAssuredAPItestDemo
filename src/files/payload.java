package files;

public class payload {
	public static String AddPayload() {
		return "{\r\n"
				+ "        \"title\": \"API Testing\",\r\n"
				+ "        \"body\": \"Learning feature files\",\r\n"
				+ "        \"userId\": 1\r\n"
				+ "      }";
	}
	
	public static String AddBookPayload(String isbn, String aisle) {
		String payloads="{\r\n"
				+ "\r\n"
				+ "\"name\":\"Learn Appium Automation with Java\",\r\n"
				+ "\"isbn\":\""+isbn+"\",\r\n"
				+ "\"aisle\":\""+aisle+"\",\r\n"
				+ "\"author\":\"John foe\"\r\n"
				+ "}\r\n"
				+ " \r\n"
				+ "";
		return payloads;
		
	}
	
	public static String googleMapPayload(String name, String phoneNum) {
		String payload="{\r\n"
				+ "  \"location\": {\r\n"
				+ "    \"lat\": -38.383494,\r\n"
				+ "    \"lng\": 33.427362\r\n"
				+ "  },\r\n"
				+ "  \"accuracy\": 50,\r\n"
				+ "  \"name\": \""+name+"\",\r\n"
				+ "  \"phone_number\": \""+phoneNum+"\",\r\n"
				+ "  \"address\": \"29, side layout, cohen 09\",\r\n"
				+ "  \"types\": [\r\n"
				+ "    \"shoe park\",\r\n"
				+ "    \"shop\"\r\n"
				+ "  ],\r\n"
				+ "  \"website\": \"http://google.com\",\r\n"
				+ "  \"language\": \"French-IN\"\r\n"
				+ "}\r\n"
				+ "";
		return payload;
	}

}
