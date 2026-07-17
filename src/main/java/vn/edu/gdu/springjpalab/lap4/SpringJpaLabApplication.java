package vn.edu.gdu.springjpalab.lap4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "vn.edu.gdu")
public class SpringJpaLabApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringJpaLabApplication.class, args);
    }

}
