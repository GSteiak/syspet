package service;

import domain.Pet;
import exception.CadastroInvalidoException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    private final Scanner scanner = new Scanner(System.in);
    private final PetService petService = new PetService(scanner);
    public void iniciar() {
        int opcao = 0;
        boolean rodando = true;
        while (rodando) {
            exibirOpcoes();
            try {
                System.out.println("Escolha uma opção: ");
                opcao = scanner.nextInt();
                scanner.nextLine();
                if (opcao <= 0) {
                    System.out.println("A opção deve ser um número entre 1 e 6.");
                    continue;
                }
                rodando = processarOpcao(opcao);
            } catch (InputMismatchException e) {
                System.out.println("Opção inválida! Digite apenas números.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Ocorreu um erro: " + e.getMessage());
            }
            if (rodando) {
                System.out.println("[Pressione ENTER para continuar]");
                scanner.nextLine();
            }
        }
        System.out.println("Obrigado por usar o sistema de cadastros de pets.");
    }

    private void exibirOpcoes() {
        System.out.println("\n==============================================");
        System.out.println("  SISTEMA DE ADOÇÃO DE PETS - MENU PRINCIPAL  ");
        System.out.println("==============================================");
        System.out.println("1. Cadastrar um novo pet");
        System.out.println("2. Alterar os dados do pet cadastrado");
        System.out.println("3. Deletar um pet cadastrado");
        System.out.println("4. Listar todos os pets cadastrados");
        System.out.println("5. Listar pets por algum critério (idade, nome, raça)");
        System.out.println("6. Sair");
        System.out.println("==============================================");
    }

    private boolean processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                try {
                    // Chama o método de cadastro
                    Pet novoPet = petService.cadastrarNovoPet();
                    System.out.println("Pet cadastrado em memória com sucesso! (Pronto para o Passo 4)");
                    // Aqui você chamará o método de salvar arquivo do Passo 4
                    // PetFileWriter.salvar(novoPet);
                } catch (CadastroInvalidoException e) {
                    // Captura e exibe a mensagem de erro da validação
                    System.err.println("\nFALHA NO CADASTRO: " + e.getMessage());
                }
                break;
            case 2:
                System.out.println("\n[Ação: Alterar dados]");
                break;
            case 3:
                System.out.println("\n[Ação: Deletar pet]");
                break;
            case 4:
                System.out.println("\n[Ação: Listar todos]");
                break;
            case 5:
                System.out.println("\n[Ação: Listar por critério]");
                break;
            case 6:
                return false;
            default:
                System.out.println("Opção não reconhecida, tente novamente.");
                break;
        }
        return true;
    }
}
