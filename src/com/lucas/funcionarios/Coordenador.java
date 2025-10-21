package com.lucas.funcionarios;

import com.lucas.registrodehoras.BaterPonto;
import com.lucas.registrodehoras.RegistroDeHoras;

import java.time.LocalDate;
import java.time.LocalTime;

public class Coordenador extends Funcionarios implements BaterPonto {
  public Coordenador(String nome) {
    super(nome);
  }

    @Override
    public RegistroDeHoras baterPonto(LocalDate dia, LocalTime entrada, LocalTime saida) {
        RegistroDeHoras registroDeHoras = new RegistroDeHoras(dia, entrada, saida);
        return registroDeHoras;
    }

    @Override
    public int getLimiteDeHoras() {
        return 15;
    }
}
