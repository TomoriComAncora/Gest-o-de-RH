package com.lucas.registrodehoras;

import java.time.LocalDate;
import java.time.LocalTime;

public interface BaterPonto {
  RegistroDeHoras baterPonto(LocalDate dia, LocalTime entrada, LocalTime saida);

  default int getLimiteDeHoras(){
      return 8;
    }
}
