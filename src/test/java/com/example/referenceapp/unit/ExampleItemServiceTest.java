package com.example.referenceapp.unit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import com.example.referenceapp.exception.ResourceNotFoundException;
import com.example.referenceapp.feature.exampleitem.domain.ExampleItem;
import com.example.referenceapp.feature.exampleitem.repository.ExampleItemRepository;
import com.example.referenceapp.feature.exampleitem.service.ExampleItemService;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ExampleItemServiceTest {

  @Mock private ExampleItemRepository repository;

  @Test
  void getById_should_throw_when_not_found() {
    var service = new ExampleItemService(repository);
    when(repository.findById(1L)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> service.getById(1L)).isInstanceOf(ResourceNotFoundException.class);
  }

  @Test
  void create_should_save_item() {
    var service = new ExampleItemService(repository);
    when(repository.save(org.mockito.ArgumentMatchers.any()))
        .thenAnswer(invocation -> invocation.getArgument(0));

    ExampleItem result = service.create("test");

    assertThat(result.getLabel()).isEqualTo("test");
  }
}
