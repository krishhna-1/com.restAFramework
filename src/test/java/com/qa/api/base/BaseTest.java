package com.qa.api.base;

import org.testng.annotations.BeforeTest;

import com.qa.api.client.RestClient;

public class BaseTest {
	protected RestClient restClient;
	
	//******* ALL API BASE URLs********
	protected final static String BASE_UR="https://gorest.co.in";
	
	//******* ALL API ENDPOINTs********
	protected final static String GOREST_USERS_ENDPOINT="/public/v2/users";
	

	@BeforeTest
	public void setup() {
		restClient=new RestClient();
	}
	
	
}
