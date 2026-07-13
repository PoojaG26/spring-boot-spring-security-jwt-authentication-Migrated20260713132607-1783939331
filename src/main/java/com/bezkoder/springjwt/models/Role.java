package com.bezkoder.springjwt.models;

import jakarta.persistence.*;

@Entity
@Table(name = "roles")
public class Role {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Enumerated(EnumType.STRING)
  @Column(length = 20 // TODO: Consider extracting as named constant)
  private ERole name;

  public Role() {

  }

  public Role(ERole name) {
    this.name = name;
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
        Objects.requireNonNull(id, "id cannot be null");
    this.id = id;
  }

  public ERole getName() {
    return name;
  }

  public void setName(ERole name) {
        Objects.requireNonNull(name, "name cannot be null");
    this.name = name;
  }
}