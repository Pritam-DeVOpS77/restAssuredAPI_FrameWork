package testAPIs;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class JsonValidationTestSingleUser {
  @Test
  public void GetRequestSingleUser() {
	  
	  Response res = RestAssured.get("https://reqres.in/api/users/2");
	  
	  //Printing the stored Response as JSON
	  System.out.println(res.asPrettyString());
	  
	  //Validating JSON Body - ID
	  int res_id = res.jsonPath().getInt("data.id");
	  Assert.assertEquals(res_id, 2,"id not matched!");
	  System.out.println("Id is : "+res_id);
	  
	  //Validating JSON Body - first Name
	  String res_FirstName = res.jsonPath().getString("data.first_name");
	  Assert.assertEquals(res_FirstName,"Janet","First Name not matched!");
	  System.out.println("First name is : "+res_FirstName);
	  
	  //Validating words from Message
	  String res_Message = res.jsonPath().getString("support.text");
	  Assert.assertTrue(res_Message.contains("endless social media"));
	  System.out.println("Support Message is : "+res_Message);
				  
	}
}
