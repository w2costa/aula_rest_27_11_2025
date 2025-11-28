package com.example.aula_rest_27_11_2025;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ItemController {

    @Autowired
    private ItemRepository itemRepository;

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, World!";
    }  
    
    @GetMapping("/items")
    public List<Item> getItems() {
        return itemRepository.findAll();
    }
    
}
