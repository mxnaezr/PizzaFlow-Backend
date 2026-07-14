package com.pizzaflow.table.service;

import com.pizzaflow.table.entity.RestaurantTable;

import java.util.List;
import java.util.Optional;

public interface TableService {

    List<RestaurantTable> getAllTables();

    Optional<RestaurantTable> getTableById(Long id);

    RestaurantTable saveTable(RestaurantTable table);

    RestaurantTable updateTable(Long id, RestaurantTable table);

    void deleteTable(Long id);
}
