package api;

import org.testng.Assert;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Post_tc {
       
	    public static void executor_post() {
	    	
	    	for(int i=0;i<5;i++) {
	    		
	    		Response complete_response=Post_tc.response_status_code_extractor();
	    		int statusCode = complete_response.getStatusCode();
	    		String responseBody = complete_response.getBody().asString();
	    		
	    		if(statusCode==200) {
	    			Post_tc.response_validator(responseBody);
	    			System.out.println(responseBody);
	    			break;
	    		}
	    		else
	    		{
	    			int k=i+1;
	    			if(k<5) {
	    				System.out.println("Status code is not valid in "+statusCode+ i +" hence, retrying for next iteration " +k);
	    			}
	    			else {
	    				System.out.println("Status code iteration limit is reached " + k+ " hence exsiting..");
	    			}
	    		}
	    	}
	    }

		public static Response response_status_code_extractor() {
			RestAssured.baseURI=base_pkg.Base_URI.BaseURI();
			Response response = response_pkg.Post_Response.post_response(request_pkg.Post_request.post_req());
			return response;
		}
		
		public static void response_validator(String responseBody) 
		{
			//creating Json Path for request and response
			JsonPath JSP_req = new JsonPath(request_pkg.Post_request.post_req());
			JsonPath JSP_res = new JsonPath(responseBody);
			
			//parsing requestBody parameter
			String req_name = JSP_req.getString("name");
			String req_model = JSP_req.get("data['CPU model']");
			float req_price = JSP_req.getFloat("data.price");
			System.out.println(req_model);
			
			//parsing responseBody parameter
			String res_name = JSP_res.getString("name");
			float res_price = JSP_res.getFloat("data.price");
			String res_model = JSP_res.get("data['CPU model']");
			System.out.println("Price : " +res_price);
			String res_id = JSP_res.getString("id");
			String res_createdAt = JSP_res.getString("createdAt");
			
			String cre_date = res_createdAt.substring(0,10);
			String local_date = java.time.LocalDate.now().toString();
			System.out.println("Created Date : "+cre_date);
			System.out.println("Local Date : " +local_date);
			
			//validating body parameters
			Assert.assertEquals(res_name, req_name);
			Assert.assertEquals(res_model, req_model);
			Assert.assertEquals(res_price, req_price);
			Assert.assertNotNull(res_id);
			Assert.assertEquals(cre_date, local_date); 
		}
}
