package com.project.moneyManger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class MoneyMangerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MoneyMangerApplication.class, args);
	}

}
