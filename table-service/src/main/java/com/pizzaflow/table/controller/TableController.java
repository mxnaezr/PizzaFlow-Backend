package com.pizzaflow.table.controller;

import com.pizzaflow.table.entity.RestaurantTable;
import com.pizzaflow.table.service.TableService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/tables")
@CrossOrigin("*")
public class TableController {

    private final TableService tableService;

    public TableController(TableService tableService) {
        this.tableService = tableService;
    }

    @GetMapping
    public List<RestaurantTable> getAllTables() {
        return tableService.getAllTables();
    }

    @GetMapping("/{id}")
    public RestaurantTable getTable(@PathVariable Long id) {
        return tableService.getTableById(id).orElse(null);
    }

    @PostMapping
    public RestaurantTable saveTable(@Valid @RequestBody RestaurantTable table) {
        return tableService.saveTable(table);
    }

    @PutMapping("/{id}")
    public RestaurantTable updateTable(@PathVariable Long id,
                                       @RequestBody RestaurantTable table) {
        return tableService.updateTable(id, table);
    }

    @DeleteMapping("/{id}")
    public void deleteTable(@PathVariable Long id) {
        tableService.deleteTable(id);
    }
}
