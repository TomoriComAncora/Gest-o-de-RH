import com.lucas.errors.InputErradoException;
import com.lucas.funcionarios.CadastrarFuncionarios;
import com.lucas.registrodehoras.RegistrarPonto;

import java.util.InputMismatchException;
import java.util.Scanner;

public class GestaoDeRh {
  public static void main(String[] args) throws InputErradoException {
    Scanner scanner = new Scanner(System.in);

    CadastrarFuncionarios cadastrarFuncionarios = new CadastrarFuncionarios(scanner);
    RegistrarPonto registrarPonto = new RegistrarPonto(cadastrarFuncionarios, scanner);
    InterfaceDoUsuario interfaceDoUsuario =
        new InterfaceDoUsuario(cadastrarFuncionarios, registrarPonto, scanner);

    System.out.println("Bem vindo ao sistema de RH");

    int opcao = 0;
    do {
      interfaceDoUsuario.mostraOpcoesDoSistema();
      System.out.println("Escolha uma opção: ");
      try {
        opcao = scanner.nextInt();
        switch (opcao) {
          case 1 -> interfaceDoUsuario.cadastrarFuncionario();
          case 2 -> interfaceDoUsuario.registrarPontoFuncionario();
          case 3 -> interfaceDoUsuario.listarFuncionarios();
          case 4 -> interfaceDoUsuario.bucarFuncionario();
          case 5 -> interfaceDoUsuario.listarRegistroDePontosDoFuncionario();
          case 6 -> interfaceDoUsuario.removerFuncionarioERegistro();
          case 7 -> System.out.println("Saindo...");
          default -> System.out.println("Tente novamente");
        }
      } catch (InputMismatchException e) {
        System.out.println("ERRO: Por favor insira um número válido.");
        scanner.nextLine();
        opcao = 0;
      }
    } while (opcao != 7);
    scanner.close();
  }
}
