package com.example.referenceapp.feature.exampleitem.controller;

import com.example.referenceapp.feature.exampleitem.dto.CreateExampleItemRequest;
import com.example.referenceapp.feature.exampleitem.dto.ExampleItemResponse;
import com.example.referenceapp.feature.exampleitem.mapper.ExampleItemMapper;
import com.example.referenceapp.feature.exampleitem.service.ExampleItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Point d'entrée REST. Validation + mapping uniquement, pas de logique métier. */
@RestController
@RequestMapping("/api/example-items")
public class ExampleItemController {

  private final ExampleItemService service;
  private final ExampleItemMapper mapper;

  public ExampleItemController(ExampleItemService service, ExampleItemMapper mapper) {
    this.service = service;
    this.mapper = mapper;
  }

  @PostMapping
  public ResponseEntity<ExampleItemResponse> create(
      @Valid @RequestBody CreateExampleItemRequest request) {
    var created = service.create(request.label());
    return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(created));
  }

  @GetMapping("/{id}")
  public ExampleItemResponse getById(@PathVariable Long id) {
    return mapper.toResponse(service.getById(id));
  }
}
