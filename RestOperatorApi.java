package com.example.rassul.controller;

import com.example.rassul.entity.Operator;
import com.example.rassul.service.OperatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/operatorApi/requests")

public class RestOperatorsApi {
    private final OperatorService service;

    @GetMapping
    public ResponseEntity<?> getAllOperators(){
        return new ResponseEntity<>(service.getAllOperator(), HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<?> create(@RequestBody Operator operators){
        service.saveOperator(operators);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOperator(@PathVariable String id){
        service.deleteOperator(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}