package com.sugarfit.service_template.controller;

import com.sugarfit.service_template.dto.ExampleRequest;
import com.sugarfit.service_template.dto.ExampleResponse;
import com.sugarfit.service_template.service.ExampleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")  
@RequiredArgsConstructor
public class ExampleController {

    private final ExampleService exampleService;

    @PostMapping("/example")
    public ResponseEntity<ExampleResponse> process(
            @Valid @RequestBody ExampleRequest request) {

        return ResponseEntity.ok(exampleService.process(request));
    }
}
