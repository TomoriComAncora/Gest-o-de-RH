import com.lucas.errors.InputErradoException;
import com.lucas.funcionarios.CadastrarFuncionarios;
import com.lucas.funcionarios.Funcionarios;
import com.lucas.registrodehoras.RegistrarPonto;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InterfaceDoUsuario {
  private int opcao;
  CadastrarFuncionarios cadastrarFuncionarios;
  RegistrarPonto registrarPonto;
  private Scanner sc;

  public InterfaceDoUsuario(
      CadastrarFuncionarios cadastrarFuncionarios, RegistrarPonto registrarPonto, Scanner sc) {
    this.cadastrarFuncionarios = cadastrarFuncionarios;
    this.registrarPonto = registrarPonto;
    this.sc = sc;
  }

  private void mostrarFuncoes() {
    System.out.println("1-Gerente\n2-Analista\n3-Coordenador\n4-Assistente\n5-Estagiário\n6-Sair");
  }

  private int pegarOpcao() throws InputErradoException {
      try{
          opcao = sc.nextInt();
          sc.nextLine();
          return opcao;
      }catch (InputMismatchException e){
          sc.nextLine();
          throw new InputErradoException("Por favor, digite um número.");
      }

  }

  public void mostraOpcoesDoSistema() {
    System.out.println(
        "1-Cadastrar Funcionário\n2-Cadastrar batida de ponto\n3-Listar funcionários\n4-Buscar funcionário por ID\n5-Buscar histórico de batidas do funcionário por ID\n6-Remover usuário por ID\n7-Sair");
  }

  public void cadastrarFuncionario() throws InputErradoException {
    do {
      System.out.println("Escolha uma das opções. ");
      mostrarFuncoes();
      System.out.println("Digite o n° do cargo do novo funcionário:");
      opcao = pegarOpcao();
      cadastrarFuncionarios.criarUsuarios(opcao);
    } while (opcao != 6);
  }

  public void listarFuncionarios() {
    cadastrarFuncionarios.listar();
  }

  public void registrarPontoFuncionario() throws InputErradoException {
    System.out.println("Digite o ID do usuário para cadastrar a batida: ");
    opcao = pegarOpcao();
    registrarPonto.registarBatida(opcao);
  }

  public void listarRegistroDePontosDoFuncionario() throws InputErradoException {
    System.out.println("Digite o ID do usuário para buscar a lista de pontos dele: ");
    opcao = pegarOpcao();
    registrarPonto.listaDePontos(opcao);
  }

  public void bucarFuncionario() throws InputErradoException {
    System.out.println("Digite o ID do funcionário que deseja encontrar: ");
    opcao = pegarOpcao();
    Funcionarios funcionario = cadastrarFuncionarios.pegarFuncionarios(opcao);
    if (funcionario != null) {
      System.out.println("--- Funcionário Encontrado ---");
      System.out.println("ID: " + funcionario.getId());
      System.out.println("Nome: " + funcionario.getNome());
      System.out.println("----------------------------");
    } else {
      System.out.println("Funcionário com ID: " + opcao + " não encontrado");
    }
  }

  public void removerFuncionarioERegistro() throws InputErradoException {
    System.out.println("Digite o ID do funcionário que deseja excluir: ");
    opcao = pegarOpcao();
    Funcionarios funcionarioRemovido = cadastrarFuncionarios.removerFuncionario(opcao);

    if (funcionarioRemovido != null) {
      registrarPonto.removerRegistros(opcao);
      System.out.println("Funcionário " + funcionarioRemovido.getNome() + " removido");
    } else {
      System.out.println("Voltando...");
    }
  }
}
