package com.grms.inventory.controller;

import com.grms.inventory.model.Inventory;
import com.grms.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryRepository repository;

    @GetMapping
    public List<Inventory> getInventory() {
        return repository.findAll();
    }
}