package com.example.referenceapp.feature.exampleitem.dto;

/** DTO de sortie — ne jamais exposer directement l'entité JPA. */
public record ExampleItemResponse(Long id, String label) {}
