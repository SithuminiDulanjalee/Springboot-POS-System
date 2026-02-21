package org.example.backend.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ItemDTO {
    private Long itemId;
    @NotBlank(message = "Item name is mandatory")
    @Pattern(regexp = "^[A-Za-z\\s]+$", message = "Customer name can only contain letters and spaces")
    private String itemName;
    @NotNull(message = "Item quantity is mandatory")
    @Min(value = 1, message = "Item quantity must be at least 1")
    private int itemQty;
    @NotNull(message = "Unit price is required")
    @Positive(message = "Unit price must be greater than 0")
    private double unitPrice;

}
