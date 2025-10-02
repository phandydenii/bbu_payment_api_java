package com.bbu.bbu_payment_api.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class JsonService {

    public Object getUserFromJson() throws IOException {
        // Load the JSON file from resources
        ClassPathResource resource = new ClassPathResource("data.json");

        // Map JSON to User class
        ObjectMapper mapper = new ObjectMapper();

        return mapper.readValue(
                resource.getFile(),
                Object.class
        );
    }
}
