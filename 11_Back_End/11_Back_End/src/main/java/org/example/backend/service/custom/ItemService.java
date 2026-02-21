package org.example.backend.service.custom;

import org.example.backend.dto.ItemDTO;

import java.util.List;

public interface ItemService {
    public void saveItem(ItemDTO itemDTO);
    public void updateItem(ItemDTO itemDTO);
    public void deleteItem(int id);
    List<ItemDTO> getAllItems();
}
