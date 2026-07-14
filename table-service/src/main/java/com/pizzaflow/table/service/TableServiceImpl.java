package com.pizzaflow.table.service;

import com.pizzaflow.table.entity.RestaurantTable;
import com.pizzaflow.table.repository.TableRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TableServiceImpl implements TableService {

    private final TableRepository tableRepository;

    public TableServiceImpl(TableRepository tableRepository) {
        this.tableRepository = tableRepository;
    }

    @Override
    public List<RestaurantTable> getAllTables() {
        return tableRepository.findAll();
    }

    @Override
    public Optional<RestaurantTable> getTableById(Long id) {
        return tableRepository.findById(id);
    }

    @Override
    public RestaurantTable saveTable(RestaurantTable table) {
        return tableRepository.save(table);
    }

    @Override
    public RestaurantTable updateTable(Long id, RestaurantTable table) {
        table.setTableId(id);
        return tableRepository.save(table);
    }

    @Override
    public void deleteTable(Long id) {
        tableRepository.deleteById(id);
    }
}
