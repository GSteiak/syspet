package service;

import domain.Pet;
import exception.CadastroInvalidoException;

import java.util.Scanner;
import java.util.regex.Pattern;

public class PetService {
    private final Scanner scanner;
    private static final Pattern PADRAO_LETRAS_ESPACOS = Pattern.compile("^[a-zA-Z\\s]+$");

    public PetService(Scanner scanner) {
        this.scanner = scanner;
    }



    public Pet cadastrarNovoPet() throws CadastroInvalidoException {
        Pet novoPet = new Pet();
        System.out.println("\n--- INÍCIO DO CADASTRO ---");

        // Pergunta 1: Nome e Sobrenome
        System.out.print("1 - Qual o nome do pet? (Obrigatório): ");
        String nome = scanner.nextLine().trim();
        System.out.print("Qual o sobrenome do pet? (Obrigatório): ");
        String sobrenome = scanner.nextLine().trim();
        validarNomeCompleto(nome, sobrenome);
        novoPet.setNome(nome);
        novoPet.setSobrenome(sobrenome);
        System.out.print("5 - Qual a idade aproximada do pet (em anos, ex: 5.5, ou em meses, ex: 0.5)? ");
        String idadeInput = scanner.nextLine().trim();
        validarEProcessarIdade(idadeInput, novoPet);
        return novoPet;
    }

    private void validarNomeCompleto(String nome, String sobrenome) {
        String nomeCompleto = nome + " " + sobrenome;
        if (nome.isEmpty() || sobrenome.isEmpty() || nomeCompleto.trim().length() < 3) {
            throw new CadastroInvalidoException("Nome e sobrenome são obrigatórios.");
        }
        if (!PADRAO_LETRAS_ESPACOS.matcher(nomeCompleto).matches()) {
            throw new CadastroInvalidoException("Nome e sobrenome só podem conter letras e espaços.");
        }
    }

    private void validarEProcessarIdade(String idadeInput, Pet pet) {
        try {
            double idade = Double.parseDouble(idadeInput.replace(',', '.'));
            if (idade > 20) {
                throw new CadastroInvalidoException("Idade máxima permitida é de 20 anos.");
            }
            if (idade > 0 && idade < 1) {
                pet.setIdadeAnos(idade);
            } else if (idade == 0) {
                throw new CadastroInvalidoException("O pet deve ter uma idade mínima válida (mesmo que em meses, ex: 0.5).");
            } else {
                pet.setIdadeAnos(idade);
            }
        } catch (NumberFormatException e) {
            throw new CadastroInvalidoException("Idade inválida. Por favor, digite um número (ex: 5 ou 0.5).");
        }
    }
}
