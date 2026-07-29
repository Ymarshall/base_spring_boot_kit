package com.example.referenceapp.feature.exampleitem.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Entité d'exemple. À supprimer une fois la structure du projet comprise. */
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ExampleItem {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Setter private String label;

  public ExampleItem(String label) {
    this.label = label;
  }
}
