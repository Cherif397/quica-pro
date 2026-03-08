package sn.quinca;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import sn.quinca.dto.request.ProduitRequest;
import sn.quinca.services.ProduitserviceImp;

@SpringBootApplication(scanBasePackages = "sn.quinca")
public class Commercial {
    public static void main(String[] args) {
        SpringApplication.run(Commercial.class, args);
    }

    @Bean
    CommandLineRunner init(ProduitserviceImp produitservice) {
        return args -> {
          produitservice.register(
                  ProduitRequest.builder()
                          .code("code")
                          .description("description")
                          .libelle("libelle")
                          .seuil(3)
                          .build()
          );
        };
    }
}
