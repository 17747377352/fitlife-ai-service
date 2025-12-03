package com.example.basestation;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@MapperScan("com.example.basestation.**.mapper*")
@ConfigurationProperties
public class 	BaseStationApplication {
	public static void main(String[] args) {
		SpringApplication.run(BaseStationApplication.class, args);
	}
}
