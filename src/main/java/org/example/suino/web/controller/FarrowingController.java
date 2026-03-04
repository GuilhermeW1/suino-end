package org.example.suino.web.controller;

import lombok.RequiredArgsConstructor;
import org.example.suino.entity.Farrowing;
import org.example.suino.service.FarrowingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/farrowing")
public class FarrowingController {

    private final FarrowingService farrowingService;

    @GetMapping
    public ResponseEntity<List<Farrowing>> findAll() {
        return null;
    }


}
