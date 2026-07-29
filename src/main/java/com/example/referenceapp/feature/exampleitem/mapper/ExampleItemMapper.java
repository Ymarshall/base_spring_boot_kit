package com.example.referenceapp.feature.exampleitem.mapper;

import com.example.referenceapp.feature.exampleitem.domain.ExampleItem;
import com.example.referenceapp.feature.exampleitem.dto.ExampleItemResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExampleItemMapper {

  ExampleItemResponse toResponse(ExampleItem item);
}
