package com.example.demo.controller;

import com.example.demo.entity.Item;
import com.example.demo.repository.ItemRepository;
import com.example.demo.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/item")
public class ItemController {
    @Autowired
    private ItemService itemService;

    @GetMapping
    public List<Item> findAll(){
        return itemService.getALl();
    }

    @GetMapping("/id/{id}")
    public Item findById(@PathVariable Integer id){
        return itemService.findItemById(id);
    }

    @PostMapping
    public void save(@RequestBody Item item){
        itemService.saveItem(item);
    }

    @PutMapping
    public void update(@RequestBody Item item){
        itemService.updateItem(item);
    }

    @DeleteMapping
    public void delete(@RequestBody Item item){
        itemService.deleteItem(item);
    }
}
