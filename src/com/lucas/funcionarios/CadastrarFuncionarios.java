package com.lucas.funcionarios;

import java.util.HashMap;
import java.util.Scanner;

public class CadastrarFuncionarios {
  private String nome;
  private Scanner sc;

  public CadastrarFuncionarios(Scanner sc) {
    this.sc = sc;
  }

  HashMap<Long, Funcionarios> registroFuncionarios = new HashMap<>();

  public void criarUsuarios(int opcao) {
    switch (opcao) {
      case 1:
        System.out.println("Digite seu nome: ");
        nome = sc.nextLine();
        Gerente gerente = new Gerente(nome);
        registroFuncionarios.put(gerente.getId(), gerente);
        break;
      case 2:
        System.out.println("Digite seu nome: ");
        nome = sc.nextLine();
        Analista analista = new Analista(nome);
        registroFuncionarios.put(analista.getId(), analista);
        break;
      case 3:
        System.out.println("Digite seu nome: ");
        nome = sc.nextLine();
        Coordenador coordenador = new Coordenador(nome);
        registroFuncionarios.put(coordenador.getId(), coordenador);
        break;
      case 4:
        System.out.println("Digite seu nome: ");
        nome = sc.nextLine();
        Assistente assistente = new Assistente(nome);
        registroFuncionarios.put(assistente.getId(), assistente);
        break;
      case 5:
        System.out.println("Digite seu nome: ");
        nome = sc.nextLine();
        Estagiario estagiario = new Estagiario(nome);
        registroFuncionarios.put(estagiario.getId(), estagiario);
        break;
      case 6:
        System.out.println("Saindo...");
        break;
      default:
        System.out.println("Opção inválida, escolha umas das disponíveis");
        break;
    }
  }

  public void listar() {
    if (registroFuncionarios.isEmpty()) {
      System.out.println("Nenhum funcionário cadastrado");
    }
    for (Funcionarios f : registroFuncionarios.values()) {
      System.out.println("id: " + f.getId() + " nome: " + f.getNome());
    }
  }

  public Funcionarios pegarFuncionarios(long id) {
    return registroFuncionarios.get(id);
  }

  public Funcionarios removerFuncionario(long id) {
    Funcionarios funcionario = registroFuncionarios.remove(id);
    if (funcionario == null) {
      System.out.println("Funcionário com id: " + id + " não encontrado.");
    }
    return funcionario;
  }
}
