package com.example.inventory.service;

import com.example.inventory.entity.Item;
import com.example.inventory.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public Item addItem(Item item) {
        return repository.save(item);
    }

    public List<Item> getAllItems() {
        return repository.findAll();
    }

    public Item updateItem(Long id, Item item) {
        Item existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        existing.setName(item.getName());
        existing.setQuantity(item.getQuantity());

        return repository.save(existing);
    }

    public void deleteItem(Long id) {
        repository.deleteById(id);
    }
}
