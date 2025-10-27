package domain;

import java.time.LocalDate;

public class Pet {
    private String nome;
    private String sobrenome;
    private TipoPet tipo;
    private SexoPet sexo;
    private Endereco endereco;
    private double idadeAnos;
    private double pesoKg;
    private String raca;
    private LocalDate dataCadastro;

    public Pet(String nome, String sobrenome, TipoPet tipo, SexoPet sexo, Endereco endereco, double idadeAnos, double pesoKg, String raca, LocalDate dataCadastro) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.tipo = tipo;
        this.sexo = sexo;
        this.endereco = endereco;
        this.idadeAnos = idadeAnos;
        this.pesoKg = pesoKg;
        this.raca = raca;
        this.dataCadastro = dataCadastro;
    }

    public Pet() {

    }

    public String getNomeCompleto(){
        return nome + sobrenome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public TipoPet getTipo() {
        return tipo;
    }

    public void setTipo(TipoPet tipo) {
        this.tipo = tipo;
    }

    public SexoPet getSexo() {
        return sexo;
    }

    public void setSexo(SexoPet sexo) {
        this.sexo = sexo;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public double getIdadeAnos() {
        return idadeAnos;
    }

    public void setIdadeAnos(double idadeAnos) {
        this.idadeAnos = idadeAnos;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}
