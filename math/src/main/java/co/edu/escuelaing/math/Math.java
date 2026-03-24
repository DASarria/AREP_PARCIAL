/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package co.edu.escuelaing.math;

import java.util.Collections;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 *
 * @author david.sarria-a
 */
@SpringBootApplication
public class Math {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(Math.class);
        app.setDefaultProperties(Collections.singletonMap("server.port", "8081"));
 app.run(args);
    }
}
