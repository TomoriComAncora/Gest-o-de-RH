package com.lucas.funcionarios;

import java.util.Objects;

public abstract class Funcionarios {
  private static long proxId = 1;
  private final long id;
  private String nome;

  public Funcionarios(String nome) {
    this.nome = nome;
    this.id = proxId++;
  }

  public long getId() {
    return id;
  }

  public String getNome() {
    return nome;
  }


  @Override
  public boolean equals(Object object) {
    if (object == null || getClass() != object.getClass()) return false;
    Funcionarios that = (Funcionarios) object;
    return id == that.id;
  }

  @Override
  public int hashCode() {
    return Objects.hashCode(id);
  }
}
