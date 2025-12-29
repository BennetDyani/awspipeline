package com.bendev.awspipeline.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(path = "test")
public class TestController {

    @RequestMapping
    public ResponseEntity<Map<String, String>> test() {
        return ResponseEntity.ok(Map.of("Testing", "My AWS Pipeline is Up and Running!"));
    }

}
