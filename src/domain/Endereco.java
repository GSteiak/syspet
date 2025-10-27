package domain;

public class Endereco {
    private String numero;
    private String cidade;
    private String rua;
    private String bairro;

    public Endereco(String numero, String cidade, String rua, String bairro) {
        this.numero = numero;
        this.cidade = cidade;
        this.rua = rua;
        this.bairro = bairro;
    }

    public String toFileString() {
        return String.format("%s, %s, %s, Bairro:  %s", rua, numero, cidade, bairro);
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }
}
