package com.sugarfit.service_template.service;

import com.sugarfit.service_template.dto.ExampleRequest;
import com.sugarfit.service_template.dto.ExampleResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class ExampleService {

    public ExampleResponse process(ExampleRequest request) {

        String requestId = UUID.randomUUID().toString();

        log.info("Processing requestId={}, userId={}",
                requestId, request.getUserId());

        return ExampleResponse.builder()
                .status("SUCCESS")
                .requestId(requestId)
                .build();
    }
}
