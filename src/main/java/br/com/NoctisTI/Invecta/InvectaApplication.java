package br.com.NoctisTI.Invecta;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "br.com.NoctisTI.Invecta") 
public class InvectaApplication{
    public static void main(String[] args) {
        SpringApplication.run(InvectaApplication.class, args);
    }
}
