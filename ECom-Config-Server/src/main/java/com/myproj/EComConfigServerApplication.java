package com.myproj;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class EComConfigServerApplication {

    public static void main(String[] args) {
    	System.out.println("Starting EComConfigServerApplication...");
        SpringApplication.run(EComConfigServerApplication.class, args);
    }
}