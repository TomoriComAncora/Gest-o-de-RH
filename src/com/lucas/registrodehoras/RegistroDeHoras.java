package com.lucas.registrodehoras;

import java.time.LocalDate;
import java.time.LocalTime;

public class RegistroDeHoras {
  LocalDate dia;
  LocalTime horaEntrada;
  LocalTime horaSaida;

  public RegistroDeHoras(LocalDate dia, LocalTime horaEntrada, LocalTime horaSaida) {
    this.dia = dia;
    this.horaEntrada = horaEntrada;
    this.horaSaida = horaSaida;
  }

    public LocalDate getDia() {
        return dia;
    }

    public void setDia(LocalDate dia) {
        this.dia = dia;
    }

    public LocalTime getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(LocalTime horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public LocalTime getHoraSaida() {
        return horaSaida;
    }

    public void setHoraSaida(LocalTime horaSaida) {
        this.horaSaida = horaSaida;
    }

    @Override
    public String toString() {
        return "RegistroDeHoras{" +
                "dia=" + dia +
                ", horaEntrada=" + horaEntrada +
                ", horaSaida=" + horaSaida +
                '}';
    }
}
