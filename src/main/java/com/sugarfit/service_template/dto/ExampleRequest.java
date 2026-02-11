package com.sugarfit.service_template.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ExampleRequest {

    @NotBlank(message = "userId is required")
    private String userId;

    @NotNull(message = "value is required")
    @Min(value = 0, message = "value must be positive")
    private Integer value;
}
