package com.om.demospringmodulith;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.modulith.Modulith;

@SpringBootApplication
@Modulith
@ComponentScan(basePackages = {
        "com.om.demospringmodulith",
        "com.om.demospringmodulith.legacy",
        "com.om.demospringmodulith.supports",
})
public class DemoSpringModulithApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoSpringModulithApplication.class, args);
    }

}
