package org.example.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.backend.dto.CustomerDTO;
import org.example.backend.dto.ItemDTO;
import org.example.backend.service.custom.impl.CustomerServiceImpl;
import org.example.backend.service.custom.impl.ItemServiceImpl;
import org.example.backend.util.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/item")
@CrossOrigin(origins = "*")
public class ItemController {
    private final ItemServiceImpl itemService;

    @PostMapping
    public ResponseEntity<APIResponse<String>> saveItem(@RequestBody @Valid ItemDTO itemDTO) {
        itemService.saveItem(itemDTO);
        return new ResponseEntity<>(new APIResponse<>(
                201,
                "Item saved successfully",
                null
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<String>> updateItem(@PathVariable String id, @RequestBody ItemDTO itemDTO) {

        itemDTO.setItemId(Long.parseLong(id));
        itemService.updateItem(itemDTO);
        return new ResponseEntity<>(new APIResponse<>(
                200,
                "Item updated successfully",
                null
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deleteItem(@PathVariable int id) {
        itemService.deleteItem(id);
        return new ResponseEntity<>(new APIResponse<>(
                200,
                "Item deleted successfully",
                null
        ), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<ItemDTO>>> getAllItems() {
        return new ResponseEntity<>(new APIResponse<>(
                200,
                "Items fetched successfully",
                itemService.getAllItems()
        ), HttpStatus.OK);
    }
}
