package com.example.inventory.controller;

import com.example.inventory.entity.Item;
import com.example.inventory.service.ItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    // POST /items
    @PostMapping
    public Item addItem(@RequestBody Item item) {
        return service.addItem(item);
    }

    // GET /items
    @GetMapping
    public List<Item> getItems() {
        return service.getAllItems();
    }

    // PUT /items/{id}
    @PutMapping("/{id}")
    public Item updateItem(@PathVariable Long id, @RequestBody Item item) {
        return service.updateItem(id, item);
    }

    // DELETE /items/{id}
    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id) {
        service.deleteItem(id);
        return "Item deleted successfully";
    }
}
