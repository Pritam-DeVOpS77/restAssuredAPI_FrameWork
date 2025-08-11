package testAPIs;

import java.util.concurrent.TimeUnit;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class APITest_nonBDD {
	@Test
	public void singleUserAPI_nonBDD()
	{
		//RestAssured is a class and Response is an interface
		
		Response res = RestAssured.get("https://reqres.in/api/users/2");
		
		System.out.println("Status code is : "+res.getStatusCode());
		System.out.println("Status line : "+res.getStatusLine());
		System.out.println("Header is : "+res.getHeader("Content-Type"));
		System.out.println("Response Time : "+ res.getTimeIn(TimeUnit.MILLISECONDS)+" ms");
		System.out.println("Raw Type response : "+ res.asString());
		System.out.println("Response in JSON : "+res.asPrettyString());
		
		// Validation of status code (Assert methods : assertEquals, assertTrue, assertFalse)
		int ActualstatusCode = res.getStatusCode();
		Assert.assertEquals(ActualstatusCode, 200,"Status code is not matched!");	
	}
}
