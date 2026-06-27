package com.example.demo.service;

import com.example.demo.entity.Item;
import com.example.demo.entity.User;
import com.example.demo.repository.ItemRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ItemService {
    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private UserRepository userRepository;

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public void saveItem(Item item){
        User currentUser = getCurrentUser();
        item.setUser(currentUser);
        itemRepository.save(item);
    }

    public void updateItem(Item item){
        User currentUser = getCurrentUser();
        Item existingItem = itemRepository.findByIdAndUser(item.getId(), currentUser)
                .orElseThrow(() -> new RuntimeException("Item not found or unauthorized"));
        existingItem.setTitle(item.getTitle());
        existingItem.setCompleted(item.isCompleted());
        itemRepository.save(existingItem);
    }

    public void deleteItem(Item item){
        User currentUser = getCurrentUser();
        Item existingItem = itemRepository.findByIdAndUser(item.getId(), currentUser)
                .orElseThrow(() -> new RuntimeException("Item not found or unauthorized"));
        itemRepository.delete(existingItem);
    }

    public Item findItemById(Integer id){
        User currentUser = getCurrentUser();
        return itemRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(() -> new RuntimeException("Item not found or unauthorized"));
    }

    public List<Item> getALl(){
        User currentUser = getCurrentUser();
        return itemRepository.findByUser(currentUser);
    }
}
