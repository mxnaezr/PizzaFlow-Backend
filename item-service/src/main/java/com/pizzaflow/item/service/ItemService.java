package com.pizzaflow.item.service;

import com.pizzaflow.item.entity.Item;

import java.util.List;
import java.util.Optional;

public interface ItemService {

    List<Item> getAllItems();

    Optional<Item> getItemById(Long id);

    Item saveItem(Item item);

    Item updateItem(Long id, Item item);

    void deleteItem(Long id);
}
