package com.ljuslin.customerservice;

import com.ljuslin.customerservice.model.Customer;
import com.ljuslin.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }
    @Bean
    public CommandLineRunner loadData(CustomerRepository repository) {
        return args -> {
            repository.save(new Customer(null, "Tomas Wigell", "tomas@mail.com", "gold"));
            repository.save(new Customer(null, "Jerry Persson", "jerry@mail.com", "silver"));
            repository.save(new Customer(null, "Charlotte Persson", "charlotte@mail.com", "bronze"));
        };
    }
}
