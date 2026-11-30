// Zhixuan Li | S1580666 | 
package edu.bit235.wiki;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Enables Boot auto-configuration and scans this package and its subpackages.
@SpringBootApplication
public class WikiApplication {
    public static void main(String[] args) {
        // Start the Spring application context and embedded web server.
        SpringApplication.run(WikiApplication.class, args);
    }
}
