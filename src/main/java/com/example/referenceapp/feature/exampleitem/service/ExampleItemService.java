package com.example.referenceapp.feature.exampleitem.service;

import com.example.referenceapp.exception.ResourceNotFoundException;
import com.example.referenceapp.feature.exampleitem.domain.ExampleItem;
import com.example.referenceapp.feature.exampleitem.repository.ExampleItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Logique métier. Aucune dépendance vers les DTO ni vers la couche web ici. */
@Service
public class ExampleItemService {

  private final ExampleItemRepository repository;

  public ExampleItemService(ExampleItemRepository repository) {
    this.repository = repository;
  }

  @Transactional
  public ExampleItem create(String label) {
    return repository.save(new ExampleItem(label));
  }

  public ExampleItem getById(Long id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("ExampleItem introuvable : " + id));
  }
}
