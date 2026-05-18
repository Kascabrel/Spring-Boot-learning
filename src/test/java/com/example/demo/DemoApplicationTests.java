package com.example.demo;

import com.example.demo.model.HelloWorld;
import com.example.demo.service.BusinessService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class DemoApplicationTests {

	@Autowired
	private BusinessService bs;

	@Test
	void contextLoads() {
	}

	@Test
	public void testGetHelloWorld(){
		String expected = "Hello\nThe Application started successfully";
		String value = bs.gethelloWorld().toString();
		assertEquals(expected, value);
	}
}
