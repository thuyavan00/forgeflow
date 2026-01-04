package com.thuyavan.forgeflow;

import org.springframework.boot.SpringApplication;

public class TestForgeflowApplication {

    public static void main(String[] args) {
        SpringApplication.from(ForgeflowApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
