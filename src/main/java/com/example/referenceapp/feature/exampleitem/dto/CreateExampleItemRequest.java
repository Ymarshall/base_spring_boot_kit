package com.example.referenceapp.feature.exampleitem.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateExampleItemRequest(
    @NotBlank(message = "label ne peut pas être vide") String label) {}
