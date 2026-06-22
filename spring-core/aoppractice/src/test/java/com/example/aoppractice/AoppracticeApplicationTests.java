package com.example.aoppractice;

import com.example.aoppractice.controller.OrderController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AoppracticeApplicationTests {
	@Autowired
	OrderController orderController;
	@Test
	void contextLoads() {
		orderController.createOrder();
	}

}
