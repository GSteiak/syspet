package service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FormularioReader {
    private static final String NOME_ARQUIVO = "D:\\git\\desafio-pets\\syspet\\formulario\\formulario.txt";

    public void exibirPerguntas() {
        try (FileReader fr = new FileReader(NOME_ARQUIVO); BufferedReader br = new BufferedReader(fr)) {
            String linha;
            System.out.println("--- FORMULÁRIO DE CADASTRO DE PET ---");
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }
            System.out.println("-------------------------------------");
        } catch (IOException e) {
            e.fillInStackTrace();
        }
    }
}
