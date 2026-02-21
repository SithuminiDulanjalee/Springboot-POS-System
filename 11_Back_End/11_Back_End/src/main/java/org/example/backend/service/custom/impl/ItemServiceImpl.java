package org.example.backend.service.custom.impl;

import lombok.RequiredArgsConstructor;
import org.example.backend.dto.CustomerDTO;
import org.example.backend.dto.ItemDTO;
import org.example.backend.entity.Customer;
import org.example.backend.entity.Item;
import org.example.backend.exception.CustomException;
import org.example.backend.repository.CustomerRepository;
import org.example.backend.repository.ItemRepository;
import org.example.backend.service.custom.ItemService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public void saveItem(ItemDTO itemDTO) {
//        throw new UnsupportedOperationException("Not supported yet.");
//        throw new NullPointerException("Customer DTO is null");
//        throw new CustomException("Customer's data format issue'");
//        customerRepository.save(
//                new Customer(
//                        customerDTO.getCId(),
//                        customerDTO.getCName(),
//                        customerDTO.getCAddress()
//                )
//        );
        if(itemDTO==null){
            throw new CustomException("Item DTO is null");
        }
        itemRepository.save(modelMapper.map(itemDTO, Item.class));
    }

    @Override
    public void updateItem(ItemDTO itemDTO) {

//        customerRepository.save(
//                new Customer(
//                        customerDTO.getCId(),
//                        customerDTO.getCName(),
//                        customerDTO.getCAddress()
//                )
//        );

        if(itemDTO==null){
            throw new CustomException("Item DTO is null");
        }
        itemRepository.save(modelMapper.map(itemDTO, Item.class));
    }

    @Override
    public void deleteItem(int id) {
        itemRepository.deleteById(id);
    }

    @Override
    public List<ItemDTO> getAllItems() {

//        return customerRepository.findAll()
//                .stream()
//                .map(c -> new CustomerDTO(
//                        c.getCId(),
//                        c.getCName(),
//                        c.getCAddress()
//                ))
//                .toList();

        List<Item> list = itemRepository.findAll();
        return list.stream().map(item -> modelMapper.map(item, ItemDTO.class)).collect(Collectors.toList());
    }
}
