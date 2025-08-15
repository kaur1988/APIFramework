package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manger.ConfigManger;
import com.qa.api.pojo.User;
import com.qa.api.utils.JsonUtils;
import com.qa.api.utils.StringUtil;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetAUserWithDeserializationTest extends BaseTest{
	private String tokenId;
	
	@BeforeClass
	public void setUpToken() {
		
		tokenId="409d9dfed53228da594b0e7717a9047e96ebf63b1a52b1842a76e3908ea68a0a";
		ConfigManger.set("bearertoken", tokenId);
	}
	@Test
	public void createAUserTest() {
		User user = new User(null,"Kamal",StringUtil.getRandomEmailId(),"female","active");
		Response response= restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, user, null, null,AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.jsonPath().getString("name"), "Kamal");
		Assert.assertNotNull(response.jsonPath().getString("id"));
		
		String userID= response.jsonPath().getString("id");
		
		// GET:
			// 2. GET: fetch the user using the same user id:
		
		Response responseGet = restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT + "/" + userID, null, null,
				AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(responseGet.statusLine().contains("OK"));
       User userResponse = JsonUtils.deserialize(responseGet, User.class);
       Assert.assertEquals(userResponse.getName(), user.getName());
		
	}
}
