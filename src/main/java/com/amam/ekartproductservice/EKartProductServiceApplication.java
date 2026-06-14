package com.amam.ekartproductservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class EKartProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EKartProductServiceApplication.class, args);
    }

}
