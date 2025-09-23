package sv.edu.udb.kuberapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class KuberApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(KuberApiApplication.class, args);
    }

}
