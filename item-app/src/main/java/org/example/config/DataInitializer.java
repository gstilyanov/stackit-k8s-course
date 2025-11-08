package org.example.config;

import org.example.model.Item;
import org.example.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ItemRepository itemRepository;

    @Override
    public void run(String... args) throws Exception {
        if (itemRepository.count() == 0) {
            Item sampleItem = new Item("Sample Item", "This is a sample item from Java.");
            itemRepository.save(sampleItem);
            System.out.println("Database initialized with sample data.");
        }
    }
}
