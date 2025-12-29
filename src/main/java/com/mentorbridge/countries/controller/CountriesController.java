package com.mentorbridge.countries.controller;

import com.mentorbridge.countries.api.HiApi;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class CountriesController implements HiApi {

    @Override
    public ResponseEntity<String> hiGet() {
        return ResponseEntity.ok("hi from swagger");
    }
}
