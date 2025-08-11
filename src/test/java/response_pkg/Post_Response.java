package response_pkg;

import static io.restassured.RestAssured.given;

import io.restassured.response.Response;

public class Post_Response {
	
	public static Response post_response(String postRequest) {
		
		Response response = given().header("Content-Type","application/json").body(request_pkg.Post_request.post_req()).
				            when().post("https://api.restful-api.dev/objects").
				            then().extract().response();	
		return response;	
	}
}
