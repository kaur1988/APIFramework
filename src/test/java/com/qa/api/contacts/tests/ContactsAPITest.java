package com.qa.api.contacts.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manger.ConfigManger;
import com.qa.api.pojo.ContactsCredentials;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ContactsAPITest extends BaseTest {

	private String tokeId;
	@BeforeMethod
	public void getToken(){
		ContactsCredentials creds = ContactsCredentials.builder()
		.email("testqaqa@fake.com")
		.password("myPasswords")
		.build();
		
		Response response= restClient.post(BASE_URL_CONTACTS, CONTACTS_lOGIN_ENDPOINT, creds, null, null, AuthType.NO_AUTH, ContentType.JSON);
		Assert.assertEquals(response.statusCode(), 200);
		tokeId=response.jsonPath().getString("token");
		System.out.println("Contants Login JWT token ===> "+ tokeId);
		ConfigManger.set("bearertoken", tokeId);
	}
	
	@Test
	public void getAllContantsTest() {
		Response responseGetAll =restClient.get(BASE_URL_CONTACTS, CONTACTS_ENDPOINT, null, null,AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(responseGetAll.statusCode(), 200);
	}
}
