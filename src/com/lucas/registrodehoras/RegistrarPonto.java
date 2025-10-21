package com.lucas.registrodehoras;

import com.lucas.funcionarios.CadastrarFuncionarios;
import com.lucas.funcionarios.Funcionarios;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class RegistrarPonto {
  CadastrarFuncionarios cadastrarFuncionarios;
  HashMap<Long, ArrayList<RegistroDeHoras>> registroDeHoras = new HashMap<>();
  private Scanner sc;

  private LocalTime muitoCedo = LocalTime.of(7, 0);
  private LocalTime muitoTarde = LocalTime.of(22, 0);

  public RegistrarPonto(CadastrarFuncionarios cadastrarFuncionarios, Scanner sc) {
    this.cadastrarFuncionarios = cadastrarFuncionarios;
    this.sc = sc;
  }

  public void registarBatida(long id) {
    Funcionarios funcionarios = cadastrarFuncionarios.pegarFuncionarios(id);
    if (funcionarios == null) {
      System.out.println("Funcionário não encontrado!");
      return;
    }

    if (!(funcionarios instanceof BaterPonto)) {
      System.out.println("O funcionário não bate ponto.");
      return;
    }

    try {
      System.out.println("Digite o dia que quer incluir a batida. DD/MM/YYYY");
      String data = sc.nextLine();

      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
      DateTimeFormatter horaFormatter = DateTimeFormatter.ofPattern("HH:mm");
      LocalDate date = LocalDate.parse(data, formatter);

      ArrayList<RegistroDeHoras> registroDeHorasExistentes = registroDeHoras.get(id);
      if (registroDeHorasExistentes != null) {
        for (RegistroDeHoras registro : registroDeHorasExistentes) {
          if (registro.getDia().equals(date)) {
            System.out.println("Data já cadastrada!");
            return;
          }
        }
      }

      System.out.println("Digite o horário da entrada. HH:MM");
      String horaEntrada = sc.nextLine();
      LocalTime entrada = LocalTime.parse(horaEntrada, horaFormatter);

      System.out.println("Digite o horário da saída. HH:MM");
      String horaSaida = sc.nextLine();
      LocalTime saida = LocalTime.parse(horaSaida, horaFormatter);

      if (saida.isBefore(entrada) || saida.equals(entrada)) {
        System.out.println("A saída não pode ser posterior ou igual a entrada.");
        return;
      }

      Duration duracaoTrabalhada = Duration.between(entrada, saida).minusHours(1);
      long horasTrabalhadas = duracaoTrabalhada.toHours();

      BaterPonto funcionarioQueBatePonto = (BaterPonto) funcionarios;
      int limiteDeHoras = funcionarioQueBatePonto.getLimiteDeHoras();

      if (horasTrabalhadas > limiteDeHoras) {
        System.out.println(
            "As horas trabalhadas: "
                + horasTrabalhadas
                + " é maior que o limite: "
                + limiteDeHoras
                + ".");
        return;
      }
      if (entrada.isBefore(muitoCedo) || saida.isAfter(muitoTarde)) {
        System.out.println("Horário fora da escala");
      } else {
        registroDeHoras.putIfAbsent(id, new ArrayList<>());
        registroDeHoras.get(id).add(funcionarioQueBatePonto.baterPonto(date, entrada, saida));
        System.out.println("Ponto batido com sucesso!");
      }
    } catch (java.time.format.DateTimeParseException e) {
      System.out.println("ERRO: Formato de data ou hora inválido. Operação cancelada");
    }
  }

  public void listaDePontos(long id) {
    ArrayList<RegistroDeHoras> pontos = registroDeHoras.get(id);
    if (pontos != null) {
      for (RegistroDeHoras registro : pontos) {
        Duration duracao = Duration.between(registro.getHoraEntrada(), registro.getHoraSaida());
        Duration horasTrabalhadas = duracao.minusHours(1);
        System.out.println(
            "Data: "
                + registro.getDia()
                + "\nEntrada: "
                + registro.getHoraEntrada()
                + "\nSaída: "
                + registro.getHoraSaida()
                + "\nJornada: "
                + horasTrabalhadas.toHours());
        System.out.println("-------------");
      }
    } else {
      System.out.println("Nenhum registro encontrado desse funcionário.");
      System.out.println("Voltando...");
    }
  }

  public void removerRegistros(long id) {
    registroDeHoras.remove(id);
  }
}
