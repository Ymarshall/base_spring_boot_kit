package com.example.referenceapp.feature.exampleitem.repository;

import com.example.referenceapp.feature.exampleitem.domain.ExampleItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExampleItemRepository extends JpaRepository<ExampleItem, Long> {}
