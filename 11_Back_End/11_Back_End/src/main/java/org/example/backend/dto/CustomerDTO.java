package org.example.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CustomerDTO {

//    @NotNull
    private Long cId;
    @NotBlank(message = "Customer name is mandatory")
    @Pattern(regexp = "^[A-Za-z\\s]+$", message = "Customer name can only contain letters and spaces")
    private String cName;
    @NotBlank(message = "Customer address is mandatory")
    @Size(min = 5, max = 100, message = "Customer address must be between 5 and 100 characters")
    private String cAddress;

}