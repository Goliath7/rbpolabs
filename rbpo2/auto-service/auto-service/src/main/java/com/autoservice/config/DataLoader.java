package com.autoservice.config;

import com.autoservice.model.Customer;
import com.autoservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository customerRepository;

    @Override
    public void run(String... args) throws Exception {
        // Очистка базы данных
        customerRepository.deleteAll();

        // Создание тестовых клиентов
        Customer customer1 = new Customer();
        customer1.setFirstName("Иван");
        customer1.setLastName("Петров");
        customer1.setPhoneNumber("+79991234567");
        customer1.setEmail("ivan.petrov@mail.ru");

        Customer customer2 = new Customer();
        customer2.setFirstName("Мария");
        customer2.setLastName("Сидорова");
        customer2.setPhoneNumber("+79997654321");
        customer2.setEmail("maria.sidorova@mail.ru");

        customerRepository.save(customer1);
        customerRepository.save(customer2);

        System.out.println("Тестовые данные загружены!");
    }
}