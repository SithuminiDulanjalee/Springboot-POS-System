package org.example.backend.service.custom.impl;

import lombok.RequiredArgsConstructor;
import org.example.backend.dto.CustomerDTO;
import org.example.backend.entity.Customer;
import org.example.backend.exception.CustomException;
import org.example.backend.repository.CustomerRepository;
import org.example.backend.service.custom.CustomerService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public void saveCustomer(CustomerDTO customerDTO) {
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
        if(customerDTO==null){
            throw new CustomException("Customer DTO is null");
        }
        customerRepository.save(modelMapper.map(customerDTO, Customer.class));
    }

    @Override
    public void updateCustomer(CustomerDTO customerDTO) {

//        customerRepository.save(
//                new Customer(
//                        customerDTO.getCId(),
//                        customerDTO.getCName(),
//                        customerDTO.getCAddress()
//                )
//        );

        if(customerDTO==null){
            throw new CustomException("Customer DTO is null");
        }
        customerRepository.save(modelMapper.map(customerDTO, Customer.class));
    }

    @Override
    public void deleteCustomer(int id) {
        customerRepository.deleteById(id);
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {

//        return customerRepository.findAll()
//                .stream()
//                .map(c -> new CustomerDTO(
//                        c.getCId(),
//                        c.getCName(),
//                        c.getCAddress()
//                ))
//                .toList();

        List<Customer> list = customerRepository.findAll();
        return list.stream().map(customer -> modelMapper.map(customer, CustomerDTO.class)).collect(Collectors.toList());
    }
}