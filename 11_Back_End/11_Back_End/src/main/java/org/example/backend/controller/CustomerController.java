package org.example.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.backend.dto.CustomerDTO;
import org.example.backend.service.custom.impl.CustomerServiceImpl;
import org.example.backend.util.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/customer")
@CrossOrigin(origins = "*")
@Validated
public class CustomerController {
    private final CustomerServiceImpl customerService;

    @PostMapping
    public ResponseEntity<APIResponse<String>> saveCustomer(@RequestBody @Valid CustomerDTO customerDTO) {
        customerService.saveCustomer(customerDTO);
        return new ResponseEntity<>(new APIResponse<>(
                201,
                "Customer saved successfully",
                null
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<String>> updateCustomer(@PathVariable String id, @RequestBody CustomerDTO customerDTO) {

        customerDTO.setCId(Long.parseLong(id));
        customerService.updateCustomer(customerDTO);
        return new ResponseEntity<>(new APIResponse<>(
                200,
                "Customer updated successfully",
                null
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deleteCustomer(@PathVariable int id) {
        customerService.deleteCustomer(id);
        return new ResponseEntity<>(new APIResponse<>(
                200,
                "Customer deleted successfully",
                null
        ), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<CustomerDTO>>> getAllCustomers() {
        return new ResponseEntity<>(new APIResponse<>(
                200,
                "Customers fetched successfully",
                customerService.getAllCustomers()
        ), HttpStatus.OK);
    }
}